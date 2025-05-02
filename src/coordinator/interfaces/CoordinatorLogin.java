package coordinator.interfaces;

import coordinator.model.Coordinators;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CoordinatorLogin extends Remote {
    boolean authenticate(String coordEmail, String password) throws RemoteException;
    public Coordinators getCoordinatorByEmail(String coordEmail) throws RemoteException;

//    void login();
//
//    void logout();
}