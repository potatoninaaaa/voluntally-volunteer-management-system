package volunteer.model;

import connection.LogManager;
import connection.MySQLConnection;
import volunteer.interfaces.Volunteers;
import java.sql.SQLIntegrityConstraintViolationException;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class VolunteersImpl extends UnicastRemoteObject implements Volunteers {
    private final LogManager logs;

    public VolunteersImpl(LogManager logs) throws RemoteException {
        super();
        this.logs = Objects.requireNonNull(logs, "LogManager must not be null");
    }

    @Override
    public List<String> getAllVolunteers() throws RemoteException {
        logs.logEvent("Admin", "GetAllVolunteers", "attempt");
        List<String> volunteers = new ArrayList<>();
        String sql = "SELECT volunteerName FROM volunteer";

        try (Connection conn = MySQLConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                volunteers.add(rs.getString("volunteerName"));
            }
            logs.logEvent("Admin", "GetAllVolunteersSuccess", "count=" + volunteers.size());
        } catch (SQLException e) {
            logs.logEvent("Admin", "GetAllVolunteersError", e.getMessage());
            throw new RemoteException("Error fetching volunteers", e);
        }
        return volunteers;
    }

    @Override
    public boolean registerVolunteer(String name, String contactInfo,
                                     int age, String gender,
                                     String address, String password) throws RemoteException {
        logs.logEvent("Volunteer", "RegisterAttempt", "name=" + name);
        boolean success = false;

        String maxIdSql      = "SELECT MAX(volunteerID) FROM volunteer";
        String checkNameSql  = "SELECT COUNT(*) FROM volunteer WHERE volunteerName = ?";
        String insertSql     = "INSERT INTO volunteer "
                + "(volunteerID, volunteerName, contactInfo, age, gender, address, password) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement pMax  = conn.prepareStatement(maxIdSql);
             PreparedStatement pCheck= conn.prepareStatement(checkNameSql)) {

            // new ID
            ResultSet rsMax = pMax.executeQuery();
            int newId = 1;
            if (rsMax.next()) newId = rsMax.getInt(1) + 1;

            // duplicate check
            pCheck.setString(1, name);
            ResultSet rsCheck = pCheck.executeQuery();
            if (rsCheck.next() && rsCheck.getInt(1) > 0) {
                logs.logEvent("Volunteer", "RegisterFailed", "duplicateName=" + name);
                return false;
            }

            // insert
            try (PreparedStatement pIns = conn.prepareStatement(insertSql)) {
                pIns.setInt(1, newId);
                pIns.setString(2, name);
                pIns.setString(3, contactInfo);
                pIns.setInt(4, age);
                pIns.setString(5, gender);
                pIns.setString(6, address);
                pIns.setString(7, password);
                success = pIns.executeUpdate() > 0;
            }

            logs.logEvent("Volunteer",
                    success ? "RegisterSuccess" : "RegisterFailed",
                    "id=" + newId);
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "RegisterError", e.getMessage());
            throw new RemoteException("Error registering volunteer", e);
        }
        return success;
    }

    @Override
    public List<Services> getAllServices() throws RemoteException {
        logs.logEvent("Volunteer", "GetAllServices", "request");
        List<Services> list = new ArrayList<>();
        String sql = "SELECT DISTINCT s.serviceID, s.serviceName, c.categoryName, s.location, "
                + "s.startDate, s.startTime, s.endDate, s.endTime, s.serviceStatus "
                + "FROM SERVICES s "
                + "JOIN CATEGORY c ON s.categoryID = c.categoryID "
                + "WHERE s.serviceStatus != 'Completed' "
                + "AND s.serviceStatus != 'Cancelled'";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                list.add(new Services(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getString("categoryName"),
                        rs.getString("location"),
                        rs.getString("startDate"),
                        rs.getString("startTime"),
                        rs.getString("endDate"),
                        rs.getString("endTime"),
                        rs.getString("serviceStatus")
                ));
            }
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "GetAllServicesError", e.getMessage());
            throw new RemoteException("Error fetching services", e);
        }
        return list;
    }

    @Override
    public List<Beneficiary> getAllBeneficiaries(int serviceID) throws RemoteException {
        logs.logEvent("Volunteer", "GetAllBeneficiaries", "serviceID=" + serviceID);
        List<Beneficiary> list = new ArrayList<>();
        String sql = "SELECT beneficiaryName, type FROM BENEFICIARY WHERE serviceID = ?";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, serviceID);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Beneficiary(
                        rs.getString("beneficiaryName"),
                        rs.getString("type")
                ));
            }
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "GetAllBeneficiariesError", e.getMessage());
            throw new RemoteException("Error fetching beneficiaries", e);
        }
        return list;
    }

    @Override
    public boolean volunteerToService(int serviceId, int volunteerID) throws RemoteException {
        logs.logEvent("Volunteer", "VolunteerToServiceAttempt",
                "volID=" + volunteerID + "; svcID=" + serviceId);

        String insertSql = ""
                + "INSERT INTO VOLASSIGNMENT (volunteerID, serviceID, serviceStatus) "
                + "SELECT ?, serviceID, serviceStatus FROM SERVICES WHERE serviceID = ?";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(insertSql)) {

            st.setInt(1, volunteerID);
            st.setInt(2, serviceId);
            int rows = st.executeUpdate();
            boolean ok = rows > 0;
            logs.logEvent("Volunteer",
                    ok ? "VolunteerToServiceSuccess" : "VolunteerToServiceFailed",
                    "volID=" + volunteerID + "; svcID=" + serviceId);
            return ok;

        } catch (SQLIntegrityConstraintViolationException dup) {
            // this means the (volunteerID, serviceID) pair already exists
            logs.logEvent("Volunteer", "VolunteerToServiceDuplicate",
                    "volID=" + volunteerID + "; svcID=" + serviceId);
            return false;

        } catch (SQLException e) {
            logs.logEvent("Volunteer", "VolunteerToServiceError", e.getMessage());
            throw new RemoteException("Error assigning volunteer to service", e);
        }
    }

    @Override
    public String getVolunteerAssignmentStatus(int volunteerID, int serviceID) throws RemoteException {
        String sql = "SELECT serviceStatus FROM VOLASSIGNMENT WHERE volunteerID = ? AND serviceID = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, volunteerID);
            st.setInt(2, serviceID);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("serviceStatus");
                }
            }
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "GetAssignmentStatusError", e.getMessage());
            throw new RemoteException("Error fetching assignment status", e);
        }
        return null;
    }
    @Override
    public int countVolunteersForService(int serviceID) throws RemoteException {
        logs.logEvent("Volunteer", "CountVolunteersForService", "serviceID=" + serviceID);
        String sql = "SELECT COUNT(*) FROM VOLASSIGNMENT WHERE serviceID = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, serviceID);
            ResultSet rs = st.executeQuery();
            int count = rs.next() ? rs.getInt(1) : 0;
            logs.logEvent("Volunteer", "CountVolunteersForServiceSuccess",
                    "serviceID=" + serviceID + "; count=" + count);
            return count;
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "CountVolunteersForServiceError", e.getMessage());
            throw new RemoteException("Error counting volunteers", e);
        }
    }

    @Override
    public Volunteer getVolunteerByID(int volunteerID) throws RemoteException {
        logs.logEvent("Volunteer", "GetVolunteerByID", "id=" + volunteerID);
        String sql = "SELECT * FROM VOLUNTEER WHERE volunteerID = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, volunteerID);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                Volunteer v = new Volunteer(
                        rs.getInt("volunteerID"),
                        rs.getString("volunteerName"),
                        rs.getString("contactInfo"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("password")
                );
                logs.logEvent("Volunteer", "GetVolunteerByIDSuccess", "id=" + volunteerID);
                return v;
            } else {
                logs.logEvent("Volunteer", "GetVolunteerByIDNotFound", "id=" + volunteerID);
                return null;
            }
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "GetVolunteerByIDError", e.getMessage());
            throw new RemoteException("Error fetching volunteer by ID", e);
        }
    }

    @Override
    public boolean updateVolunteer(Volunteer volunteer) throws RemoteException {
        logs.logEvent("Volunteer", "UpdateVolunteerAttempt",
                "id=" + volunteer.getVolunteerID());
        String sql = "UPDATE VOLUNTEER SET contactInfo=?, age=?, gender=?, address=?, password=? "
                + "WHERE volunteerID=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, volunteer.getContactInfo());
            st.setInt(2, volunteer.getAge());
            st.setString(3, volunteer.getGender());
            st.setString(4, volunteer.getAddress());
            st.setString(5, volunteer.getPassword());
            st.setInt(6, volunteer.getVolunteerID());
            boolean ok = st.executeUpdate() > 0;
            logs.logEvent("Volunteer",
                    ok ? "UpdateVolunteerSuccess" : "UpdateVolunteerFailed",
                    "id=" + volunteer.getVolunteerID());
            return ok;
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "UpdateVolunteerError", e.getMessage());
            throw new RemoteException("Error updating volunteer", e);
        }
    }

    @Override
    public boolean canDeleteVolunteer(int volunteerID) throws RemoteException {
        logs.logEvent("Volunteer", "CanDeleteVolunteerCheck", "id=" + volunteerID);
        String sql = ""
                + "SELECT 1 FROM VOLASSIGNMENT va "
                + "JOIN SERVICES s ON va.serviceID=s.serviceID "
                + "WHERE va.volunteerID=? AND s.serviceStatus!='Completed'";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, volunteerID);
            boolean can = !st.executeQuery().next();
            logs.logEvent("Volunteer", "CanDeleteVolunteerResult",
                    "id=" + volunteerID + "; canDelete=" + can);
            return can;
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "CanDeleteVolunteerError", e.getMessage());
            throw new RemoteException("Error checking delete eligibility", e);
        }
    }

    @Override
    public boolean deleteVolunteer(int volunteerID) throws RemoteException {
        logs.logEvent("Volunteer", "DeleteVolunteerAttempt", "id=" + volunteerID);
        System.out.println("[DEBUG] deleteVolunteer called with volunteerID: " + volunteerID);
        if (!canDeleteVolunteer(volunteerID)) {
            logs.logEvent("Volunteer", "DeleteVolunteerBlocked", "id=" + volunteerID);
            System.out.println("[DEBUG] Cannot delete volunteer: assigned to a service");
            return false;
        }
        String sql = "DELETE FROM VOLUNTEER WHERE volunteerID=?";
        System.out.println("[DEBUG] SQL: " + sql);
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, volunteerID); // Set the parameter!
            System.out.println("[DEBUG] Set parameter 1 to: " + volunteerID);
            boolean ok = st.executeUpdate() > 0;
            logs.logEvent("Volunteer",
                    ok ? "DeleteVolunteerSuccess" : "DeleteVolunteerFailed",
                    "id=" + volunteerID);
            System.out.println("[DEBUG] Delete executed, success: " + ok);
            return ok;
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "DeleteVolunteerError", e.getMessage());
            System.out.println("[DEBUG] SQLException: " + e.getMessage());
            throw new RemoteException("Error deleting volunteer", e);
        }
    }

    @Override
    public List<ServiceCardData> getVolunteeredServicesByEmail(String email) throws RemoteException {
        logs.logEvent("Volunteer", "GetVolunteeredServicesAttempt", "email=" + email);
        List<ServiceCardData> services = new ArrayList<>();
        String sql = ""
                + "SELECT s.serviceID, s.serviceName, c.categoryName, s.location, "
                + "s.startDate, s.startTime, s.endDate, s.endTime, s.serviceStatus, "
                + "GROUP_CONCAT(b.beneficiaryName) AS beneficiaries "
                + "FROM SERVICES s "
                + "JOIN CATEGORY c ON s.categoryID=c.categoryID "
                + "JOIN VOLASSIGNMENT va ON s.serviceID=va.serviceID "
                + "JOIN VOLUNTEER v ON va.volunteerID=v.volunteerID "
                + "JOIN BENEFICIARY b ON s.serviceID=b.serviceID "
                + "WHERE v.contactInfo=? "
                + "GROUP BY s.serviceID";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, email);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                List<String> bens = Optional.ofNullable(rs.getString("beneficiaries"))
                        .map(s -> Arrays.asList(s.split(",")))
                        .orElse(Collections.emptyList());
                services.add(new ServiceCardData(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getString("categoryName"),
                        rs.getString("location"),
                        rs.getString("startDate"),
                        rs.getString("startTime"),
                        rs.getString("endDate"),
                        rs.getString("endTime"),
                        rs.getString("serviceStatus"),
                        bens
                ));
            }
            logs.logEvent("Volunteer", "GetVolunteeredServicesSuccess",
                    "email=" + email + "; count=" + services.size());
        } catch (SQLException e) {
            logs.logEvent("Volunteer", "GetVolunteeredServicesError", e.getMessage());
            throw new RemoteException("Error fetching volunteered services", e);
        }
        return services;
    }
}