package ru.ilya.tsimerman.assistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class PersonalAssistantApplication {
    public static void main(String[] args) {
        SpringApplication.run(PersonalAssistantApplication.class, args);
    }
}
