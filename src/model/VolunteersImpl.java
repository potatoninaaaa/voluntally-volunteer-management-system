package model;

import adminDraftNotFinal.MySQLConnection;
import interfaces.Volunteers;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VolunteersImpl extends UnicastRemoteObject implements Volunteers {
//    private final String dbHost;

//    public implementations.model.VolunteersImpl(String dbHost) throws RemoteException{
//        this.dbHost = dbHost;
//    }

    public VolunteersImpl() throws RemoteException{}


    //pang test lang i2 dont mind
    @Override
    public List<String> getAllVolunteers() throws RemoteException {
        List<String> volunteers = new ArrayList<>();
        String query = "SELECT volunteerName FROM volunteer";

        try (Connection connection = MySQLConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            while(resultSet.next()) {
                volunteers.add(resultSet.getString("volunteerName"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RemoteException("There is an error in our DATABASE!!");
        }
        return volunteers;
    }

    @Override
    public boolean registerVolunteer(String name, String contactInfo, int age, String gender, String address, String password) throws RemoteException {
        try (Connection con = MySQLConnection.getConnection()) {
            int newID = 1;
            PreparedStatement getMaxID = con.prepareStatement("SELECT MAX(volunteerID) FROM volunteer");
            ResultSet rs = getMaxID.executeQuery();
            if (rs.next()) {
                newID = rs.getInt(1) + 1;
            }
            PreparedStatement checkName = con.prepareStatement("SELECT COUNT(*) FROM volunteer WHERE volunteerName = ?");
            checkName.setString(1, name);
            ResultSet nameCheckResult = checkName.executeQuery();
            if (nameCheckResult.next() && nameCheckResult.getInt(1) > 0) {
                System.out.println("Name already exists. Registration blocked due to AK constraint.");
                return false;
            }

            PreparedStatement insertVolunteer = con.prepareStatement(
                    "INSERT INTO volunteer (volunteerID, volunteerName, contactInfo, age, gender, address, password) VALUES (?, ?, ?, ?, ?, ?, ?)"
            );
            insertVolunteer.setInt(1, newID);
            insertVolunteer.setString(2, name);
            insertVolunteer.setString(3, contactInfo);
            insertVolunteer.setInt(4, age);
            insertVolunteer.setString(5, gender);
            insertVolunteer.setString(6, address);
            insertVolunteer.setString(7, password);

            int rowsInserted = insertVolunteer.executeUpdate();
            return rowsInserted > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


}
