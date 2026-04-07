package ru.ilya.tsimerman.assistant.infrastructure.handler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class GlobalExceptionHandler { //toDo чтобы этот класс ловил асинхронные задачи
    public void handle(Exception e) {
        log.error(e.getMessage());
    }
}
