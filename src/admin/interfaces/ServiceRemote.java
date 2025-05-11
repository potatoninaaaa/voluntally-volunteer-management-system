package admin.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;
import admin.model.Service;
import admin.model.Volunteers;

public interface ServiceRemote extends Remote {
    // read
    List<Service>     getAllServices()                 throws RemoteException, SQLException;
    Service           getServiceById(int serviceId)   throws RemoteException, SQLException;
    int               getVolunteerCount(int serviceId)   throws RemoteException, SQLException;
    String            getServiceDuration(int serviceId)  throws RemoteException, SQLException;
    List<String>      getBeneficiaries(int serviceId)    throws RemoteException, SQLException;
    List<Volunteers>  fetchVolunteersByService(int serviceId)
            throws RemoteException, SQLException;

    // create
    int createService(String name,
                      int categoryID,
                      int coordinatorID,
                      String location,
                      String startDate, // "YYYY-MM-DD"
                      String startTime, // "HH:mm:ss"
                      String endDate,   // "YYYY-MM-DD"
                      String endTime,   // "HH:mm:ss"
                      String status)
            throws RemoteException, SQLException;

    // update
    void updateService(int serviceId,
                       String name,
                       int categoryID,
                       int coordinatorID,
                       String location,
                       String startDate,
                       String startTime,
                       String endDate,
                       String endTime,
                       String status)
            throws RemoteException, SQLException;
    void replaceBeneficiaries(int serviceId, List<String> beneficiaries)
            throws RemoteException, SQLException;

    // delete
    boolean deleteServiceById(int serviceId) throws RemoteException, SQLException;

    // utility
    List<String> getAllBeneficiaryNames() throws RemoteException, SQLException;
}