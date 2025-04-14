import controller.ClientController;
import model.ClientModel;
import view.ClientView;
import javax.swing.SwingUtilities;

public class VolunTallyClient {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClientModel clientModel = new ClientModel();
            ClientView clientView = new ClientView();
            new ClientController(clientModel, clientView);
        });
    }
}
