import connection.ClientController;
import connection.ClientModel;
import connection.ClientView;
import javax.swing.SwingUtilities;

//===================================================
//GO HANNAH
//===================================================
public class VolunTallyClient {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClientModel clientModel = new ClientModel();
            ClientView clientView = new ClientView();
            new ClientController(clientModel, clientView);
        });
    }
}