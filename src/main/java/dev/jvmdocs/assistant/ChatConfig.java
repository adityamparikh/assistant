package dev.jvmdocs.assistant;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    /**
     * Number of most recent messages of a conversation sent back to the model; matches the
     * retrieve size the memory advisor used before Spring AI 1.0.
     */
    private static final int CHAT_MEMORY_MAX_MESSAGES = 100;

    @Bean
    ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(CHAT_MEMORY_MAX_MESSAGES)
                .build();
    }

}
