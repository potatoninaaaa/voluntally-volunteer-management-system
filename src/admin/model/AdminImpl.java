package admin.model;

import admin.interfaces.Admin;
import connection.MySQLConnection;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
            System.out.println("There is a problem in inserting new category" + exc.getMessage());
            return false;
        }
    }

    //implementation here....

    //nina part
}
