package coordinator.model;

import connection.MySQLConnection;
import coordinator.interfaces.Coordinator;
import volunteer.model.Volunteer;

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
        String query = "SELECT s.*, cat.categoryName FROM services s " +
                "JOIN coordinator c ON s.coordinatorID = c.coordinatorID " +
                "JOIN category cat ON s.categoryID = cat.categoryID " +
                "WHERE c.coordEmail = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                services.add(new ServiceModel(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getString("categoryName"),
                        rs.getInt("coordinatorID"),
                        rs.getString("location"),
                        rs.getString("startDate"),
                        rs.getString("startTime"),
                        rs.getString("endDate"),
                        rs.getString("endTime"),
                        rs.getString("serviceStatus"),
                        getBeneficiaries(rs.getInt("serviceID"))));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return services;
    }


    public List<String> getBeneficiaries(int serviceId) {
        List<String> beneficiaries = new ArrayList<>();
        String query = "SELECT beneficiaryName FROM beneficiary WHERE serviceID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, serviceId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                beneficiaries.add(rs.getString("beneficiaryName"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return beneficiaries;
    }

    @Override
    public List<Volunteer> getVolunteersByCoordEmail(String coordEmail) throws RemoteException {
        List<Volunteer> volunteerList = new ArrayList<>();
        String query = "SELECT V.volunteerID, V.volunteerName, V.contactInfo, V.age, V.gender, V.address " +
                "FROM VOLUNTEER V " +
                "JOIN VOLASSIGNMENT VA ON V.volunteerID = VA.volunteerID " +
                "JOIN SERVICES S ON VA.serviceID = S.serviceID " +
                "JOIN COORDINATOR C ON S.coordinatorID = C.coordinatorID " +
                "WHERE C.coordEmail = ? " +
                "ORDER BY V.volunteerID";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, coordEmail);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Volunteer v = new Volunteer(
                        rs.getInt("volunteerID"),
                        rs.getString("volunteerName"),
                        rs.getString("contactInfo"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        null
                );
                volunteerList.add(v);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return volunteerList;
    }

    @Override
    public boolean submitCompletionReport(CompletionReport report) throws RemoteException {
        PreparedStatement insertStmt = null;
        PreparedStatement updateStmt = null;
        ResultSet rs = null;

        try {
            // Generate a new reportID
            String maxIDQuery = "SELECT MAX(reportID) FROM COMPLREP";
            rs = connection.createStatement().executeQuery(maxIDQuery);
            int newReportID = 1;
            if (rs.next()) {
                newReportID = rs.getInt(1) + 1;
            }

            // Insert the new completion report
            String insertSQL = "INSERT INTO COMPLREP (reportID, serviceID, coordinatorID, serviceStatus, endDate, endTime, feedback) VALUES (?, ?, ?, ?, ?, ?, ?)";
            insertStmt = connection.prepareStatement(insertSQL);
            insertStmt.setInt(1, newReportID);
            insertStmt.setInt(2, report.getServiceID());
            insertStmt.setInt(3, report.getCoordinatorID());
            insertStmt.setString(4, report.getServiceStatus());
            insertStmt.setString(5, report.getEndDate()); // Assuming format "yyyy-MM-dd"
            insertStmt.setString(6, report.getEndTime()); // Assuming format "HH:mm:ss"
            insertStmt.setString(7, report.getFeedback());

            int insertResult = insertStmt.executeUpdate();

            // Update the SERVICES table with status, end date, and end time
            String updateSQL = "UPDATE SERVICES SET serviceStatus = ?, endDate = ?, endTime = ? WHERE serviceID = ?";
            updateStmt = connection.prepareStatement(updateSQL);
            updateStmt.setString(1, report.getServiceStatus());
            updateStmt.setString(2, report.getEndDate());
            updateStmt.setString(3, report.getEndTime());
            updateStmt.setInt(4, report.getServiceID());

            int updateResult = updateStmt.executeUpdate();

            return insertResult > 0 && updateResult > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (rs != null) rs.close();
                if (insertStmt != null) insertStmt.close();
                if (updateStmt != null) updateStmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public List<CompletionReport> getReportsByCoordinator(int coordinatorID) {
        List<CompletionReport> reports = new ArrayList<>();
        String sql = """
                    SELECT 
                        c.reportID, 
                        c.serviceID, 
                        s.serviceName, 
                        c.coordinatorID, 
                        c.serviceStatus, 
                        s.location, 
                        c.endDate, 
                        c.endTime, 
                        c.feedback
                    FROM COMPLREP c
                    JOIN SERVICES s ON c.serviceID = s.serviceID
                    WHERE c.coordinatorID = ?
                """;

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, coordinatorID);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CompletionReport report = new CompletionReport();
                report.setReportID(rs.getInt("reportID"));
                report.setServiceID(rs.getInt("serviceID"));
                report.setServiceName(rs.getString("serviceName"));
                report.setCoordinatorID(rs.getInt("coordinatorID"));
                report.setServiceStatus(rs.getString("serviceStatus"));
                report.setLocation(rs.getString("location"));
                report.setEndDate(rs.getString("endDate"));
                report.setEndTime(rs.getString("endTime"));
                report.setFeedback(rs.getString("feedback"));

                reports.add(report);
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Replace with logging in production
        }

        return reports;
    }

    @Override
    public int getCoordinatorIDByEmail(String coordEmail) throws RemoteException {
        int coordID = -1;
        String sql = "SELECT coordinatorID FROM COORDINATOR WHERE coordEmail = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, coordEmail);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                coordID = rs.getInt("coordinatorID");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return coordID;
    }
}


