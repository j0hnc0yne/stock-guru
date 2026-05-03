package io.j0hnc0yne.ai.stock_guru.controller;

import io.j0hnc0yne.ai.stock_guru.vo.ChatInput;
import io.j0hnc0yne.ai.stock_guru.vo.ChatOutput;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
public class ChatController {
    private static final Logger LOG = LoggerFactory.getLogger(ChatController.class);

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/chat")
    public ChatOutput chat(@RequestBody ChatInput input,
                           HttpServletResponse response,
                           @CookieValue(value = "chatSessionId", required = false) String chatSessionId) {
        LOG.info("Received request to chat with input: {}", input);

        String sessId;
        if (StringUtils.isEmpty(chatSessionId)) {
            sessId = UUID.randomUUID().toString();
            LOG.debug("New chat session ID: {}", sessId);
            response.addCookie(new Cookie("chatSessionId", sessId));
        } else {
            sessId = chatSessionId;
            LOG.debug("Using existing chat session ID: {}", sessId);
        }

        return new ChatOutput(
                chatClient.prompt()
                    .user(input.message())
                    .advisors(a -> a.param(ChatMemory.CONVERSATION_ID,  sessId))
                    .call()
                    .content()
        );
    }
}
