package admin.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import admin.model.Service;
import java.util.List;

public interface AdminLogin extends Remote {
    List<Service> getServicesByCoordinator(int coordinatorId) throws RemoteException;
    boolean login(String email, String password) throws RemoteException;

    boolean logout(String email) throws RemoteException;
}