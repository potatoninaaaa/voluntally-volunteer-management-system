package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Login extends Remote {
    boolean authenticate(String volunteerID, String password) throws RemoteException;
}
