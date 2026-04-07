package ru.ilya.tsimerman.assistant.service;

public interface ButtonCommandService {
    void handleStart(String chatId);
    void handleAbout(String chatId);
    void handleClear(String chatId);
}
