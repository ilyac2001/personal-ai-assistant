package ru.ilya.tsimerman.assistant.domain.exception;

public class MissingBotMessageException extends RuntimeException {
    public MissingBotMessageException(String message) {
        super(message);
    }
}
