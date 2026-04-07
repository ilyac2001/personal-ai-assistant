package ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands.IncomingMessageCommand;
import ru.ilya.tsimerman.assistant.service.TelegramAssistantService;

@Component
public class TextCommandImpl implements IncomingMessageCommand {
    @Override
    public boolean isApplicable(Message message) {
        return message.hasText();
    }

    @Override
    public void execute(TelegramAssistantService assistantService, Message message) {
        String chatId = message.getChatId().toString();
        String incomingMessage = message.getText();
        assistantService.handleTextMessage(chatId, incomingMessage);
    }
}
