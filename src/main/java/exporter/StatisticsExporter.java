package exporter;

import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import monitor.StatisticsManager;

public class StatisticsExporter {

    public static void export(StatisticsManager statistics) {

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        try(FileWriter writer =
        		new FileWriter("src/main/resources/static/data/statistics.json")) {

            gson.toJson(statistics, writer);

            System.out.println("✅ statistics.json exported.");

        } catch(IOException e) {

            e.printStackTrace();

        }

    }

}