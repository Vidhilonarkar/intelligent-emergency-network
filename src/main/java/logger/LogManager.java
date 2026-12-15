package logger;
import logger.LogManager;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LogManager 
{

	private static final String FILE_NAME = "logs/iecn.log";

    public static synchronized void log(String message) 
    {

        try 
        {

            File file = new File(FILE_NAME);

            FileWriter writer = new FileWriter(file, true);

            writer.write("[" + LocalDateTime.now() + "] ");
            writer.write(message);
            writer.write(System.lineSeparator());

            writer.close();

        } 
        
        catch (IOException e) 
        
        {
            e.printStackTrace();
        }
    }
}