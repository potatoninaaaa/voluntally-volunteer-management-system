package volunteer.model;

import connection.MySQLConnection;
import volunteer.interfaces.Volunteers;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VolunteersImpl extends UnicastRemoteObject implements Volunteers {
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

    //services nav bar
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

            // TO IMPLEMENT PROPERLY.. SHOULD BE A POP message not console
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

    @Override
    public List<Services> getAllServices() throws RemoteException {
        List<Services> listOfServices = new ArrayList<>();
        String query = "SELECT s.serviceID, s.serviceName,   c.categoryName, s.location, s.startDate, s.startTime, s.endDate, s.endTime, s.serviceStatus FROM SERVICES s JOIN CATEGORY c ON s.categoryID = c.categoryID";

        try(Connection conn = MySQLConnection.getConnection();
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                Services services = new Services(
                rs.getInt("serviceID"),
                rs.getString("serviceName"),
                rs.getString("categoryName"),
                rs.getString("location"),
                rs.getString("startDate"),
                rs.getString("startTime"),
                rs.getString("endDate"),
                rs.getString("endTime"),
                rs.getString("serviceStatus"));

                listOfServices.add(services);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listOfServices;
    }

    @Override
    public List<Beneficiary> getAllBeneficiaries(int serviceID) throws RemoteException {
        List<Beneficiary> listOfBeneficiaries = new ArrayList<>();
        String query = "SELECT beneficiaryName, type FROM BENEFICIARY WHERE serviceID = ?";
        try (Connection connection = MySQLConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, serviceID);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                listOfBeneficiaries.add(new Beneficiary(rs.getString("beneficiaryName"), rs.getString("type")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listOfBeneficiaries;
    }


    @Override
    public boolean volunteerToService(int serviceId, int volunteerID) throws RemoteException {
        String checkExistingAssignment = """
        SELECT s.startDate, s.endDate, s.startTime, s.endTime
        FROM VOLASSIGNMENT va
        JOIN SERVICES s ON va.serviceID = s.serviceID
        WHERE va.volunteerID = ?
    """;

        String getNewServiceTime = """
        SELECT startDate, endDate, startTime, endTime
        FROM SERVICES
        WHERE serviceID = ?
    """;

        String insertQuery = """
        INSERT INTO VOLASSIGNMENT (volunteerID, serviceID, serviceStatus)
        SELECT ?, serviceID, serviceStatus
        FROM SERVICES
        WHERE serviceID = ?;
    """;

        try (Connection conn = MySQLConnection.getConnection()) {
            LocalDateTime newStart, newEnd;
            try (PreparedStatement newServiceStmt = conn.prepareStatement(getNewServiceTime)) {
                newServiceStmt.setInt(1, serviceId);
                ResultSet newServiceRs = newServiceStmt.executeQuery();
                if (!newServiceRs.next()) {
                    throw new IllegalArgumentException("Service not found.");
                }
                newStart = LocalDateTime.of(
                        newServiceRs.getDate("startDate").toLocalDate(),
                        newServiceRs.getTime("startTime").toLocalTime()
                );
                newEnd = LocalDateTime.of(
                        newServiceRs.getDate("endDate").toLocalDate(),
                        newServiceRs.getTime("endTime").toLocalTime()
                );
            }

            try (PreparedStatement existingStmt = conn.prepareStatement(checkExistingAssignment)) {
                existingStmt.setInt(1, volunteerID);
                ResultSet rs = existingStmt.executeQuery();

                while (rs.next()) {
                    LocalDateTime existingStart = LocalDateTime.of(
                            rs.getDate("startDate").toLocalDate(),
                            rs.getTime("startTime").toLocalTime()
                    );
                    LocalDateTime existingEnd = LocalDateTime.of(
                            rs.getDate("endDate").toLocalDate(),
                            rs.getTime("endTime").toLocalTime()
                    );

                    if (!(newEnd.isBefore(existingStart) || newStart.isAfter(existingEnd))) {
                        throw new IllegalStateException("Volunteer already has a conflicting schedule.");
                    }
                }
            }

            try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                insertStmt.setInt(1, volunteerID);
                insertStmt.setInt(2, serviceId);
                int rowsInserted = insertStmt.executeUpdate();
                return rowsInserted > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RemoteException("Error during volunteer-to-service assignment: " + e.getMessage(), e);
        }
    }



    @Override
    public int countVolunteersForService(int serviceID) throws RemoteException {
        String query = "SELECT COUNT(*) FROM VOLASSIGNMENT WHERE serviceID = ?";
        try (Connection connection = MySQLConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, serviceID);

            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RemoteException("Error counting volunteers.");
        }
        return 0;
    }


    //manage nav bar
    @Override
    public Volunteer getVolunteerByID(int volunteerID) throws RemoteException {
        try (Connection connection = MySQLConnection.getConnection()) {
            String query = "SELECT * FROM VOLUNTEER WHERE volunteerID = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, volunteerID);

            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                return new Volunteer(
                        rs.getInt("volunteerID"),
                        rs.getString("volunteerName"),
                        rs.getString("contactInfo"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

        @Override
        public boolean updateVolunteer(Volunteer volunteer) throws RemoteException {
            try (Connection connection = MySQLConnection.getConnection()) {
                String query = "UPDATE VOLUNTEER SET contactInfo = ?, age = ?, gender = ?, address = ?, password = ? WHERE volunteerID = ? ";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, volunteer.getContactInfo());
                statement.setInt(2, volunteer.getAge());
                statement.setString(3, volunteer.getGender());
                statement.setString(4, volunteer.getAddress());
                statement.setString(5, volunteer.getPassword());
                statement.setInt(6, volunteer.getVolunteerID());

                return statement.executeUpdate() > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override
        public boolean canDeleteVolunteer(int volunteerID) throws RemoteException {
            try(Connection connection = MySQLConnection.getConnection()) {
                String query =  "SELECT * FROM VOLASSIGNMENT va " +
                                "JOIN SERVICES s ON va.serviceID = s.serviceID " +
                                "WHERE va.volunteerID = ? AND s.serviceStatus != 'Completed' ";

                PreparedStatement statement = connection.prepareStatement(query);
                statement.setInt(1, volunteerID);

                ResultSet rs = statement.executeQuery();

                return !rs.next(); //return true
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override
        public boolean deleteVolunteer(int volunteerID) throws RemoteException {
            if (!canDeleteVolunteer(volunteerID)) return false;

            try(Connection connection = MySQLConnection.getConnection()) {
                String query = "DELETE FROM VOLUNTEER WHERE volunteerID = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setInt(1, volunteerID);
                return statement.executeUpdate() > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

    @Override
    public List<ServiceCardData> getVolunteeredServicesByEmail(String email) throws RemoteException {
        List<ServiceCardData> servicesList = new ArrayList<>();
        String query = "SELECT s.serviceID, s.serviceName, c.categoryName, s.location, s.startDate, s.startTime, s.endDate, s.endTime, s.serviceStatus, " +
                "GROUP_CONCAT(b.beneficiaryName) AS beneficiaries " +
                "FROM SERVICES s " +
                "JOIN CATEGORY c ON s.categoryID = c.categoryID " +
                "JOIN VOLASSIGNMENT va ON s.serviceID = va.serviceID " +
                "JOIN VOLUNTEER v ON va.volunteerID = v.volunteerID " +
                "JOIN BENEFICIARY b ON s.serviceID = b.serviceID " +
                "WHERE v.contactInfo = ? " +
                "GROUP BY s.serviceID";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {

            statement.setString(1, email);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                String beneficiariesStr = rs.getString("beneficiaries");
                List<String> beneficiaries = (beneficiariesStr != null) ? Arrays.asList(beneficiariesStr.split(",")) : new ArrayList<>();

                ServiceCardData service = new ServiceCardData(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getString("categoryName"),
                        rs.getString("location"),
                        rs.getString("startDate"),
                        rs.getString("startTime"),
                        rs.getString("endDate"),
                        rs.getString("endTime"),
                        rs.getString("serviceStatus"),
                        beneficiaries
                );
                servicesList.add(service);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return servicesList;
    }

}
