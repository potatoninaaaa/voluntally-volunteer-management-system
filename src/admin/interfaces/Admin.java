package admin.interfaces;

import admin.model.Coordinators;
import admin.model.Service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Admin extends Remote {
    boolean createCategory(String categoryName, String description) throws RemoteException;
    List<Coordinators> getCoordinators() throws RemoteException;
    boolean addCoordinator(String name, String email, String password) throws RemoteException;
    List<Service> getServicesByCoordinator(int coordinatorId) throws RemoteException;
}
