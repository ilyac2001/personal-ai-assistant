package ru.ilya.tsimerman.assistant.domain.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.ilya.tsimerman.assistant.domain.repository.VectorStoreRepository;

@Repository
@RequiredArgsConstructor
public class VectorStoreRepositoryImpl implements VectorStoreRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public boolean containsDocument(String fileName) {
        String sql = """
                SELECT EXISTS (
                    SELECT 1
                    FROM vector_store
                    WHERE metadata ->> 'source' = ?
                )
                """;

        Boolean exists = jdbcTemplate.queryForObject(sql, Boolean.class, fileName);
        return Boolean.TRUE.equals(exists);
    }
}
