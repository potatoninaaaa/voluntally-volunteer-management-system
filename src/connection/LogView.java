package connection;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface LogView extends Remote {
    void appendLog(String message) throws RemoteException;
}
