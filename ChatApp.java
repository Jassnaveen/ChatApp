import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class ChatApp {

    // ===== USER CLASS =====
    static class User {
        private String name;

        public User(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    // ===== MESSAGE CLASS =====
    static class Message {
        private User sender;
        private String content;
        private LocalDateTime time;

        public Message(User sender, String content) {
            this.sender = sender;
            this.content = content;
            this.time = LocalDateTime.now();
        }

        public void display() {
            System.out.println(sender.getName() + " [" + time + "]: " + content);
        }
    }

    // ===== CHATROOM CLASS =====
    static class ChatRoom {
        private ArrayList<Message> messages = new ArrayList<>();

        public void sendMessage(User user, String text) {
            Message msg = new Message(user, text);
            messages.add(msg);
            System.out.println("Message sent!");
        }

        public void showChatHistory() {
            if (messages.isEmpty()) {
                System.out.println("No messages yet.");
                return;
            }

            System.out.println("\n--- Chat History ---");
            for (Message msg : messages) {
                msg.display();
            }
        }
    }

    // ===== MAIN PROGRAM =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChatRoom chat = new ChatRoom();

        System.out.print("Enter your name: ");
        User user = new User(sc.nextLine());

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Send Message");
            System.out.println("2. View Chat History");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter message: ");
                    String text = sc.nextLine();
                    chat.sendMessage(user, text);
                    break;

                case 2:
                    chat.showChatHistory();
                    break;

                case 3:
                    System.out.println("Exiting chat...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
