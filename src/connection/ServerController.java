package connection;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;

public class ServerController {
    private ServerModel serverModel;
    private ServerView serverView;
    private LogManager logs;

    public ServerController(ServerModel serverModel,
                            ServerView serverView,
                            LogManager logs) {
        this.serverModel = serverModel;
        this.serverView  = serverView;
        this.logs        = logs;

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
        logs.logEvent("Server", "UIStarted", "Server control panel is visible");
        startServer();
    }

    private void startServer() {
        try {
            serverModel.startServer(logs);
            String ip = serverModel.getServerIP();

            serverView.setIP(ip);
            serverView.updateStatus("Running");
            serverView.startBtn.setEnabled(false);
            serverView.stopBtn.setEnabled(true);

            // Log the server start
            logs.logEvent("Server", "Started", "IP = " + ip);
        } catch (RemoteException e) {
            serverView.updateStatus("Start Failed.");
            logs.logEvent("Server", "Start Failed", e.getMessage());
            e.printStackTrace();
        }
    }

    public void stopServer() {
        try {
            serverModel.stopServer();
            serverView.updateStatus("Stopped");
            serverView.startBtn.setEnabled(true);
            serverView.stopBtn.setEnabled(false);
            logs.logEvent("Server", "Stopped", "");
        } catch (Exception e) {
            serverView.updateStatus("Stop Failed.");
            logs.logEvent("Server", "Stop Failed", e.getMessage());
            e.printStackTrace();
        }
    }
}
