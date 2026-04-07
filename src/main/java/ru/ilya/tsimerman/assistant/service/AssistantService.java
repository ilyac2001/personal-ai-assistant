package ru.ilya.tsimerman.assistant.service;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ilya.tsimerman.assistant.domain.common.BotCommand;
import ru.ilya.tsimerman.assistant.service.port.LlmService;
import ru.ilya.tsimerman.assistant.service.port.TelegramService;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssistantService implements TelegramAssistantService {
    private final LlmService llmService;
    private final TelegramService telegramService;

    @Override
    public void handleTextMessage(String chatId, String incomingMessage) {
        //ToDo 1 tool - отправить сообщение, если не нашёл информации.
        // 2 tool - отправить сообщение, если пользователь попросил отправить сообщение об ошибке
        String outcomingMessage;
        outcomingMessage = llmService.ask(chatId, incomingMessage);
        //для начала кинуть пользователю, что llm думает, по окончанию - отправить ответ
        //сделать ассинхронный запрос в llm
        telegramService.sendAnswer(chatId, outcomingMessage); //ToDo сделать это как event мб: взял в работу / закончил работу
        // убрать Lazy telegramService разрыва циклической зависимости
        /*
        ┌─────┐
        |  telegramBot
        ↑     ↓
        |  assistantService
        ↑     ↓
        |  telegramService
        └─────┘
        * */
    }

    @Override
    public void handleUnsupportedMessage(String chatId) {
        telegramService.sendAnswer(chatId, "я пока умею принимать только текст\uD83D\uDC49\uD83D\uDC48");
    }

    //@Override
    public void handleCommand(String chatId, String incomingCommand) {
        //ToDo как tool каждую кнопку-команду:
        //  about - вернуть статический текст из telegramService (то описание этого метода "пользователь попросил рассказать о боте")
        //  очистить контекст - очистить репозиторий в llmService то описание этого метода "пользователь попросил очистить / забыть контекст llm")
        //ToDo методы только как tool для llm, если llm  так решила:
        //  llm не нашла ответ в RAG: на сообщение пользователя - перенаправить его сообщение в ЛС
        //  пользователь написал: в работе бота ошибка - перенаправить его сообщение в ЛС
        //String result = telegramService.executeCommand(chatId, incomingCommand);
        telegramService.sendAnswer(chatId, "я обязательно определю кнопку-команду и что-то сделаю");
    }

    @Override
    public void handleStart(String chatId) {
        telegramService.sendAnswer(chatId, BotCommand.START);
    }

    @Override
    public void handleAbout(String chatId) {
        telegramService.sendAnswer(chatId, BotCommand.ABOUT);
    }

    @Override
    public void handleClear(String chatId) {
        llmService.clearContext(chatId);
        telegramService.sendAnswer(chatId, BotCommand.CLEAR);
    }
}
