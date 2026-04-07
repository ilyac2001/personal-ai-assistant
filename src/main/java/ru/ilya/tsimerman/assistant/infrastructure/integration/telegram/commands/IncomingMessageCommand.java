package ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import ru.ilya.tsimerman.assistant.service.TelegramAssistantService;

public interface IncomingMessageCommand {

    boolean isApplicable(Message message);

    void execute(TelegramAssistantService assistantService, Message message);
}
