package admin.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Admin extends Remote {
    boolean createCategory(String categoryName, String description) throws RemoteException;
}
