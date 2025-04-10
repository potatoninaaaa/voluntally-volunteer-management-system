package model;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import adminDraftNotFinal.MySQLConnection;
import interfaces.Login;

public class LoginModel extends UnicastRemoteObject implements Login {
    public LoginModel() throws RemoteException {}

    public boolean authenticate(String volunteerID, String password) throws RemoteException {
        try(Connection connection = MySQLConnection.getConnection()) {
            String query = "SELECT * FROM volunteer WHERE volunteerID = ? AND password = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, volunteerID);
            statement.setString(2, password);

            ResultSet rs = statement.executeQuery();
            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }

    }
}
