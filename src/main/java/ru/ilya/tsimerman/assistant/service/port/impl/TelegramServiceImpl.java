package ru.ilya.tsimerman.assistant.service.port.impl;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import ru.ilya.tsimerman.assistant.domain.common.BotCommand;
import ru.ilya.tsimerman.assistant.domain.common.BotMessages;
import ru.ilya.tsimerman.assistant.domain.exception.MissingBotMessageException;
import ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.TelegramBot;
import ru.ilya.tsimerman.assistant.service.port.TelegramService;

@Service
public class TelegramServiceImpl implements TelegramService {

    private final TelegramBot telegramBot;

    public TelegramServiceImpl(@Lazy TelegramBot telegramBot) {
        this.telegramBot = telegramBot;
    }

    public void sendAnswer(String chatId, String message) {
        telegramBot.produce(Long.parseLong(chatId), message);
    }

    @Override
    public void sendAnswer(String chatId, BotCommand command) {
        String result = BotMessages.getMessage(command)
                .orElseThrow(() -> new MissingBotMessageException(
                        "Нет сообщения для команды: " + command.name())
                );
        telegramBot.produce(Long.parseLong(chatId), result);
    }
}
