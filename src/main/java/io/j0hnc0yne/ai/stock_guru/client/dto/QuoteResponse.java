package io.j0hnc0yne.ai.stock_guru.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record QuoteResponse(
        String symbol,
        String name,
        String exchange,
        String currency,
        String datetime,
        String open,
        String high,
        String low,
        String close,
        String volume,
        @JsonProperty("previous_close") String previousClose,
        String change,
        @JsonProperty("percent_change") String percentChange,
        @JsonProperty("average_volume") String averageVolume,
        @JsonProperty("is_market_open") boolean isMarketOpen,
        @JsonProperty("fifty_two_week") FiftyTwoWeek fiftyTwoWeek
) {}
