package admin.interfaces;

import admin.model.Category;
import admin.model.CompletionReport;
import admin.model.Coordinators;
import admin.model.Service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Admin extends Remote {
    boolean createCategory(String categoryName, String description) throws RemoteException;
    List<Coordinators> getCoordinators() throws RemoteException;
    boolean addCoordinator(String name, String email, String password) throws RemoteException;
    List<Service> getServicesByCoordinator(int coordinatorId) throws RemoteException;
    List<Category> getCategories() throws RemoteException;
    List<Service> getServicesByCategory(int categoryID) throws RemoteException;
    List<CompletionReport> getCompletionReports() throws RemoteException;
}
