package ru.ilya.tsimerman.assistant.service.port;

public interface LlmService {
    String ask(String conversationId, String question);
    void clearContext(String conversationId);
}
