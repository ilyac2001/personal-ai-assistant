package ru.ilya.tsimerman.assistant.infrastructure.integration.llm;


import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.messages.Message;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AiChatMemoryIngestion {

    private final ChatMemoryRepository chatMemoryRepository;

    public List<Message> loadHistory(String conversationId) {
        return chatMemoryRepository.findByConversationId(conversationId);
    }

    public void saveHistory(String conversationId, List<Message> history) {
        chatMemoryRepository.saveAll(conversationId, history);
    }

    public void clearHistory(String conversationId) {
        chatMemoryRepository.deleteByConversationId(conversationId);
    }
}
