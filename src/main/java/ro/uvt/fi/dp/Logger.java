package ro.uvt.fi.dp;
import java.io.FileWriter;
import java.io.IOException;

public class Logger {
    // Private static instance of the logger
    private static Logger instance;
    private final String filename = "log.txt";

    // Private constructor to prevent external instantiation
    private Logger() {
        // Initialization code, if any
    }

    // Static method to provide access to the instance
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }

        return instance;
    }

    // Logging method
    public void log(String message) {
        try {
            FileWriter writeour = new FileWriter(filename, true);
            writeour.write("Log: " + message + "\n");
            writeour.close();
        }
        catch (IOException e) {
            System.out.println("whoops error lol.");
            e.printStackTrace();
        }
    }
}
