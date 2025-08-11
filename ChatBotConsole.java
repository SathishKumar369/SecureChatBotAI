
package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import service.ChatBotEngine;

public class ChatBotConsole {
    private ChatBotEngine botEngine;
    private List<String> conversationHistory;

    public ChatBotConsole(ChatBotEngine botEngine) {
        this.botEngine = botEngine;
        this.conversationHistory = new ArrayList<>();
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Welcome to SecureChatBotAI ===");
        System.out.println("Type 'exit' to quit at any time.");
        System.out.println("-----------------------------------");

        while (true) {
            System.out.print("You: ");
            String userMessage = scanner.nextLine().trim();

            if (userMessage.equalsIgnoreCase("exit")) {
                System.out.println("Bot: Goodbye! Talk to you soon.");
                break;
            }

            // Store user input
            conversationHistory.add("User: " + userMessage);

            // Generate AI response using full history
            String botReply = botEngine.generateResponse(userMessage, conversationHistory);

            // Store bot reply
            conversationHistory.add("Bot: " + botReply);

            System.out.println("Bot: " + botReply);
        }

        scanner.close();
    }
}
