package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ChatAgentLogicalTest {
    @Autowired
    ChatAgent agent;

    @Test
    void testSimpleMathQuestion() {
        String question = "What is 2 + 2?";
        System.out. println( "Q: "+question);
        String answer = agent.ask(question);
        System.out. println( "A: "+answer);
        assertTrue(answer.trim().contains("4"), "Expected answer to contain '4', got: " + answer);
    }

    @Test
    void testCapitalOfFrance() {
        String question = "What is the capital of France?";
        System.out. println( "Q: "+question);
        String answer = agent.ask(question);
        System.out. println( "A: "+answer);
        assertTrue(answer.toLowerCase().contains("paris"), "Expected answer to contain 'paris', got: " + answer);
    }

    @Test
    void testAuthorOf1984() {
        String question = "Who wrote '1984'?";
        System.out. println( "Q: "+question);
        String answer = agent.ask(question);
        System.out. println( "A: "+answer);
        assertTrue(answer.toLowerCase().contains("orwell"), "Expected answer to contain 'orwell', got: " + answer);
    }

    @Test
    void testBoilingPointOfWater() {
        String question = "What is the boiling point of water in Celsius?";
        System.out. println( "Q: "+question);
        String answer = agent.ask(question);
        System.out. println( "A: "+answer);
        assertTrue(answer.contains("100"), "Expected answer to contain '100', got: " + answer);
    }

    @Test
    void testSimpleLogicPuzzle() {
        String question = "If a train leaves at 3 PM and arrives at 5 PM, how long is the journey?";
        System.out. println( "Q: "+question);
        String answer = agent.ask(question);
        System.out. println( "A: "+answer);
        assertTrue(answer.contains("2"), "Expected answer to contain '2', got: " + answer);
    }
}
