package ru.ilya.tsimerman.assistant.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "spring.telegram.bot")
public record TelegramBotProperties(
        @NotBlank String username,
        @NotBlank String token
) {}