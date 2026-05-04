package io.j0hnc0yne.ai.stock_guru.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FiftyTwoWeek(
        String low,
        String high,
        @JsonProperty("low_change") String lowChange,
        @JsonProperty("high_change") String highChange,
        @JsonProperty("low_change_percent") String lowChangePercent,
        @JsonProperty("high_change_percent") String highChangePercent,
        String range
) {}
