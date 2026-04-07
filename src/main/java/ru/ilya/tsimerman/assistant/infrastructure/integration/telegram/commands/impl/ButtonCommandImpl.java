package ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import ru.ilya.tsimerman.assistant.domain.common.BotCommand;
import ru.ilya.tsimerman.assistant.domain.exception.UnknownBotCommandException;
import ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands.IncomingMessageCommand;
import ru.ilya.tsimerman.assistant.service.ButtonCommandService;
import ru.ilya.tsimerman.assistant.service.TelegramAssistantService;

@Component
@RequiredArgsConstructor
public class ButtonCommandImpl implements IncomingMessageCommand {

    private final ButtonCommandService service;

    @Override
    public boolean isApplicable(Message message) {
        return message.isCommand();
    }

    @Override
    public void execute(TelegramAssistantService assistantService, Message message) {
        String chatId = message.getChatId().toString();
        BotCommand botCommand = BotCommand.fromText(message.getText())
                .orElseThrow(() -> new UnknownBotCommandException(
                        "Нет такой команды: " + message.getText())
                );
        switch (botCommand) {
            case START -> service.handleStart(chatId);
            case ABOUT -> service.handleAbout(chatId);
            case CLEAR -> service.handleClear(chatId);
        }
    }
}