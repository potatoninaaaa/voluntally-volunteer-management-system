package adminDraftNotFinal;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminImpl extends UnicastRemoteObject implements Admin {
    public AdminImpl() throws RemoteException{}

    public List<Service> getAllServices() throws RemoteException {
        List<Service> services = new ArrayList<>();
        String query = "SELECT serviceID, serviceName, categoryID, coordinatorID, location, startDate, startTime, endDate, endTime, serviceStatus";

        try(Connection connection = MySQLConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                Service service = new Service();
                service.setServiceID(resultSet.getInt("serviceID"));
                service.setServiceName(resultSet.getString("serviceName"));
                service.setCategoryID(resultSet.getInt("categoryID"));
                service.setCoordinatorID(resultSet.getInt("coordinatorID"));
                service.setLocation(resultSet.getString("location"));
                service.setStartDate(resultSet.getDate("startDate"));
                service.setStartTime(resultSet.getString("startTime"));
                service.setEndDate(resultSet.getDate("endDate"));
                service.setEndTime(resultSet.getString("endTime"));
                service.setServiceStatus(resultSet.getString("serviceStatus"));

                // Adding the adminDraftNotFinal.Service object to the list
                services.add(service);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return services;
    }

    @Override
    public boolean createService(Service service) throws RemoteException {
        // Insert the new service into the database
        String insertQuery = "INSERT INTO services (serviceName, categoryID, coordinatorID, location, startDate, startTime, endDate, endTime, serviceStatus) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = MySQLConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(insertQuery)) {

            statement.setString(1, service.getServiceName());
            statement.setInt(2, service.getCategoryID());
            statement.setInt(3, service.getCoordinatorID());
            statement.setString(4, service.getLocation());
            statement.setDate(5, new java.sql.Date(service.getStartDate().getTime()));
            statement.setString(6, service.getStartTime());
            statement.setDate(7, new java.sql.Date(service.getEndDate().getTime()));
            statement.setString(8, service.getEndTime());
            statement.setString(9, service.getServiceStatus());

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("adminDraftNotFinal.Service created: " + service.getServiceName());
                return true;
            } else {
                System.out.println("Failed to create service.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

//    @Override
//    public boolean editService(adminDraftNotFinal.Service service) throws RemoteException {
//        return false;
//    }
//
//    @Override
//    public boolen deleteService(int serviceId) throws RemoteException {
//        return null;
//    }
//
//    @Override
//    public List<adminDraftNotFinal.Service> viewAllServices() throws RemoteException {
//        return List.of();
//    }
//
//    @Override
//    public List<Coordinator> viewAllCoordinators() throws RemoteException {
//        return List.of();
//    }
//
//    @Override
//    public boolean createCategory(Category category) throws RemoteException {
//        return false;
//    }
//
//    @Override
//    public List<Category> viewAllCategoies() throws RemoteException {
//        return List.of();
//    }
}
