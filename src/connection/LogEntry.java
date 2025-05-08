package connection;

public class LogEntry {
    public String timestamp;
    public String actor;
    public String action;
    public String details;

    public LogEntry(String timestamp, String actor, String action, String details) {
        this.timestamp = timestamp;
        this.actor = actor;
        this.action = action;
        this.details = details;
    }
}
