package admin.interfaces;

import admin.model.*;
import volunteer.model.Volunteer;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Date;

public interface Admin extends Remote {
    boolean createCategory(String categoryName, String description) throws RemoteException;
    List<Coordinators> getCoordinators() throws RemoteException;
    boolean addCoordinator(String name, String email, String password) throws RemoteException;
    List<Service> getServicesByCoordinator(int coordinatorId) throws RemoteException;
    List<String> getAllCategories() throws RemoteException;
    List<Service> getAllServices() throws RemoteException;
    boolean createService(String name, String category, String location, Date startDate, Date endDate) throws RemoteException;
    List<Service> searchServices(String query) throws RemoteException;
    List<Category> getCategories() throws RemoteException;
    List<Service> getServicesByCategory(int categoryID) throws RemoteException;
    List<CompletionReport> getCompletionReports() throws RemoteException;
    List<Volunteers> getAllVolunteers() throws RemoteException;
    boolean createBeneficiary(int serviceId, String name, String type) throws RemoteException;
    Service getServiceById(int serviceId) throws RemoteException;
    List<String> getBeneficiaries(int serviceId) throws RemoteException;
    int getVolunteerCount(int serviceId) throws RemoteException;
    String getServiceDuration(int serviceId) throws RemoteException;
}
