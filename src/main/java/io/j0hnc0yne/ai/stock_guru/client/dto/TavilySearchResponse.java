package io.j0hnc0yne.ai.stock_guru.client.dto;

import java.util.List;

public record TavilySearchResponse(
        String query,
        List<TavilyResult> results
) {}
