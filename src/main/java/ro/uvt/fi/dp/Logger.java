package ro.uvt.fi.dp;
import java.io.FileWriter;
import java.io.IOException;

public class Logger {
    private static Logger instaance;
    private final String nameoffile = "log.txt";

    private Logger() {}

    //sync the code
    public static synchronized Logger getInstance() {
        if (instaance == null) {
            instaance = new Logger();
        }
        return instaance;
    }

    // writing to file
    public void log(String message) {
        try (FileWriter writer = new FileWriter(nameoffile, true)) {
            writer.write(" now logged: " + message + "\n");
        } catch (IOException e) {
            System.err.println("Loggind did not work: " + e.getMessage());
        }
    }
}
