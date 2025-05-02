package coordinator.interfaces;

import coordinator.model.Coordinators;
import coordinator.model.ServiceModel;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Coordinator extends Remote {
    List<ServiceModel> getCoordinatorServices(String email) throws RemoteException;
    List<String> getBeneficiaries(String serviceId) throws RemoteException;
}
