package admin.interfaces;

import admin.model.Coordinators;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Admin extends Remote {
    boolean createCategory(String categoryName, String description) throws RemoteException;
    List<Coordinators> getCoordinators() throws RemoteException;
}
