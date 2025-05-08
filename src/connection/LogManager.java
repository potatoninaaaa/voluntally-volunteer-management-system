package connection;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.rmi.RemoteException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class LogManager {
    private final LogView view;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final String logFilePath = "src/logs.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    public LogManager(LogView view) {
        this.view = view;
    }

    public void logEvent(String actor, String action, String details) {
        String time = LocalDateTime.now().format(fmt);
        String line = String.format("[%s] %s: %s - %s", time, actor, action, details);

        try {
            view.appendLog(line);
        } catch (RemoteException ex) {
            ex.printStackTrace();
        }

        LogEntry entry = new LogEntry(time, actor, action, details);
        appendLogToFile(entry);
    }

    private void appendLogToFile(LogEntry entry) {
        List<LogEntry> logs = new ArrayList<>();

        try {
            Path path = Paths.get(logFilePath);
            if (Files.exists(path)) {
                String content = Files.readString(path);
                if (!content.isBlank()) {
                    logs = gson.fromJson(content, new TypeToken<List<LogEntry>>() {}.getType());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        logs.add(entry);

        try (FileWriter writer = new FileWriter(logFilePath)) {
            gson.toJson(logs, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}