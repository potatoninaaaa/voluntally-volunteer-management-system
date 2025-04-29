package volunteer.model;

import connection.MySQLConnection;
import volunteer.interfaces.VolunteerLogin;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VolunteerLoginImpl extends UnicastRemoteObject implements VolunteerLogin {
    public VolunteerLoginImpl() throws RemoteException {}

    public boolean authenticate(String email, String password) throws RemoteException {
        try(Connection connection = MySQLConnection.getConnection()) {
            String query = "SELECT * FROM volunteer WHERE contactInfo = ? AND password = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            statement.setString(2, password);

            ResultSet rs = statement.executeQuery();
            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public boolean updateVolunteerPassword(String email, String newPassword) throws RemoteException {
        try (Connection conn = MySQLConnection.getConnection()) {
            String sql = "UPDATE volunteer SET password = ? WHERE contactInfo = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newPassword);
            stmt.setString(2, email);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    @Override
    public Volunteer getVolunteerByEmail(String email) throws RemoteException {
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
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return volunteer;
    }
}
