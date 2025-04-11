import controller.ServerController;
import model.ServerModel;
import view.ServerView;
import javax.swing.SwingUtilities;

public class RMIServer {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ServerModel serverModel = new ServerModel();
            ServerView serverView = new ServerView();
            new ServerController(serverModel, serverView);
        });
    }
}
