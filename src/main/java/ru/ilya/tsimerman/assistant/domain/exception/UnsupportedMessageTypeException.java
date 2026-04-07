package ru.ilya.tsimerman.assistant.domain.exception;

public class UnsupportedMessageTypeException extends RuntimeException {
    public UnsupportedMessageTypeException(String message) {
        super(message);
    }
}
