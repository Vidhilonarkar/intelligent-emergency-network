package main;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exporter.JsonExporter;
import exporter.StatisticsExporter;
import generator.MessageGenerator;
import generator.UserMessageGenerator;
import monitor.StatisticsManager;
import processor.MessageProcessor;
import queue.MessageQueue;

public class Main {

    public static void main(String[] args) {

        StatisticsManager statistics = new StatisticsManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("========== IECN ==========");
        System.out.println("1. Random Simulation");
        System.out.println("2. User Input");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();
        MessageGenerator generator = new MessageGenerator();
        UserMessageGenerator userGenerator = new UserMessageGenerator();
        MessageQueue queue = new MessageQueue();

        // Store all generated messages
        List<Message> allMessages = new ArrayList<>();

        System.out.println("========== IECN ==========\n");

        if (choice == 1) {

            for (int i = 1; i <= 10; i++) {

                Message message = generator.generateMessage();

                statistics.messageGenerated(message);
                queue.addMessage(message);
            }

        } else if (choice == 2) {

        	scanner.nextLine(); // Clear the newline after nextInt()

        	String continueChoice;

        	do {

        	    Message message = userGenerator.generateMessage();

        	    statistics.messageGenerated(message);
        	    queue.addMessage(message);

        	    System.out.print("\nDo you want to add another message? (yes/no): ");
        	    continueChoice = scanner.nextLine();

        	} while (continueChoice.equalsIgnoreCase("yes"));

        } else {

            System.out.println("Invalid Choice");
            return;
        }

        // Export messages to JSON file
        JsonExporter.exportMessages(allMessages);
        StatisticsExporter.export(statistics);

        System.out.println("Messages in Queue : " + queue.getQueueSize());

        System.out.println("\nStarting Operators...\n");

        Thread operator1 = new Thread(new MessageProcessor(queue, statistics), "Operator-1");
        Thread operator2 = new Thread(new MessageProcessor(queue, statistics), "Operator-2");
        Thread operator3 = new Thread(new MessageProcessor(queue, statistics), "Operator-3");

        operator1.start();
        operator2.start();
        operator3.start();

        try {

            operator1.join();
            operator2.join();
            operator3.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print final report
        statistics.printReport(queue.getQueueSize());

    }
}