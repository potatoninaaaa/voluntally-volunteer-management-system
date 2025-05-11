package connection;

import admin.interfaces.Admin;
import admin.interfaces.AdminLogin;
import admin.interfaces.ServiceRemote;
import coordinator.interfaces.Coordinator;
import coordinator.interfaces.CoordinatorLogin;
import volunteer.interfaces.VolunteerLogin;
import volunteer.interfaces.Volunteers;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientModel {
    private VolunteerLogin volunteerLogin;
    private Volunteers volunteers;
    private AdminLogin adminLogin;
    private Admin admin;
    private CoordinatorLogin  coordinatorLogin;
    private Coordinator coordinator;

    private ServiceRemote service;

    public boolean connectToServer(String ip) {
        try{
            // Update database connection with new IP
            MySQLConnection.setServerIP(ip);
            
            Registry registry = LocateRegistry.getRegistry(ip, 1099);
            volunteerLogin = (VolunteerLogin) registry.lookup("volunteerLogin");
            volunteers = (Volunteers) registry.lookup("volunteers");
            adminLogin = (AdminLogin) registry.lookup("adminLogin");
            admin = (Admin) registry.lookup("admin");
            coordinatorLogin = (CoordinatorLogin) registry.lookup("coordinatorLogin");
            coordinator = (Coordinator) registry.lookup("coordinator");
            service = (ServiceRemote) registry.lookup("service");
            System.out.println("Server successfully connected to " + ip);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public VolunteerLogin getLoginStub() {
        return volunteerLogin;
    }
    public Volunteers getVolunteersStub() {
        return volunteers;
    }
    public AdminLogin getAdminLogin() {return adminLogin;}
    public Admin getAdminStub() {return admin;}
    public CoordinatorLogin getCoordinatorLogin() {return coordinatorLogin;}
    public Coordinator getCoordinator() {
        return coordinator;
    }

    public ServiceRemote getServiceStub(){return  service; }
}