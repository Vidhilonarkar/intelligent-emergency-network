package exporter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import main.Message;

public class JsonExporter {

    public static void exportMessages(List<Message> messages) {

        JsonArray array = new JsonArray();

        for (Message message : messages) {

            JsonObject obj = new JsonObject();

            obj.addProperty("messageId", message.getMessageId());
            obj.addProperty("sender", message.getSender().toString());
            obj.addProperty("receiver", message.getReceiver().toString());
            obj.addProperty("messageContent", message.getMessageContent());
            obj.addProperty("priority", message.getPriority().toString());

            // Convert LocalDateTime to String
            obj.addProperty("timestamp", message.getTimestamp().toString());

            array.add(obj);
        }

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        try (FileWriter writer = new FileWriter("src/main/resources/static/data/messages.json")) {

            gson.toJson(array, writer);

            System.out.println("✅ messages.json exported successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}