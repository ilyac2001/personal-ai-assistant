package ru.ilya.tsimerman.assistant.domain.common;

import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

@RequiredArgsConstructor
public enum BotCommand {
    START("/start"),
    ABOUT("/about"),
    CLEAR("/clear");

    private final String commandText;

    public static Optional<BotCommand> fromText(String text) {
        return Arrays.stream(values())
                .filter(cmd -> cmd.commandText.equals(text))
                .findFirst();
    }
}