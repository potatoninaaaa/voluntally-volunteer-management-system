package connection;

import admin.interfaces.AdminLogin;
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

            registry = LocateRegistry.createRegistry(1099);
            registry.rebind("volunteers", volunteerStub);
            registry.rebind("volunteerLogin", loginStub);
            registry.rebind("adminLogin", adminLoginStub);
            System.out.println("sumakses si server: " + ipAddress); //pangtest
        } catch (Exception e) {
            e.printStackTrace();
            throw new RemoteException("Ayaw sumakses ni server. bakit kaya", e);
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
