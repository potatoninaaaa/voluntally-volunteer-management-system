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

            try {
                LogManager logs = new LogManager(
                        serverView,
                        "jdbc:mysql://localhost:3306/voluntally",
                        "root", ""
                );
                new ServerController(serverModel, serverView, logs);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }
}