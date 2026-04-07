package ru.ilya.tsimerman.assistant.domain.repository;

public interface VectorStoreRepository {
    boolean containsDocument(String fileName);
}
