package io.j0hnc0yne.ai.stock_guru.tools;

import io.j0hnc0yne.ai.stock_guru.client.TwelveDataClient;
import io.j0hnc0yne.ai.stock_guru.retriever.WebNewsRetriever;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StockDataTools {

    private static final Logger LOG = LoggerFactory.getLogger(StockDataTools.class);

    private final TwelveDataClient twelveDataClient;
    private final WebNewsRetriever webNewsRetriever;
    private final String apiKey;

    public StockDataTools(TwelveDataClient twelveDataClient, WebNewsRetriever webNewsRetriever,
                          @Value("${twelvedata.api-key}") String apiKey) {
        this.twelveDataClient = twelveDataClient;
        this.webNewsRetriever = webNewsRetriever;
        this.apiKey = apiKey;
    }

    @Tool(description = "Get the current stock quote for a given ticker symbol, including price, volume, change, and 52-week range")
    public String getStockQuote(@ToolParam(description = "Stock Ticker") String ticker) {
        LOG.debug("getStockQuote called with ticker={}", ticker);
        var quote = twelveDataClient.getQuote(ticker, apiKey);
        var range = quote.fiftyTwoWeek() != null ? quote.fiftyTwoWeek().range() : "N/A";
        return """
                Stock: %s (%s)
                Exchange: %s | Currency: %s
                As of: %s
                Open: %s | High: %s | Low: %s | Close: %s
                Volume: %s | Avg Volume: %s
                Change: %s (%s%%)
                Previous Close: %s
                52-Week Range: %s
                Market Open: %s
                """.formatted(
                quote.name(), quote.symbol(), quote.exchange(), quote.currency(),
                quote.datetime(), quote.open(), quote.high(), quote.low(), quote.close(),
                quote.volume(), quote.averageVolume(),
                quote.change(), quote.percentChange(),
                quote.previousClose(), range, quote.isMarketOpen()
        );
    }

    @Tool(description = "Get the average daily price for a stock between two dates. Dates must be in 'yyyy-MM-dd HH:mm:ss' format (e.g. '2026-04-01 00:00:00')")
    public String getAverageDailyPrice(@ToolParam(description = "Stock Ticker") String ticker, @ToolParam(description = "Start Date") String startDate, @ToolParam(description = "End Date") String endDate) {
        LOG.debug("getAverageDailyPrice called with ticker={}, startDate={}, endDate={}", ticker, startDate, endDate);
        var response = twelveDataClient.getAvgPrice(apiKey, ticker, "1day", "JSON", startDate, endDate);
        if (response.values() == null || response.values().isEmpty()) {
            return "No average price data available for " + ticker + " between " + startDate + " and " + endDate;
        }
        var sb = new StringBuilder("Average Daily Prices for ").append(ticker).append(":\n");
        response.values().forEach(v -> sb.append(v.datetime()).append(": $").append(v.avgprice()).append("\n"));
        return sb.toString();
    }

    @Tool(description = "Search for recent news articles about a stock using its ticker symbol")
    public String searchStockNews(@ToolParam(description = "Stock Ticker") String ticker) {
        LOG.debug("searchStockNews called with ticker={}", ticker);
        var docs = webNewsRetriever.retrieve(ticker + " stock news");
        if (docs.isEmpty()) {
            return "No recent news found for " + ticker;
        }
        var sb = new StringBuilder("Recent news for ").append(ticker).append(":\n");
        docs.forEach(doc -> {
            var title = doc.getMetadata().getOrDefault("title", "Untitled");
            var url = doc.getMetadata().getOrDefault("url", "");
            sb.append("\n- ").append(title).append("\n  URL: ").append(url)
              .append("\n  ").append(doc.getText()).append("\n");
        });
        return sb.toString();
    }
}
