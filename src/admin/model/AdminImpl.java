package admin.model;

import admin.interfaces.Admin;
import connection.MySQLConnection;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminImpl extends UnicastRemoteObject implements Admin {
    public AdminImpl() throws RemoteException{}

    @Override
    public boolean createCategory(String categoryName, String description) throws RemoteException {
        try (Connection connection = MySQLConnection.getConnection()) {
            int newID = 1;
            PreparedStatement getMaxID = connection.prepareStatement("SELECT MAX(categoryID) FROM category");
            ResultSet rs = getMaxID.executeQuery();
            if (rs.next()) {
                newID = rs.getInt(1) + 1;
            }

            PreparedStatement checkCategory = connection.prepareStatement("SELECT COUNT(*) FROM category WHERE categoryName = ?");
            checkCategory.setString(1, categoryName);
            ResultSet checkCategoryName = checkCategory.executeQuery();
            if (checkCategoryName.next() && checkCategoryName.getInt(1) > 0) {
                System.out.println("Category Name already exist.");
                return false;
            }

            PreparedStatement insertCategory = connection.prepareStatement(
                    "INSERT INTO category (categoryID, categoryName, description) VALUES (?, ?, ?)"
            );
            insertCategory.setInt(1, newID);
            insertCategory.setString(2, categoryName);
            insertCategory.setString(3, description);

            int rowsInserted = insertCategory.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException exc) {
            exc.printStackTrace();
            System.out.println("There is a problem in inserting new category. " + exc.getMessage());
            return false;
        }
    }

    @Override
    public List<Coordinators> getCoordinators() throws RemoteException {
        List<Coordinators> listOfCoordinators = new ArrayList<>();
        String query = "SELECT coordinatorID, coordinatorName FROM coordinator";

        try(Connection connection = MySQLConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet rs = preparedStatement.executeQuery()) {

            while(rs.next()) {
                Coordinators coordinators = new Coordinators(
                        rs.getInt("coordinatorID"),
                        rs.getString("coordinatorName"));
                listOfCoordinators.add(coordinators);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("There is a problem in getting coordinators. " + e.getMessage());
        }
        return listOfCoordinators;
    }
}
