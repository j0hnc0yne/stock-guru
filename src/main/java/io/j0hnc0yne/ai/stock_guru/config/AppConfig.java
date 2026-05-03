package io.j0hnc0yne.ai.stock_guru.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;

@Configuration
public class AppConfig {

    private static final String SYSTEM_PROMPT = """
                You are a helpful financial analyst that can provide analysis and recommendations about
                a stock based on it's past history, future potential, and external factors. You will be 
                given a stock ticker symbol and you should provide a detailed analysis of the stock, 
                including its historical performance, future potential, and any external factors that 
                may affect its performance. You should also provide a recommendation on whether 
                to buy, hold, or sell the stock based on your analysis.
                
                Please return response in basic HTML format that can be rendered in a webpage chat window.
            """;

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
    ChatClient chatClient(ChatClient.Builder ai, PromptChatMemoryAdvisor promptChatMemoryAdvisor) {
        return ai
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(promptChatMemoryAdvisor)
                //.defaultTools(new DateTimeTools())
                .build();
    }
}

//class DateTimeTools {
//
//    @Tool(description = "Get the current date and time in the user's timezone")
//    String getCurrentDateTime() {
//        return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
//    }
//
//}