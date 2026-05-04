package io.j0hnc0yne.ai.stock_guru.client.dto;

public record TavilyResult(
        String title,
        String url,
        String content,
        double score
) {}
