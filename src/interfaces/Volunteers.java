package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Volunteers extends Remote {
    public List<String> getAllVolunteers() throws RemoteException; //pang test lang i2 wag pansinin
    public boolean registerVolunteer(String name, String contactInfo, int age, String gender, String address, String password) throws RemoteException;
}
