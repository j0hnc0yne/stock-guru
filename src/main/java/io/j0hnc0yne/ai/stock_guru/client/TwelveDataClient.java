package io.j0hnc0yne.ai.stock_guru.client;

import io.j0hnc0yne.ai.stock_guru.client.dto.AvgPriceResponse;
import io.j0hnc0yne.ai.stock_guru.client.dto.QuoteResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface TwelveDataClient {

    @GetExchange("/quote")
    QuoteResponse getQuote(@RequestParam String symbol, @RequestParam String apikey);

    @GetExchange("/avgprice")
    AvgPriceResponse getAvgPrice(
            @RequestParam String apikey,
            @RequestParam String symbol,
            @RequestParam String interval,
            @RequestParam String format,
            @RequestParam("start_date") String startDate,
            @RequestParam("end_date") String endDate
    );
}
