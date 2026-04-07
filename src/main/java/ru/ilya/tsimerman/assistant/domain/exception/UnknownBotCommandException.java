package ru.ilya.tsimerman.assistant.domain.exception;

public class UnknownBotCommandException extends RuntimeException {
    public UnknownBotCommandException(String message) {
        super(message);
    }
}
