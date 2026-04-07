package ru.ilya.tsimerman.assistant.service.port;

import ru.ilya.tsimerman.assistant.domain.common.BotCommand;

public interface TelegramService {
    void sendAnswer(String chatId, String message);
    void sendAnswer(String chatId, BotCommand command);
}
