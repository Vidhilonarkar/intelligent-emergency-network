package generator;

import java.time.LocalDateTime;
import java.util.Random;

import main.EmergencyType;
import main.Message;
import main.Priority;

public class MessageGenerator {

    private static final Random random = new Random();
    private static int messageCounter = 1;

    // Ambulance Messages
    private static final String[] AMBULANCE_MESSAGES = {
            "Critical patient needs ICU",
            "Cardiac arrest reported",
            "Patient unconscious",
            "Blood required urgently",
            "Medical emergency at school"
    };

    // Fire Brigade Messages
    private static final String[] FIRE_MESSAGES = {
            "Building on fire",
            "Gas leakage detected",
            "Forest fire spreading",
            "Chemical spill reported",
            "Fire alarm activated"
    };

    // Police Messages
    private static final String[] POLICE_MESSAGES = {
            "Road accident reported",
            "Robbery reported",
            "Traffic congestion",
            "Missing child reported",
            "Public disturbance reported"
    };

    // Hospital Messages
    private static final String[] HOSPITAL_MESSAGES = {
            "ICU bed available",
            "Emergency surgery ready",
            "Blood stock low",
            "Ventilator available",
            "Medical supplies required"
    };

    // Citizen Messages
    private static final String[] CITIZEN_MESSAGES = {
            "Power outage reported",
            "Water pipeline burst",
            "Tree fallen on road",
            "Flood warning issued",
            "Landslide reported"
    };

    public Message generateMessage() {

        EmergencyType sender =
                EmergencyType.values()[random.nextInt(EmergencyType.values().length)];

        EmergencyType receiver = EmergencyType.HOSPITAL;

        Priority priority;

        switch (sender) {

            case AMBULANCE:
            case FIRE_BRIGADE:
                priority = Priority.HIGH;
                break;

            case POLICE:
            case HOSPITAL:
                priority = Priority.MEDIUM;
                break;

            default:
                priority = Priority.LOW;
        }

        String content = getMessage(sender);

        return new Message(
                messageCounter++,
                sender,
                receiver,
                content,
                priority,
                LocalDateTime.now());
    }

    private String getMessage(EmergencyType sender) {

        switch (sender) {

            case AMBULANCE:
                return randomMessage(AMBULANCE_MESSAGES);

            case FIRE_BRIGADE:
                return randomMessage(FIRE_MESSAGES);

            case POLICE:
                return randomMessage(POLICE_MESSAGES);

            case HOSPITAL:
                return randomMessage(HOSPITAL_MESSAGES);

            case CITIZEN:
                return randomMessage(CITIZEN_MESSAGES);

            default:
                return "Unknown Emergency";
        }
    }

    private String randomMessage(String[] messages) {
        return messages[random.nextInt(messages.length)];
    }
}