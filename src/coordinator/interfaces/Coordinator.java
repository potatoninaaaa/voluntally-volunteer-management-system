package coordinator.interfaces;

import coordinator.model.CompletionReport;
import coordinator.model.Coordinators;
import coordinator.model.ServiceModel;
import volunteer.model.Volunteer;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Coordinator extends Remote {
    List<ServiceModel> getCoordinatorServices(String email) throws RemoteException;

    List<String> getBeneficiaries(int serviceId) throws RemoteException;

    List<Volunteer> getVolunteersByCoordEmail(String coordEmail) throws RemoteException;

    boolean submitCompletionReport(CompletionReport report) throws RemoteException;

    List<CompletionReport> getReportsByCoordinator(int coordinatorID) throws RemoteException;
    int getCoordinatorIDByEmail(String coordEmail) throws RemoteException;
    boolean doesCompletionReportExist(int serviceID) throws RemoteException;
}
