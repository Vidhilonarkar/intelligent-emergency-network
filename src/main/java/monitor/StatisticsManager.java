package monitor;

import main.Message;
import main.Priority;

public class StatisticsManager {

    private int totalGenerated;
    private int totalProcessed;

    private int highPriorityCount;
    private int mediumPriorityCount;
    private int lowPriorityCount;

    public void messageGenerated(Message message) {

        totalGenerated++;

        if (message.getPriority() == Priority.HIGH)
            highPriorityCount++;

        else if (message.getPriority() == Priority.MEDIUM)
            mediumPriorityCount++;

        else
            lowPriorityCount++;
    }

    public void messageProcessed() {
        totalProcessed++;
    }

    public void printReport(int remainingQueue) {

        System.out.println("\n========================================");
        System.out.println("      IECN CONTROL CENTER REPORT");
        System.out.println("========================================");

        System.out.println("Total Messages Generated : " + totalGenerated);
        System.out.println("Total Messages Processed : " + totalProcessed);

        System.out.println();

        System.out.println("HIGH Priority Messages   : " + highPriorityCount);
        System.out.println("MEDIUM Priority Messages : " + mediumPriorityCount);
        System.out.println("LOW Priority Messages    : " + lowPriorityCount);

        System.out.println();

        System.out.println("Remaining Queue Size     : " + remainingQueue);

        System.out.println("========================================");
    }

}