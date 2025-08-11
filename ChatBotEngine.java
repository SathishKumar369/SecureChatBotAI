package service;

import java.util.List;


public class ChatBotEngine{
   public String generateResponse(String latestMessage, List<String> history) {
        
        // Example: If conversation is getting long, mention it
        if (history.size() > 10) {
            return "We've been chatting for a while! Do you want to switch topics?";
        }

        // Example: Simple keyword matching
        if (latestMessage.toLowerCase().contains("hello") 
            || latestMessage.toLowerCase().contains("hi")) {
            return "Hello! How’s your day going so far?";
        }

        if (latestMessage.toLowerCase().contains("weather")) {
            return "I can't check the real-time weather, but I hope it's nice where you are!";
        }

        if (latestMessage.toLowerCase().contains("bye")) {
            return "Goodbye for now! Stay safe.";
        }

        // Example: Refer to earlier conversation
        if (history.size() >= 4) {
            String earlierMessage = history.get(history.size() - 4);
            return "Earlier you mentioned: '" + earlierMessage.replace("User: ", "") + 
                   "'. Can you tell me more about that?";
        }

        // Default fallback
        return "That’s interesting! Tell me more.";
    }
}