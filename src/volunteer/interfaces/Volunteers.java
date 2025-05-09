package volunteer.interfaces;

import volunteer.model.Beneficiary;
import volunteer.model.ServiceCardData;
import volunteer.model.Services;
import volunteer.model.Volunteer;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Volunteers extends Remote {
    //pang test lang heheh to be remove pag ok na
    public List<String> getAllVolunteers() throws RemoteException; //pang test lang i2 wag pansinin

    //service nav bar
    public boolean registerVolunteer(String name, String contactInfo, int age, String gender, String address, String password) throws RemoteException;
    public List<Services> getAllServices() throws RemoteException;
    public List<Beneficiary> getAllBeneficiaries(int serviceID) throws RemoteException;
    public boolean volunteerToService(int serviceId, int volunteerID) throws RemoteException;
    public int countVolunteersForService(int serviceID) throws RemoteException;
    String getVolunteerAssignmentStatus(int volunteerID, int serviceID) throws RemoteException;

    //manage nav bar
    Volunteer getVolunteerByID(int volunteerID) throws RemoteException;
    boolean updateVolunteer(Volunteer volunteer) throws RemoteException;
    boolean canDeleteVolunteer(int volunteerID) throws RemoteException;
    boolean deleteVolunteer(int volunteerID) throws RemoteException;
    List<ServiceCardData> getVolunteeredServicesByEmail(String email) throws RemoteException;
}
