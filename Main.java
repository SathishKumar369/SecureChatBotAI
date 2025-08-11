import service.ChatBotEngine;
import ui.ChatBotConsole;
import util.UserAuth;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserAuth auth = new UserAuth();

        System.out.println("=== Welcome to SecureChatBotAI ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (auth.authenticate(username, password)) {
            System.out.println("Login successful! Starting chat...");
            ChatBotEngine engine = new ChatBotEngine();
            ChatBotConsole console = new ChatBotConsole(engine);
            console.start();
        } else {
            System.out.println("Invalid login. Exiting...");
        }

        scanner.close();
    }
}
