package ru.ilya.tsimerman.assistant.domain.common;


import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public enum BotMessages {
    START(BotCommand.START, "Добро пожаловать в бот!"),
    ABOUT(BotCommand.ABOUT, "Это персональный AI-ассистент."),
    CLEAR(BotCommand.CLEAR, "Контекст очищен.");

    private final BotCommand command;
    private final String message;

    public static Optional<String> getMessage(BotCommand command) {
        return Arrays.stream(values())
                .filter(msg -> msg.command == command)
                .map(msg -> msg.message)
                .findFirst();
    }
}