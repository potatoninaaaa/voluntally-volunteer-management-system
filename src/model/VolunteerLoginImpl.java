package model;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import adminDraftNotFinal.MySQLConnection;
import interfaces.VolunteerLogin;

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
}
