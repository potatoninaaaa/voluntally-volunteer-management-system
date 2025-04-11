package controller;

import model.ServerModel;
import view.ServerView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;

public class ServerController {
    private ServerModel serverModel;
    private ServerView serverView;

    public ServerController(ServerModel serverModel, ServerView serverView) {
        this.serverModel = serverModel;
        this.serverView = serverView;

        serverView.startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startServer();
            }
        });

        serverView.stopBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopServer();
            }
        });
        serverView.setVisible(true);
    }

    private void startServer() {
        try {
            serverModel.startServer();
            serverView.setIP(serverModel.getServerIP());
            serverView.updateStatus("Running");
            serverView.startBtn.setEnabled(false);
            serverView.stopBtn.setEnabled(true);
        } catch (RemoteException e) {
            serverView.updateStatus("Start Failed.");
            e.printStackTrace();
        }
    }

    public void stopServer() {
        try{
            serverModel.stopServer();
            serverView.updateStatus("Stopped.");
            serverView.startBtn.setEnabled(true);
            serverView.stopBtn.setEnabled(false);
        } catch (Exception e) {
            serverView.updateStatus("Stop Failed.");
            e.printStackTrace();
        }
    }
}
