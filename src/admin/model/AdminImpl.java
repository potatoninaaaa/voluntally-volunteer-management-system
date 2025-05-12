package admin.model;

import admin.interfaces.Admin;
import connection.LogManager;
import connection.MySQLConnection;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class AdminImpl extends UnicastRemoteObject implements Admin {
    private LogManager logs;

    private final ServiceImpl serviceDao = new ServiceImpl();

    public AdminImpl(LogManager logs) throws RemoteException {
        super();
        this.logs = logs;
    }

    @Override
    public boolean createCategory(String categoryName, String description) throws RemoteException {
        try (Connection connection = MySQLConnection.getConnection()) {
            CallableStatement cs = connection.prepareCall("{CALL CreateCategory(?, ?)}");
            cs.setString(1, categoryName);
            cs.setString(2, description);

            cs.execute();

            logs.logEvent("Admin", "New Category", "New Category created: " + categoryName);
            return true;
        } catch (SQLException e){
            if ("45000".equals(e.getSQLState())) {
                logs.logEvent("Admin", "Duplicate Category", "Attempt to create duplicate category: "+ categoryName);
            } else {
                e.printStackTrace();
                logs.logEvent("Admin", "SQL Error Category", "SQL error while creating category: "+ e.getMessage());
            }
            return false;
        }
    }

    @Override
    public boolean addCoordinator(String name, String email, String password) throws RemoteException {
        try (Connection connection = MySQLConnection.getConnection()) {
            String sql = "{CALL CreateCoordinator(?, ?, ?)}";
            CallableStatement statement = connection.prepareCall(sql);
            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, password);

            statement.execute();

            logs.logEvent("Admin", "New Coordinator Added", "New Coordinator added: " + name + " (" + email + ")");
            return true;

        } catch (SQLException exception) {
            String sqlState = exception.getSQLState();
            String errorMessage = exception.getMessage();

            logs.logEvent("Admin", "SQL Error Adding Coordinator", errorMessage);

            if ("45000".equals(sqlState)) {
                throw new RemoteException(errorMessage);
            } else {
                throw new RemoteException("Database error occurred while adding coordinator.", exception);
            }
        }
    }


    @Override
    public List<Service> getServicesByCoordinator(int coordinatorId) throws RemoteException {
        List<Service> services = new ArrayList<>();
        try (Connection conn = MySQLConnection.getConnection()) {
            String query = "SELECT s.*, c.categoryName FROM services s " +
                    "JOIN category c ON s.categoryID = c.categoryID " +
                    "WHERE s.coordinatorID = ?";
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
                        rs.getString("serviceStatus"),
                        0,
                        null));
            }
            logs.logEvent("Admin", "Successfully Fetched Services By Coordinator",
                    "Fetched services for coordinator ID: " + coordinatorId);
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Fetching By Coordinator",
                    "SQL error fetching services by coordinator: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return services;
    }

    @Override
    public List<Coordinators> getCoordinators() throws RemoteException {
        List<Coordinators> listOfCoordinators = new ArrayList<>();
        String query = "SELECT coordinatorID, coordinatorName, coordEmail, coordPassword FROM coordinator";

        try (Connection connection = MySQLConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                Coordinators coordinators = new Coordinators(
                        rs.getInt("coordinatorID"),
                        rs.getString("coordinatorName"),
                        rs.getString("coordEmail"),
                        rs.getString("coordPassword"));
                listOfCoordinators.add(coordinators);
            }
            logs.logEvent("Admin", "Successful Retrieval Coordinator List", "Retrieved list of coordinators.");
        } catch (SQLException e) {
            logs.logEvent("Admin", "Failed Retrieval Coordinator List",
                    "SQL error fetching coordinators: " + e.getMessage());
            e.printStackTrace();
        }
        return listOfCoordinators;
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
            logs.logEvent("Admin", "Fetch Categories", "Retrieved categories");
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error", "Failed fetching categories: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return categories;
    }

    @Override
    public List<Service> getAllServices() throws RemoteException {
        List<Service> services = new ArrayList<>();
        String query = "SELECT s.*, c.categoryName FROM services s " +
                "LEFT JOIN category c ON s.categoryID = c.categoryID";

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
                        rs.getString("serviceStatus"),
                        0,
                        null);
                services.add(service);
            }
            logs.logEvent("Admin", "Fetch Services", "Retrieved all services");
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error", "Failed fetching services: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return services;
    }

    @Override
    public boolean createService(String name, String category, String location,
            Date startDate, Date endDate) throws RemoteException {
        String query = "INSERT INTO services (serviceName, categoryID, location, " +
                "startDate, endDate, serviceStatus) VALUES (?, " +
                "(SELECT categoryID FROM category WHERE categoryName = ?), ?, ?, ?, 'Pending')";

        try (Connection conn = MySQLConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)) {

            // Convert java.util.Date to java.sql.Date
            java.sql.Date sqlStartDate = new java.sql.Date(startDate.getTime());
            java.sql.Date sqlEndDate = new java.sql.Date(endDate.getTime());

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setString(3, location);
            ps.setDate(4, sqlStartDate);
            ps.setDate(5, sqlEndDate);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                logs.logEvent("Service", "Create", "Created service: " + name);
                return true;
            }
        } catch (SQLException e) {
            logs.logEvent("Service", "Create Error", "Failed creating service: " + e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return false;
    }

    @Override
    public List<Service> searchServices(String query) throws RemoteException {
        List<Service> services = new ArrayList<>();
        String searchQuery = "%" + query.toLowerCase() + "%";

        String sql = "SELECT s.*, c.categoryName FROM services s " +
                "LEFT JOIN category c ON s.categoryID = c.categoryID " +
                "WHERE LOWER(s.serviceName) LIKE ? OR " +
                "LOWER(s.location) LIKE ? OR " +
                "LOWER(c.categoryName) LIKE ?";

        try (Connection conn = MySQLConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, searchQuery);
            ps.setString(2, searchQuery);
            ps.setString(3, searchQuery);

            ResultSet rs = ps.executeQuery();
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
                        rs.getString("serviceStatus"),
                        0,
                        null));
            }
        } catch (SQLException e) {
            throw new RemoteException("Database search error", e);
        }
        return services;
    }

    @Override
    public List<Category> getCategories() throws RemoteException {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT categoryID, categoryName, description FROM category";

        try (Connection conn = MySQLConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Category(
                        rs.getInt("categoryID"),
                        rs.getString("categoryName"),
                        rs.getString("description")));
            }
            logs.logEvent("Admin", "Fetched Categories", "Retrieved all categories");
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Fetching Categories", e.getMessage());
            throw new RemoteException("Database error", e);
        }

        return list;
    }

    @Override
    public List<Service> getServicesByCategory(int categoryID) throws RemoteException {
        List<Service> list = new ArrayList<>();
        String sql = "SELECT s.*, c.categoryName FROM services s " +
                "JOIN category c ON s.categoryID = c.categoryID " +
                "WHERE s.categoryID = ?";

        try (Connection conn = MySQLConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, categoryID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Service(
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
                            rs.getString("serviceStatus"),
                            0,
                            null));
                }
            }
            logs.logEvent("Admin", "Fetched Services by Category", "CategoryID=" + categoryID);
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Fetching Services by Category", e.getMessage());
            throw new RemoteException("Database error", e);
        }
        return list;
    }

    @Override
    public List<CompletionReport> getCompletionReports() throws RemoteException {
        List<CompletionReport> list = new ArrayList<>();
        String sql = "SELECT c.reportID, "
                + "       c.serviceID, "
                + "       c.coordinatorID, "
                + "       s.serviceName, "
                + "       co.coordinatorName,"
                + "       c.serviceStatus, "
                + "       c.endDate, "
                + "       c.endTime, "
                + "       c.feedback "
                + "FROM complrep c "
                + "JOIN services    s  ON c.serviceID      = s.serviceID "
                + "JOIN coordinator co ON c.coordinatorID = co.coordinatorID";

        try (Connection conn = MySQLConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new CompletionReport(
                        rs.getInt("reportID"),
                        rs.getInt("serviceID"),
                        rs.getInt("coordinatorID"),
                        rs.getString("serviceName"),
                        rs.getString("coordinatorName"), // now available
                        rs.getString("serviceStatus"),
                        rs.getDate("endDate"),
                        rs.getTime("endTime"),
                        rs.getString("feedback")));
            }
        } catch (SQLException e) {
            throw new RemoteException("Database error", e);
        }
        return list;
    }

    @Override
    public List<Volunteers> getAllVolunteers() throws RemoteException {
        List<Volunteers> list = new ArrayList<>();
        String sql = "SELECT * FROM volunteer";

        try (Connection conn = MySQLConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Volunteers v = new Volunteers(
                        rs.getInt("volunteerID"),
                        rs.getString("volunteerName"),
                        rs.getString("contactInfo"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("password"));
                list.add(v);
            }
        } catch (SQLException e) {
            throw new RemoteException("Database error fetching volunteers", e);
        }

        return list;
    }

    @Override
    public boolean createBeneficiary(int serviceId, String name, String type) throws RemoteException {
        String sqlCheck = "SELECT COUNT(*) FROM beneficiary WHERE serviceID = ? AND beneficiaryName = ?";
        String sqlInsert = "INSERT INTO beneficiary (serviceID, beneficiaryName, type) VALUES (?, ?, ?)";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement psCheck = conn.prepareStatement(sqlCheck)) {

            psCheck.setInt(1, serviceId);
            psCheck.setString(2, name);
            try (ResultSet rs = psCheck.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    logs.logEvent("Admin", "Duplicate Beneficiary",
                            "Attempt to create duplicate beneficiary '" + name +
                                    "' on service " + serviceId);
                    return false;
                }
            }

            try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                psInsert.setInt(1, serviceId);
                psInsert.setString(2, name);
                psInsert.setString(3, type);
                psInsert.executeUpdate();
            }

            logs.logEvent("Admin", "New Beneficiary",
                    "Created beneficiary '" + name + "' (type=" + type +
                            ") on service " + serviceId);
            return true;
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Creating Beneficiary", e.getMessage());
            throw new RemoteException("Database error creating beneficiary", e);
        }
    }

    @Override
    public Service getServiceById(int serviceId) throws RemoteException {
        ServiceImpl dao = new ServiceImpl();
        try {
            Service svc = dao.getServiceById(serviceId);
            logs.logEvent("Admin", "Fetched Service Details", "ServiceID=" + serviceId);
            return svc;
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error getServiceById", e.getMessage());
            throw new RemoteException("Database error", e);
        }
    }

    @Override
    public List<String> getBeneficiaries(int serviceId) throws RemoteException {
        try {
            return serviceDao.getBeneficiaries(serviceId);
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Fetching Beneficiaries",
                    "serviceId=" + serviceId + " : " + e.getMessage());
            throw new RemoteException("Database error fetching beneficiaries", e);
        }
    }

    @Override
    public int getVolunteerCount(int serviceId) throws RemoteException {
        try {
            return serviceDao.getVolunteerCount(serviceId);
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Fetching VolunteerCount",
                    "serviceId=" + serviceId + " : " + e.getMessage());
            throw new RemoteException("Database error fetching volunteer count", e);
        }
    }

    @Override
    public String getServiceDuration(int serviceId) throws RemoteException {
        try {
            Service s = serviceDao.getServiceById(serviceId);
            return s == null ? "" : s.getServiceDuration();
        } catch (SQLException e) {
            logs.logEvent("Admin", "SQL Error Fetching Duration",
                    "serviceId=" + serviceId + " : " + e.getMessage());
            throw new RemoteException("Database error fetching service duration", e);
        }
    }
}