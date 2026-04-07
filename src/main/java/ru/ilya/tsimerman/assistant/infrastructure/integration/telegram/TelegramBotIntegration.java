package ru.ilya.tsimerman.assistant.infrastructure.integration.telegram;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import ru.ilya.tsimerman.assistant.config.TelegramBotProperties;
import ru.ilya.tsimerman.assistant.infrastructure.handler.GlobalExceptionHandler;
import ru.ilya.tsimerman.assistant.infrastructure.integration.telegram.commands.IncomingMessageCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.BotSession;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.AfterBotRegistration;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.ilya.tsimerman.assistant.service.TelegramAssistantService;

@Slf4j
@Component
@RequiredArgsConstructor
public class TelegramBotIntegration implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer, TelegramBot {

    private final TelegramBotProperties properties;
    private final CommandMessageFactory commandMessageFactory;
    private final TelegramAssistantService assistantService;
    private final GlobalExceptionHandler globalExceptionHandler;

    private TelegramClient telegramClient;
    private String token;
    private String name;

    @PostConstruct
    private void init() {
        this.token = properties.token();
        this.name = properties.username();
        this.telegramClient = new OkHttpTelegramClient(token);
    }

    @Override
    public String getBotToken() {
        return token;
    }

    @Override
    public LongPollingUpdateConsumer getUpdatesConsumer() {
        return this;
    }

    @Override
    public void consume(Update update) {
        try {
            IncomingMessageCommand command = commandMessageFactory.deserialize(update);
            command.execute(assistantService, update.getMessage());
        } catch (Exception e) {
            globalExceptionHandler.handle(e);
        }
    }

    @AfterBotRegistration
    public void afterRegistration(BotSession botSession) {
        log.info("Телеграм бот зарегистрирован: {}. Статус run: {}",
                this.name, botSession.isRunning());
    }

    public void produce(long chatId, String text) {
        try {
            telegramClient.execute(SendMessage.builder()
                    .chatId(chatId)
                    .text(text)
                    .build());
        } catch (TelegramApiException e) {
            log.error("Ошибка при отправке сообщения. ChatId: {}, Ответ: {}, Причина: {}",
                    chatId, text, e.getMessage(), e);
        }
    }

}
