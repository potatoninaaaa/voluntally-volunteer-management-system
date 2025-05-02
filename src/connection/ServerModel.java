package connection;

// Admin
import admin.interfaces.Admin;
import admin.interfaces.AdminLogin;
import admin.model.AdminImpl;
import admin.model.AdminLoginImpl;

// Coordinators

// Volunteers
import admin.model.Coordinators;
import coordinator.interfaces.Coordinator;
import coordinator.interfaces.CoordinatorLogin;
import coordinator.model.CoordinatorImpl;
import coordinator.model.CoordinatorLoginImpl;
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
    private LogManager logs;  // store reference

    public static ServerModel getInstance() {
        if (instance == null) {
            instance = new ServerModel();
        }
        return instance;
    }

    public void startServer(LogManager logs) throws RemoteException {
        this.logs = logs; // keep it for future use if needed

        try {
            ipAddress = InetAddress.getLocalHost().getHostAddress();
            System.setProperty("java.rmi.server.hostname", ipAddress);

            // Create service stubs with logging
            Volunteers volunteerStub = new VolunteersImpl(logs);
            VolunteerLogin loginStub = new VolunteerLoginImpl(logs);
            AdminLogin adminLoginStub = new AdminLoginImpl(logs);
            Admin adminStub = new AdminImpl(logs);
            Coordinator coordStub = new CoordinatorImpl();
            CoordinatorLogin coordLoginStub = new CoordinatorLoginImpl(logs);
            // ?? PAAYOS PLS HAHA pati naming conventions ng coordinator files gfjamkgf

            // Start RMI registry on port 1099
            registry = LocateRegistry.createRegistry(1099);
            registry.rebind("volunteers", volunteerStub);
            registry.rebind("volunteerLogin", loginStub);
            registry.rebind("adminLogin", adminLoginStub);
            registry.rebind("admin", adminStub);
            registry.rebind("coordinator", coordStub);
            registry.rebind("coordinatorLogin", coordLoginStub);

            // Log server start
            logs.logEvent("Server", "RMI Bound", "IP = " + ipAddress);
        } catch (Exception e) {
            logs.logEvent("Server", "RMI Bound Error", e.getMessage());
            e.printStackTrace();
            throw new RemoteException("Failed to start server", e);
        }
    }

    public void stopServer() throws RemoteException {
        if (registry != null) {
            UnicastRemoteObject.unexportObject(registry, true);
            registry = null;
        }
    }

    public String getServerIP() {
        return (ipAddress == null) ? "Not started" : ipAddress;
    }
}