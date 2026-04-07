# Assistant Service

## Описание
Ассистент для общения с локальной языковой моделью через Telegram.  
Позволяет получать ответы на вопросы из загруженной документации с помощью RAG (Retrieval-Augmented Generation).  
Например, мой Telegram-бот [@AskIlyaAI_bot](https://t.me/AskIlyaAI_bot) может рассказать обо мне, основываясь на моём резюме.

## Технологии
- Java 21, Spring Boot 3.5, Spring AI
- Docker для PostgreSQL и Ollama
- Gradle 9.x

## Настройка проекта

1. Переименовать `.env.example` в `.env` и заполнить переменные:

```env
POSTGRES_USERNAME=postgres
POSTGRES_PASSWORD=admin
TELEGRAM_USERNAME=YourBotUsername_bot
TELEGRAM_TOKEN=YourTelegramToken
PDF_DIRECTORY=classpath:/pdf/
OLLAMA_MODEL=qwen3:8b
OLLAMA_EMBEDDING_MODEL=mxbai-embed-large
EMBEDDING_MODEL_DIMENSIONS=1024
```
- `OLLAMA_MODEL` — модель для генерации ответов.  
- `OLLAMA_EMBEDDING_MODEL` — модель для поиска информации в загруженной документации.  
- `EMBEDDING_MODEL_DIMENSIONS` — размерность эмбеддингов (важно, чтобы соответствовала выбранной embedding-модели).  
- Подробности о моделях см. на сайте [Ollama](https://ollama.com/search).

2. Запустить контейнеры Docker Compose для PostgreSQL и Ollama:
```bash
docker-compose up -d
```

3. Подключиться к контейнеру Ollama:
```powershell
docker exec -it llm /bin/sh
```
4. Внутри контейнера скачать модели, указанные в .env:
```bash
ollama pull qwen3:8b
ollama pull mxbai-embed-large
ollama list # убедиться, что модели загружены
```
5. Собрать и запустить приложение:
```bash
./gradlew build
```
- macOS / Linux:
```bash
export $(cat .env | xargs) && ./gradlew bootRun
```
- Windows (PowerShell):
```bash
Get-Content .env | ForEach-Object { $parts = $_ -split '='; [System.Environment]::SetEnvironmentVariable($parts[0], $parts[1]) }
./gradlew bootRun
```

## Возможности
- Интеграция с Telegram: общение через бота
- RAG: добавление документов и использование их содержимого в ответах
- Хранение данных в PostgreSQL с поддержкой векторных индексов (pgvector)
- Поддержка загрузки документов в формате PDF, DOCX и др.
- Использование Spring AI и Ollama для генерации ответов

## Примечания
- Файл .env не хранится в репозитории. Используйте .env.example как шаблон.
- Для добавления новых документов поместите их в src/main/resources/pdf/ перед запуском приложени.
- Если документация не добавлена в src/main/resources/pdf/, бот работает как обычная локальная LLM с памятью переписки.
- Сейчас данный бот обрабатывает только текстовые сообщения.

## Планы по развитию

- **Параллельная обработка запросов** — чтобы бот мог быстрее отвечать нескольким пользователям одновременно.
- **Tool-интеграции** — например, отправка уведомления владельцу на почту, если ответ не найден в RAG или пользователь сообщил об ошибке.
- **Кеширование частых вопросов** — чтобы не обращаться к LLM повторно для одинаковых запросов и ускорить ответы.