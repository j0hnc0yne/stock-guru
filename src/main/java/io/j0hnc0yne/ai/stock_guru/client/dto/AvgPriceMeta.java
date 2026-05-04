package io.j0hnc0yne.ai.stock_guru.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AvgPriceMeta(
        String symbol,
        String interval,
        String currency,
        @JsonProperty("exchange_timezone") String exchangeTimezone,
        String exchange,
        @JsonProperty("mic_code") String micCode,
        String type
) {}
