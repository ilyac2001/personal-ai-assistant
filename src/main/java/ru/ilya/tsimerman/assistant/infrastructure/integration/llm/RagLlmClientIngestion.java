package ru.ilya.tsimerman.assistant.infrastructure.integration.llm;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RagLlmClientIngestion {

    private final ChatModel chatModel;
    private final VectorStore vectorStore;

    public String ask(List<Message> history, String question) {

        StringBuilder conversationContext = new StringBuilder();
        for (Message message : history) {
            if (message instanceof UserMessage) {
                conversationContext.append("User: ").append(message.getText()).append("\n");
            } else if (message instanceof AssistantMessage) {
                conversationContext.append("Assistant: ").append(message.getText()).append("\n");
            }
        }
        conversationContext.append("User: ").append(question).append("\n");

        QuestionAnswerAdvisor advisor = QuestionAnswerAdvisor
                .builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .similarityThreshold(0.6)
                        .topK(5)
                        .build())
                .build();

        return ChatClient.builder(chatModel)
                .build().prompt()
                .advisors(advisor)
                .user(conversationContext.toString())
                .call()
                .content();
    }
}
