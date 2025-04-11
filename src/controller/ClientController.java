package controller;

import interfaces.Login;
import model.ClientModel;
import view.ClientView;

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

        if (clientModel.connectToServer(ip)){
            clientView.updateStatus("Connected!");
            clientView.dispose();

            Login loginStub = clientModel.getLoginStub();
            new LoginController(loginStub);
        } else {
            clientView.updateStatus("Connection failed.");
        }
    }
}
