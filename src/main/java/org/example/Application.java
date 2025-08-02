package org.example;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import java.util.Random;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public ChatAgent chatAgent(ChatClient.Builder builder) {
        return new ChatAgent(builder.build());
    }

//    @Bean
//    CommandLineRunner cli(ChatAgent chatAgent, ConfigurableApplicationContext context) {
//        return args -> {
//            // Array of different joke prompts to add variety
//            String[] prompts = {
//                "Tell me a funny joke about robots",
//                "Give me a programming joke",
//                "Tell me a joke about computers",
//                "Share a tech-related joke",
//                "Tell me a joke about artificial intelligence"
//            };
//            Random random = new Random();
//            String selectedPrompt = prompts[random.nextInt(prompts.length)];
//
//            System.out.println("\nSpring AI Hello World!");
//            System.out.println("USER: " + selectedPrompt);
//            System.out.println("ASSISTANT: " + chatAgent.ask(selectedPrompt));
//            System.out.println("\nHello World demo completed!");
//            context.close();
//        };
//    }
}

// New ChatAgent class for easier testing
class ChatAgent {
    private final ChatClient chatClient;

    public ChatAgent(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String ask(String prompt) {
        return chatClient.prompt(prompt).call().content();
    }
}
