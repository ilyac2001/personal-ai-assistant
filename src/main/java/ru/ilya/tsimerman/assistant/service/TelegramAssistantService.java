package ru.ilya.tsimerman.assistant.service;

public interface TelegramAssistantService extends ButtonCommandService {

    void handleTextMessage(String chatId, String incomingMessage);

    void handleUnsupportedMessage(String chatId);
}
