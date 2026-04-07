package ru.ilya.tsimerman.assistant.service.port.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import ru.ilya.tsimerman.assistant.infrastructure.integration.llm.AiChatMemoryIngestion;
import ru.ilya.tsimerman.assistant.infrastructure.integration.llm.RagLlmClientIngestion;
import ru.ilya.tsimerman.assistant.service.port.LlmService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LlmServiceImpl implements LlmService {

    private final AiChatMemoryIngestion memoryClient;
    private final RagLlmClientIngestion ragClient;

    @Override
    public String ask(String conversationId, String question) {
        List<Message> currentHistory = memoryClient.loadHistory(conversationId);

        UserMessage userMessage = new UserMessage(question);

        List<Message> updatedHistory = new ArrayList<>(currentHistory);
        updatedHistory.add(userMessage);

        memoryClient.saveHistory(conversationId, updatedHistory);

        String answer = ragClient.ask(updatedHistory, question);

        AssistantMessage assistantMessage = new AssistantMessage(answer);
        updatedHistory.add(assistantMessage);

        memoryClient.saveHistory(conversationId, updatedHistory);

        return answer;
    }

    @Override
    public void clearContext(String conversationId) {
        memoryClient.clearHistory(conversationId);
    }
}