package queue;

import java.util.concurrent.PriorityBlockingQueue;

import logger.LogManager;
import main.Message;

public class MessageQueue {

    private PriorityBlockingQueue<Message> queue;

    public MessageQueue() {
        queue = new PriorityBlockingQueue<>();
    }

    public void addMessage(Message message) {

        queue.offer(message);

        System.out.println("Message added to Priority Queue.");

        LogManager.log("Added To Queue -> Message ID : "
                + message.getMessageId());
    }

    public Message processMessage() {

        Message message = queue.poll();

        if (message != null) {

            LogManager.log("Removed From Queue -> Message ID : "
                    + message.getMessageId());

        }

        return message;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int getQueueSize() {
        return queue.size();
    }
}