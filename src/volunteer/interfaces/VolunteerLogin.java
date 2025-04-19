package volunteer.interfaces;

import volunteer.model.Volunteer;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface VolunteerLogin extends Remote {
    boolean authenticate(String email, String password) throws RemoteException;
    Volunteer getVolunteerByEmail(String email) throws RemoteException;
}
