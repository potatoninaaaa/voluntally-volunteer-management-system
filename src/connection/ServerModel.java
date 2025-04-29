package connection;

import admin.interfaces.Admin;
import admin.interfaces.AdminLogin;
import admin.model.AdminImpl;
import admin.model.AdminLoginImpl;
import volunteer.interfaces.VolunteerLogin;
import volunteer.interfaces.Volunteers;
import volunteer.model.VolunteerLoginImpl;
import volunteer.model.VolunteersImpl;

import java.net.InetAddress;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServerModel {
    private static ServerModel instance;
    private Registry registry;
    private String ipAddress;

    public static ServerModel getInstance() {
        if (instance == null) {
            instance = new ServerModel();
        }
        return instance;
    }

    public void startServer() throws RemoteException {
        try {
            ipAddress = InetAddress.getLocalHost().getHostAddress();
            System.setProperty("java.rmi.server.hostname", ipAddress);

            Volunteers volunteerStub = new VolunteersImpl();
            VolunteerLogin loginStub = new VolunteerLoginImpl();
            AdminLogin adminLoginStub = new AdminLoginImpl();
            Admin admin = new AdminImpl();

            registry = LocateRegistry.createRegistry(1099);
            registry.rebind("volunteers", volunteerStub);
            registry.rebind("volunteerLogin", loginStub);
            registry.rebind("adminLogin", adminLoginStub);
            registry.rebind("admin", admin);

            System.out.println("Server successfully connected: " + ipAddress);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RemoteException("Failed to connect to server", e);
        }
    }

    public void stopServer() throws RemoteException {
        if (registry != null) {
            UnicastRemoteObject.unexportObject(registry, true);
            registry = null;
        }
    }

    public String getServerIP() {
        if (ipAddress == null) {
            return "Please Enter the IP address it can't be null";
        } else {
            return ipAddress;
        }
    }
}
