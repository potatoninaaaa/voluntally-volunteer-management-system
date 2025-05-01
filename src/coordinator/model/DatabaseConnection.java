package coordinator.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/voluntally";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL JDBC Driver not found.", e);
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Coordinator Authentication
    public static boolean authenticateCoordinator(String coordinatorId, String password) {
        String query = "SELECT * FROM coordinator WHERE coordinatorName = ? AND coordPassword = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
            stmt.setString(1, coordinatorId);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get Services for Coordinator
    public static List<ServiceModel> getCoordinatorServices(String coordinatorId) {
        List<ServiceModel> services = new ArrayList<>();
        String query = "SELECT * FROM services WHERE coordinator_id = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
            stmt.setString(1, coordinatorId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                services.add(new ServiceModel(
                        rs.getString("service_id"),
                        rs.getString("service_name"),
                        rs.getString("category"),
                        rs.getString("location"),
                        rs.getString("start_date"),
                        rs.getString("start_time"),
                        rs.getString("end_date"),
                        rs.getString("end_time"),
                        rs.getString("status"),
                        getBeneficiaries(rs.getString("service_id"))));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return services;
    }

    // Get Beneficiaries for a Service
    private static List<String> getBeneficiaries(String serviceId) {
        List<String> beneficiaries = new ArrayList<>();
        String query = "SELECT beneficiary_name FROM beneficiaries WHERE service_id = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
            stmt.setString(1, serviceId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                beneficiaries.add(rs.getString("beneficiary_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return beneficiaries;
    }

    // Save Completion Report
    public static boolean saveCompletionReport(String serviceId, String coordinatorId,
            String feedback, String status) {
        String query = "INSERT INTO completion_reports (service_id, coordinator_id, feedback, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
            stmt.setString(1, serviceId);
            stmt.setString(2, coordinatorId);
            stmt.setString(3, feedback);
            stmt.setString(4, status);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get Volunteers for a Service
    public static List<Object[]> getServiceVolunteers(String serviceId) {
        List<Object[]> volunteers = new ArrayList<>();
        String query = "SELECT v.volunteer_id, v.name, v.email, v.age, v.gender, v.address " +
                "FROM volunteers v " +
                "JOIN service_volunteers sv ON v.volunteer_id = sv.volunteer_id " +
                "WHERE sv.service_id = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
            stmt.setString(1, serviceId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                volunteers.add(new Object[] {
                        rs.getString("volunteer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return volunteers;
    }
}