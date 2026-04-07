package ru.ilya.tsimerman.assistant.infrastructure.integration.llm;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import ru.ilya.tsimerman.assistant.domain.repository.VectorStoreRepository;

@Component
@RequiredArgsConstructor
@Slf4j
public class DocumentRunnerIngestion implements CommandLineRunner {

    private final VectorStore vectorStore;
    private final VectorStoreRepository vectorStoreRepository;
    @Value("${spring.documents.pdf.folder}")
    private String pdfFolder;

    @Override
    public void run(String... args) throws Exception {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources(pdfFolder + "*.pdf");

        if (resources.length == 0) {
            log.warn("PDF файлы не найдены в директории: {}", pdfFolder);
            return;
        }

        TextSplitter splitter = new TokenTextSplitter(
                100,
                20,
                5,
                800,
                true
        );

        for (Resource resource : resources) {
            String fileName = resource.getFilename();
            /*
             *ToDo с большими документами доделать так, чтобы
             * точечьно чистить из базы те, которых нет
             * точечьно добавлять те, которые есть
             * сейчас при старте проекта вся база vectorStore удаляется:
             * sql.init.mode: always
             * sql.init.schema-locations: classpath:sql/schema.sql
             */
//            if (vectorStoreRepository.containsDocument(fileName)) {
//                log.info("Документ уже есть в базе: {}", fileName);
//                continue;
//            }

            log.info("Добавляем документ {} в RAG", fileName);
            TikaDocumentReader reader = new TikaDocumentReader(resource);
            vectorStore.accept(splitter.apply(reader.get()));
        }
    }
}