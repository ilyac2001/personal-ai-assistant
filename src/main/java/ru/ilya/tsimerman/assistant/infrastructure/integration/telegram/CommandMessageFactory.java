package ru.ilya.tsimerman.assistant.infrastructure.integration.telegram;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import ru.ilya.tsimerman.assistant.domain.exception.UnsupportedMessageTypeException;
import ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands.IncomingMessageCommand;
import ru.ilya.tsimerman.assistant.service.TelegramAssistantService;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class CommandMessageFactory {

    private final List<IncomingMessageCommand> handlers;

    public IncomingMessageCommand deserialize(Update update) throws Exception {
        if (update.hasMessage() && update.getMessage().isUserMessage()) {
            Message m = update.getMessage();
            return this.handlers.stream()
                    .filter(h -> h.isApplicable(m))
                    .findFirst()
                    .orElse(new IncomingMessageCommand() {
                        @Override
                        public boolean isApplicable(Message m) { return true; }

                        @Override
                        public void execute(TelegramAssistantService as, Message m) {
                            as.handleUnsupportedMessage(m.getChatId().toString());
                            log.info("UnsupportedMessage поведение по умолчанию");
                        }
                    });
        } else {
            throw new UnsupportedMessageTypeException(
                    "Бот умеет обрабатывать только обычное сообщение от пользователя в личном чате"
            );
        }
    }
}
