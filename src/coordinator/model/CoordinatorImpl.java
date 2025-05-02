package coordinator.model;

import connection.MySQLConnection;
import coordinator.interfaces.Coordinator;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CoordinatorImpl extends UnicastRemoteObject implements Coordinator {
    public CoordinatorImpl() throws RemoteException {
    }

    Connection connection = MySQLConnection.getConnection();

    @Override
    public List<ServiceModel> getCoordinatorServices(String email) throws RemoteException {
        List<ServiceModel> services = new ArrayList<>();
        String query = "SELECT * FROM services WHERE coordEmail = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                services.add(new ServiceModel(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getInt("categoryID"),
                        rs.getInt("coordinatorID"),
                        rs.getString("location"),
                        rs.getString("startDate"),
                        rs.getString("startTime"),
                        rs.getString("endDate"),
                        rs.getString("endTime"),
                        rs.getString("serviceStatus"),
                        getBeneficiaries(rs.getString("serviceID"))));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return services;
    }

    public List<String> getBeneficiaries(String serviceId) {
        List<String> beneficiaries = new ArrayList<>();
        String query = "SELECT beneficiaryName FROM beneficiary WHERE serviceID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, serviceId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                beneficiaries.add(rs.getString("beneficiaryName"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return beneficiaries;
    }


    //to be implemented
    //    // Save Completion Report
//    public static boolean saveCompletionReport(String serviceId, String coordinatorId,
//            String feedback, String status) {
//        String query = "INSERT INTO completion_reports (service_id, coordinator_id, feedback, status) VALUES (?, ?, ?, ?)";
//        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
//            stmt.setString(1, serviceId);
//            stmt.setString(2, coordinatorId);
//            stmt.setString(3, feedback);
//            stmt.setString(4, status);
//            return stmt.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Get Volunteers for a Service
//    public static List<Object[]> getServiceVolunteers(String serviceId) {
//        List<Object[]> volunteers = new ArrayList<>();
//        String query = "SELECT v.volunteer_id, v.name, v.email, v.age, v.gender, v.address " +
//                "FROM volunteers v " +
//                "JOIN service_volunteers sv ON v.volunteer_id = sv.volunteer_id " +
//                "WHERE sv.service_id = ?";
//        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
//            stmt.setString(1, serviceId);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                volunteers.add(new Object[] {
//                        rs.getString("volunteer_id"),
//                        rs.getString("name"),
//                        rs.getString("email"),
//                        rs.getInt("age"),
//                        rs.getString("gender"),
//                        rs.getString("address")
//                });
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return volunteers;
//    }
//}

}
