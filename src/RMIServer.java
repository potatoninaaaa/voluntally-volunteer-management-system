import adminDraftNotFinal.Admin;
import adminDraftNotFinal.AdminImpl;
import interfaces.Login;
import interfaces.Volunteers;
import model.LoginModel;
import model.VolunteersImpl;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class RMIServer {
    public static void main(String[] args) {
        try {
//            String localIp = InetAddress.getLocalHost().getHostAddress();
//            System.out.println("This server is running on IP: " + localIp);
//
//            String dbHost = "localhost";

            Volunteers stub = new VolunteersImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("voluntally", stub);

            Admin adminStub = new AdminImpl();
            registry.rebind("adminService", adminStub);

            Login loginStub = new LoginModel();
            registry.rebind("Login", loginStub);
            System.out.println("sumakses");
        } catch (RemoteException e) {
            System.out.println("ayaw sumakses:<<");
            e.printStackTrace();
        }
    }
}
