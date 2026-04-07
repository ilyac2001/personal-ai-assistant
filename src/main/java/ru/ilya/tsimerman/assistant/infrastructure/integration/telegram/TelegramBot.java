package ru.ilya.tsimerman.assistant.infrastructure.integration.telegram;

public interface TelegramBot {
    void produce(long chatId, String text);
}
