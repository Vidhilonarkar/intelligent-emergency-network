package processor;

import logger.LogManager;
import main.Message;
import monitor.StatisticsManager;
import queue.MessageQueue;

public class MessageProcessor implements Runnable {

    private MessageQueue queue;
    private StatisticsManager statistics;

    public MessageProcessor(MessageQueue queue, StatisticsManager statistics) {
        this.queue = queue;
        this.statistics = statistics;
    }

    @Override
    public void run() {

        while (true) {

            Message message = queue.processMessage();

            if (message == null) {
                break;
            }

            // Update statistics
            statistics.messageProcessed();

            // Log the processed message
            LogManager.log(
                    Thread.currentThread().getName()
                    + " Processed Message ID : "
                    + message.getMessageId());

            // Display on console
            System.out.println(
                    Thread.currentThread().getName()
                            + " processed -> "
                            + message);

            try {
                Thread.sleep(1000); // Simulate processing time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}