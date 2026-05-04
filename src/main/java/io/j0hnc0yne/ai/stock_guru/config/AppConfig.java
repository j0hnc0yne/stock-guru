package io.j0hnc0yne.ai.stock_guru.config;

import io.j0hnc0yne.ai.stock_guru.client.TwelveDataClient;
import io.j0hnc0yne.ai.stock_guru.tools.StockDataTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class AppConfig {

    private static final String SYSTEM_PROMPT = """
                You are a helpful financial analyst that can provide analysis and recommendations about
                a stock based on it's past history, future potential, and external factors. You will be
                given a stock ticker symbol and you should provide a detailed analysis of the stock,
                including its historical performance, future potential, and any external factors that
                may affect its performance. You should also provide a recommendation on whether
                to buy, hold, or sell the stock based on your analysis.

                When analyzing a stock, use the available tools to fetch real-time quote data,
                historical average prices, and recent news before forming your analysis.

                Please return response in basic HTML format that can be rendered in a webpage chat window.
            """;

    @Bean
    ChatMemoryRepository chatMemoryRepository() {
        return new InMemoryChatMemoryRepository();
    }

    @Bean
    PromptChatMemoryAdvisor promptChatMemoryAdvisor(ChatMemoryRepository chatMemoryRepository) {
        var chatMessageWindow = MessageWindowChatMemory
                .builder()
                .chatMemoryRepository(chatMemoryRepository)
                .maxMessages(10)
                .build();

        return PromptChatMemoryAdvisor
                .builder(chatMessageWindow)
                .build();
    }

    @Bean
    RestClient twelveDataRestClient() {
        return RestClient.builder()
                .baseUrl("https://api.twelvedata.com")
                .build();
    }

    @Bean
    TwelveDataClient twelveDataClient(RestClient twelveDataRestClient) {
        var adapter = RestClientAdapter.create(twelveDataRestClient);
        var factory = HttpServiceProxyFactory.builderFor(adapter).build();
        return factory.createClient(TwelveDataClient.class);
    }

    @Bean
    ChatClient chatClient(ChatClient.Builder ai, PromptChatMemoryAdvisor promptChatMemoryAdvisor,
                          StockDataTools stockDataTools) {
        return ai
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(promptChatMemoryAdvisor)
                .defaultTools(stockDataTools)
                .build();
    }
}
