package admin.model;

import admin.interfaces.AdminLogin;
import connection.LogManager;
import connection.MySQLConnection;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class AdminLoginImpl extends UnicastRemoteObject implements AdminLogin {
    private LogManager logs;

    public AdminLoginImpl(LogManager logs) throws RemoteException {
        super();
        this.logs = logs;
    }

    @Override
    public List<Service> getServicesByCoordinator(int coordinatorId) throws RemoteException {
        List<Service> services = new ArrayList<>();
        try (Connection conn = MySQLConnection.getConnection()) {
            String query = "SELECT * FROM services WHERE coordinatorID = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, coordinatorId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                services.add(new Service(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getString("categoryName"),
                        rs.getInt("categoryID"),
                        rs.getInt("coordinatorID"),
                        rs.getString("location"),
                        rs.getDate("startDate"),
                        rs.getTimestamp("startTime"),
                        rs.getDate("endDate"),
                        rs.getTimestamp("endTime"),
                        rs.getString("serviceStatus"),
                        0,
                        null));
            }
        } catch (SQLException e) {
            throw new RemoteException("Database error", e);
        }
        return services;
    }

    @Override
    public boolean login(String email, String password) throws RemoteException {
        try (Connection connection = MySQLConnection.getConnection()) {
            String query = "SELECT * FROM admin WHERE adminEmail = ? AND adminPassword = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                logs.logEvent("Admin", "Admin Login Successful", "Admin login successful: " + email);
                return true;
            } else {
                logs.logEvent("Admin", "Admin Login Failed", "Admin login failed: " + email);
                return false;
            }
        } catch (SQLException e) {
            logs.logEvent("Admin", "Admin Login Failed: SQL Exception",
                    "Admin login error for " + email + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // TO IMPLEMENT LOG OUT IN GUI
    @Override
    public boolean logout(String email) throws RemoteException {
        try {
            logs.logEvent("Admin", "Admin Logged Out", "Admin logout: " + email);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}