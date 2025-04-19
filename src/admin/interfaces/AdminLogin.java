package admin.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface AdminLogin extends Remote{
    boolean login(String email, String password) throws RemoteException;
}
