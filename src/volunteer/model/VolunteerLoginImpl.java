package volunteer.model;

import connection.LogManager;
import connection.MySQLConnection;
import volunteer.interfaces.VolunteerLogin;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VolunteerLoginImpl extends UnicastRemoteObject implements VolunteerLogin {
    private final LogManager logs;

    public VolunteerLoginImpl(LogManager logs) throws RemoteException {
        super();
        this.logs = logs;
    }

    @Override
    public boolean authenticate(String email, String password) throws RemoteException {
        logs.logEvent("Connection", "VolunteerLoginAttempt", "email=" + email);
        boolean success = false;
        try (Connection connection = MySQLConnection.getConnection()) {
            String query = "SELECT * FROM volunteer WHERE contactInfo = ? AND password = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            statement.setString(2, password);

            ResultSet rs = statement.executeQuery();
            success = rs.next();
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "LoginError", "email=" + email + "; error=" + e.getMessage());
            e.printStackTrace();
            return false;
        }

        if (success) {
            logs.logEvent("Volunteer", "LoginSuccess", "email=" + email);
        } else {
            logs.logEvent("Volunteer", "LoginFailed", "email=" + email);
        }
        return success;
    }

    @Override
    public boolean updateVolunteerPassword(String email, String newPassword) throws RemoteException {
        boolean updated = false;
        try (Connection conn = MySQLConnection.getConnection()) {
            String sql = "UPDATE volunteer SET password = ? WHERE contactInfo = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newPassword);
            stmt.setString(2, email);
            updated = stmt.executeUpdate() > 0;
            if (updated) {
                logs.logEvent("Volunteer", "PasswordReset", "email=" + email);
            }
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "PasswordResetError", "email=" + email + "; error=" + e.getMessage());
            e.printStackTrace();
        }
        return updated;
    }

    @Override
    public Volunteer getVolunteerByEmail(String email) throws RemoteException {
        logs.logEvent("Volunteer", "FetchVolunteerByEmail", "email=" + email);
        Volunteer volunteer = null;
        try (Connection conn = MySQLConnection.getConnection()) {
            String sql = "SELECT * FROM volunteer WHERE contactInfo = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                volunteer = new Volunteer(
                        rs.getInt("volunteerID"),
                        rs.getString("volunteerName"),
                        rs.getString("contactInfo"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("password")
                );
            }
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "FetchVolunteerError", "email=" + email + "; error=" + e.getMessage());
            e.printStackTrace();
        }
        return volunteer;
    }
}