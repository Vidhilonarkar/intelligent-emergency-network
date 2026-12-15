package generator;

import java.time.LocalDateTime;
import java.util.Scanner;

import main.EmergencyType;
import main.Message;
import main.Priority;

public class UserMessageGenerator {

    private Scanner scanner = new Scanner(System.in);
    private int messageId = 1;

    public Message generateMessage() {

        System.out.println("\n========== NEW EMERGENCY MESSAGE ==========");

        // Sender
        System.out.println("Choose Sender:");
        System.out.println("1. AMBULANCE");
        System.out.println("2. FIRE_BRIGADE");
        System.out.println("3. POLICE");
        System.out.println("4. HOSPITAL");
        System.out.println("5. CITIZEN");

        int senderChoice = scanner.nextInt();

        // Receiver
        System.out.println("\nChoose Receiver:");
        System.out.println("1. HOSPITAL");

        int receiverChoice = scanner.nextInt();

        // Priority
        System.out.println("\nChoose Priority:");
        System.out.println("1. HIGH");
        System.out.println("2. MEDIUM");
        System.out.println("3. LOW");

        int priorityChoice = scanner.nextInt();
        scanner.nextLine();

        // Message
        System.out.print("\nEnter Emergency Message : ");
        String content = scanner.nextLine();

        EmergencyType sender = EmergencyType.values()[senderChoice - 1];
        EmergencyType receiver = EmergencyType.HOSPITAL;
        Priority priority = Priority.values()[priorityChoice - 1];

        return new Message(
                messageId++,
                sender,
                receiver,
                content,
                priority,
                LocalDateTime.now()
        );
    }
}