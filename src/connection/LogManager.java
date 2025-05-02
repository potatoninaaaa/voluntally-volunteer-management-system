package connection;

import java.rmi.RemoteException;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogManager {
    private final LogView view;
    private final Connection db;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public LogManager(LogView view, String jdbcUrl, String user, String pass) throws SQLException {
        this.view = view;
        this.db = DriverManager.getConnection(jdbcUrl, user, pass);
        ensureTable();
    }

    private void ensureTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS logs (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "timestamp DATETIME, " +
                "actor VARCHAR(50), " +
                "action VARCHAR(100), " +
                "details TEXT)";
        try (Statement st = db.createStatement()) {
            st.execute(sql);
        }
    }

    public void logEvent(String actor, String action, String details) {
        String time = LocalDateTime.now().format(fmt);
        String line = String.format("[%s] %s: %s - %s", time, actor, action, details);
        try {
            view.appendLog(line);
        } catch (RemoteException ex) {
            ex.printStackTrace();
        }
        String insert = "INSERT INTO logs (timestamp, actor, action, details) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = db.prepareStatement(insert)) {
            ps.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            ps.setString(2, actor);
            ps.setString(3, action);
            ps.setString(4, details);
            ps.executeUpdate();
        } catch (SQLException ex) {
            try {
                view.appendLog("[ERROR] Failed to write log to DB: " + ex.getMessage());
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }
}