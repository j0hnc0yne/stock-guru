package io.j0hnc0yne.ai.stock_guru.retriever;

import org.springframework.ai.document.Document;

import java.util.List;

@FunctionalInterface
public interface DocumentRetriever {
    List<Document> retrieve(String query);
}
