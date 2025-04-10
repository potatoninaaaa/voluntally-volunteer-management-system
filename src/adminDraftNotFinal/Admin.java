package adminDraftNotFinal;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Admin extends Remote {
    List<Service> getAllServices() throws RemoteException;
    boolean createService(Service service) throws RemoteException;
//    boolean editService(adminDraftNotFinal.Service service) throws RemoteException;
//    boolen deleteService(int serviceId) throws RemoteException;
//    List<adminDraftNotFinal.Service> viewAllServices() throws RemoteException;
//    List<Coordinator> viewAllCoordinators() throws RemoteException;
//    boolean createCategory(Category category) throws RemoteException;
//    List<Category> viewAllCategoies() throws RemoteException;
}
