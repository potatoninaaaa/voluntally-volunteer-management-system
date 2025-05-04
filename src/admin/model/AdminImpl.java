package admin.model;

import admin.interfaces.Admin;
import connection.LogManager;
import connection.MySQLConnection;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class AdminImpl extends UnicastRemoteObject implements Admin {
    private LogManager logs;

    public AdminImpl(LogManager logs) throws RemoteException {
        super();
        this.logs = logs;
    }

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
                logs.logEvent("Admin","Duplicate Category","Attempt to create duplicate category: " + categoryName);
                return false;
            }

            PreparedStatement insertCategory = connection.prepareStatement(
                    "INSERT INTO category (categoryID, categoryName, description) VALUES (?, ?, ?)"
            );
            insertCategory.setInt(1, newID);
            insertCategory.setString(2, categoryName);
            insertCategory.setString(3, description);

            int rowsInserted = insertCategory.executeUpdate();
            if (rowsInserted > 0) {
                logs.logEvent("Admin","New Category","New category created: " + categoryName);
            }
            return rowsInserted > 0;

        } catch (SQLException exc) {
            exc.printStackTrace();
            logs.logEvent("Admin","SQL Error Category","SQL error while creating category: " + exc.getMessage());
            return false;
        }
    }

    @Override
    public boolean addCoordinator(String name, String email, String password) throws RemoteException {
        try (Connection conn = MySQLConnection.getConnection()) {
            String query = "INSERT INTO coordinator (coordinatorName, coordEmail, coordPassword) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, password);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                logs.logEvent("Admin","New Coordinator Added","New coordinator added: " + name + " (" + email + ")");
            }
            return rowsAffected > 0;
        } catch (SQLException e) {
            logs.logEvent("Admin","SQL Error Adding Coordinator","SQL error while adding coordinator: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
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
                        rs.getString("serviceStatus")
                ));
            }
            logs.logEvent("Admin","Successfully Fetched Services By Coordinator","Fetched services for coordinator ID: " + coordinatorId);
        } catch (SQLException e) {
            logs.logEvent("Admin","SQL Error Fetching By Coordinator","SQL error fetching services by coordinator: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return services;
    }

    @Override
    public List<Coordinators> getCoordinators() throws RemoteException {
        List<Coordinators> listOfCoordinators = new ArrayList<>();
        String query = "SELECT coordinatorID, coordinatorName FROM coordinator";

        try (Connection connection = MySQLConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                Coordinators coordinators = new Coordinators(
                        rs.getInt("coordinatorID"),
                        rs.getString("coordinatorName"));
                listOfCoordinators.add(coordinators);
            }
            logs.logEvent("Admin","Successful Retrieval Coordinator List","Retrieved list of coordinators.");
        } catch (SQLException e) {
            logs.logEvent("Admin","Failed Retrieval Coordinator List","SQL error fetching coordinators: " + e.getMessage());
            e.printStackTrace();
        }
        return listOfCoordinators;
    }

    @Override
    public List<Service> getAllServices() throws RemoteException {
        List<Service> services = new ArrayList<>();
        String query = "SELECT s.*, c.categoryName FROM services s " +
                "JOIN category c ON s.categoryID = c.categoryID";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Service service = new Service(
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
                        rs.getString("serviceStatus")
                );
                services.add(service);
            }
            logs.logEvent("Admin", "Fetch Services", "Fetched all services");
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error", "Failed fetching services: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return services;
    }

    @Override
    public List<String> getAllCategories() throws RemoteException {
        List<String> categories = new ArrayList<>();
        String query = "SELECT categoryName FROM category ORDER BY categoryName";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categories.add(rs.getString("categoryName"));
            }
            logs.logEvent("Admin", "Fetch Categories", "Fetched all categories");
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error", "Failed fetching categories: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return categories;
    }

    @Override
    public boolean createService(String name, String category, String location,
                                 Date startDate, Date endDate) throws RemoteException {
        String insertQuery = "INSERT INTO services (serviceName, categoryID, location, " +
                "startDate, endDate, serviceStatus) " +
                "VALUES (?, (SELECT categoryID FROM category WHERE categoryName = ?), ?, ?, ?, 'Pending')";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(insertQuery)) {

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setString(3, location);
            ps.setDate(4, new java.sql.Date(startDate.getTime()));
            ps.setDate(5, new java.sql.Date(endDate.getTime()));

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                logs.logEvent("Admin", "Create Service",
                        "Created service: " + name + " in category " + category);
                return true;
            }
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error",
                    "Failed creating service: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return false;
    }
}