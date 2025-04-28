package admin.model;

import admin.interfaces.AdminLogin;
import connection.MySQLConnection;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminLoginImpl extends UnicastRemoteObject implements AdminLogin {
    public AdminLoginImpl() throws RemoteException{}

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
