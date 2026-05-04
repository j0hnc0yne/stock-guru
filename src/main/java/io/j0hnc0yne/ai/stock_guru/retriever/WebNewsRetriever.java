package io.j0hnc0yne.ai.stock_guru.retriever;

import io.j0hnc0yne.ai.stock_guru.client.dto.TavilySearchRequest;
import io.j0hnc0yne.ai.stock_guru.client.dto.TavilySearchResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
public class WebNewsRetriever implements DocumentRetriever {

    private static final Logger LOG = LoggerFactory.getLogger(WebNewsRetriever.class);

    private final RestClient tavilyClient;
    private final String apiKey;

    public WebNewsRetriever(@Value("${tavily.api-key}") String apiKey) {
        this.apiKey = apiKey;
        this.tavilyClient = RestClient.builder()
                .baseUrl("https://api.tavily.com")
                .build();
    }

    @Override
    public List<Document> retrieve(String query) {
        LOG.debug("retrieve called with query={}", query);
        var request = new TavilySearchRequest(apiKey, query, 5);
        var response = tavilyClient.post()
                .uri("/search")
                .body(request)
                .retrieve()
                .body(TavilySearchResponse.class);

        if (response == null || response.results() == null) {
            return List.of();
        }

        return response.results().stream()
                .map(r -> new Document(r.content(), Map.of("title", r.title(), "url", r.url())))
                .toList();
    }
}
