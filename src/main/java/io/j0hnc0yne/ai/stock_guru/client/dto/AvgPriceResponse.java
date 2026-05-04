package io.j0hnc0yne.ai.stock_guru.client.dto;

import java.util.List;

public record AvgPriceResponse(
        AvgPriceMeta meta,
        List<AvgPriceValue> values,
        String status
) {}
