package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface VolunteerLogin extends Remote {
    boolean authenticate(String email, String password) throws RemoteException;
}
