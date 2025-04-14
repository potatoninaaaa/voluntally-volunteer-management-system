package interfaces;

import model.Beneficiary;
import model.Services;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Volunteers extends Remote {
    public List<String> getAllVolunteers() throws RemoteException; //pang test lang i2 wag pansinin
    public boolean registerVolunteer(String name, String contactInfo, int age, String gender, String address, String password) throws RemoteException;
    public List<Services> getAllServices() throws RemoteException;
    public List<Beneficiary> getAllBeneficiaries(int serviceID) throws RemoteException;
}
