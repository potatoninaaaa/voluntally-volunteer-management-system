package controller;

import model.ClientModel;
import model.RoleSelectionModel;
import view.ClientView;

import javax.swing.*;

public class ClientController {
    private ClientModel clientModel;
    private ClientView clientView;

    public ClientController(ClientModel clientModel, ClientView clientView) {
        this.clientModel = clientModel;
        this.clientView = clientView;

        clientView.connectBtn.addActionListener(e -> connectToServer());
        clientView.setVisible(true);
    }

    private void connectToServer() {
        String ip = clientView.ipField.getText().trim();

        if (ip.isEmpty()) {
            clientView.updateStatus("Please enter a valid IP.");
            return;
        }

        clientView.updateStatus("Connecting...");

        new Thread(() -> {
            boolean success = clientModel.connectToServer(ip);

            if (success) {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    clientView.updateStatus("Connected!");
                    clientView.setVisible(false);

                    //new LoginController(clientModel, ip);
                    new RoleSelectionController(clientModel, ip);
                });
            } else {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    clientView.updateStatus("Connection failed.");
                    JOptionPane.showMessageDialog(
                            clientView,
                            "Failed to connect to the server at " + ip + ".\nPlease check the IP address and try again.",
                            "Connection Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                });
            }
        }).start();
    }
}
