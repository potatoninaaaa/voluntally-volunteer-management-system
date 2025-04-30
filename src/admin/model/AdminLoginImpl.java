package admin.model;

import admin.interfaces.AdminLogin;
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
    public AdminLoginImpl() throws RemoteException {}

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
                        rs.getInt("categoryID"),
                        rs.getInt("coordinatorID"),
                        rs.getString("location"),
                        rs.getDate("startDate"),
                        rs.getTimestamp("startTime"),
                        rs.getDate("endDate"),
                        rs.getTimestamp("endTime"),
                        rs.getString("serviceStatus")
                ));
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
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}