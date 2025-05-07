import connection.ServerController;
import connection.ServerModel;
import connection.ServerView;
import connection.LogManager;
import javax.swing.SwingUtilities;
import java.sql.SQLException;

public class VolunTallyServer {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ServerModel serverModel = new ServerModel();
            ServerView serverView = new ServerView();
            LogManager logs = new LogManager(serverView);
            new ServerController(serverModel, serverView, logs);
        });
    }
}