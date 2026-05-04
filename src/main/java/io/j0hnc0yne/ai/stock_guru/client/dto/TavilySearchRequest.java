package io.j0hnc0yne.ai.stock_guru.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TavilySearchRequest(
        @JsonProperty("api_key") String apiKey,
        String query,
        @JsonProperty("max_results") int maxResults
) {}
