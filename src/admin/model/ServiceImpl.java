package admin.model;

import connection.MySQLConnection;

import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServiceImpl {
    private final Connection conn;

    public ServiceImpl() {
        this.conn = MySQLConnection.getConnection();
    }

    public Service getServiceById(int serviceId) throws SQLException {
        String sql = "SELECT s.serviceID, s.serviceName, s.serviceStatus, " +
                "       s.coordinatorID, s.categoryID, cat.categoryName, " +
                "       s.location, s.startDate, s.startTime, s.endDate, s.endTime " +
                "FROM services s " +
                "JOIN category cat ON s.categoryID = cat.categoryID " +
                "WHERE s.serviceID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next())
                    return null;

                Date startDate = rs.getDate("startDate");
                Time startTime = rs.getTime("startTime");
                Date endDate = rs.getDate("endDate");
                Time endTime = rs.getTime("endTime");

                // compute and set duration
                LocalDateTime start = LocalDateTime.of(startDate.toLocalDate(), startTime.toLocalTime());
                LocalDateTime end = LocalDateTime.of(endDate.toLocalDate(), endTime.toLocalTime());
                Duration duration = Duration.between(start, end);
                long days = duration.toDays();
                long hours = duration.toHours() % 24;
                long mins = duration.toMinutes() % 60;
                String durationStr;
                if (days > 0)
                    durationStr = String.format("%d days %d hrs", days, hours);
                else if (hours > 0)
                    durationStr = String.format("%d hrs %d min", hours, mins);
                else
                    durationStr = String.format("%d min", mins);

                Service svc = new Service(
                        rs.getInt("serviceID"),
                        rs.getString("serviceName"),
                        rs.getString("categoryName"),
                        rs.getInt("categoryID"),
                        rs.getInt("coordinatorID"),
                        rs.getString("location"),
                        startDate,
                        rs.getTimestamp("startTime"),
                        endDate,
                        rs.getTimestamp("endTime"),
                        rs.getString("serviceStatus"),
                        getVolunteerCount(serviceId),
                        durationStr);

                return svc;
            }
        }
    }

    public int getVolunteerCount(int serviceId) throws SQLException {
        String sql = "SELECT COUNT(*) AS cnt " +
                "FROM volassignment " +
                "WHERE serviceID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("cnt") : 0;
            }
        }
    }

    public List<String> getBeneficiaries(int serviceId) throws SQLException {
        String sql = "SELECT beneficiaryName " +
                "FROM beneficiary " +
                "WHERE serviceID = ? " +
                "ORDER BY beneficiaryID";
        List<String> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rs.getString("beneficiaryName"));
                }
            }
        }
        return list;
    }

    public boolean deleteServiceById(int serviceId) throws SQLException {
        Service svc = getServiceById(serviceId);
        if (svc == null)
            return false;
        int volCount = svc.getVolunteerCount();
        String status = svc.getServiceStatus();
        if (volCount > 0 &&
                !status.equalsIgnoreCase("Completed") &&
                !status.equalsIgnoreCase("Cancelled")) {
            throw new IllegalStateException(
                    "Cannot delete service with active volunteers unless status is Completed or Cancelled.");
        }

        boolean oldAuto = conn.getAutoCommit();
        conn.setAutoCommit(false);
        try (PreparedStatement psVol = conn.prepareStatement(
                "DELETE FROM volassignment WHERE serviceID = ?");
                PreparedStatement psSvc = conn.prepareStatement(
                        "DELETE FROM services WHERE serviceID = ?")) {

            psVol.setInt(1, serviceId);
            psVol.executeUpdate();

            psSvc.setInt(1, serviceId);
            int rows = psSvc.executeUpdate();

            conn.commit();
            return rows > 0;
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(oldAuto);
        }
    }

    public List<Volunteers> fetchVolunteersByService(int serviceId) throws SQLException {
        String sql = "SELECT v.volunteerID,\n" +
                "       v.volunteerName,\n" +
                "       v.contactInfo,\n" +
                "       v.age,\n" +
                "       v.gender,\n" +
                "       v.address,\n" +
                "       v.password\n" +
                "FROM volunteer v\n" +
                "JOIN volassignment a ON v.volunteerID = a.volunteerID\n" +
                "WHERE a.serviceID = ?\n" +
                "ORDER BY v.volunteerID";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Volunteers> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(new Volunteers(
                            rs.getInt("volunteerID"),
                            rs.getString("volunteerName"),
                            rs.getString("contactInfo"),
                            rs.getInt("age"),
                            rs.getString("gender"),
                            rs.getString("address"),
                            rs.getString("password")));
                }
                return list;
            }
        }
    }

    public void updateService(
            int serviceId,
            String name,
            int categoryID,
            int coordinatorID,
            String location,
            String startDate, // in "YYYY-MM-DD"
            String startTime, // in "HH:mm:ss"
            String endDate, // in "YYYY-MM-DD"
            String endTime, // in "HH:mm:ss"
            String status) throws SQLException {
        String sql = """
                UPDATE services
                   SET serviceName    = ?,
                       categoryID     = ?,
                       coordinatorID  = ?,
                       location       = ?,
                       startDate      = ?,
                       startTime      = ?,
                       endDate        = ?,
                       endTime        = ?,
                       serviceStatus  = ?
                 WHERE serviceID     = ?
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, categoryID);
            ps.setInt(3, coordinatorID);
            ps.setString(4, location);
            ps.setDate(5, Date.valueOf(startDate));
            ps.setTime(6, Time.valueOf(startTime));
            ps.setDate(7, Date.valueOf(endDate));
            ps.setTime(8, Time.valueOf(endTime));
            ps.setString(9, status);
            ps.setInt(10, serviceId);
            ps.executeUpdate();
        }
    }

    public void replaceBeneficiaries(int serviceId, List<String> beneficiaries) throws SQLException {
        boolean oldAuto = conn.getAutoCommit();
        conn.setAutoCommit(false);
        try (
                PreparedStatement deletePs = conn.prepareStatement(
                        "DELETE FROM beneficiary WHERE serviceID = ?");
                PreparedStatement insertPs = conn.prepareStatement(
                        "INSERT INTO beneficiary (serviceID, beneficiaryName, type) VALUES (?, ?, '')")) {
            // delete old beneficiaries
            deletePs.setInt(1, serviceId);
            deletePs.executeUpdate();

            // insert new beneficiaries
            for (String name : beneficiaries) {
                insertPs.setInt(1, serviceId);
                insertPs.setString(2, name);
                insertPs.addBatch();
            }
            insertPs.executeBatch();

            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(oldAuto);
        }
    }

    public List<String> getAllBeneficiaryNames() throws SQLException {
        List<String> names = new ArrayList<>();
        String sql = "SELECT DISTINCT beneficiaryName FROM beneficiary ORDER BY beneficiaryName";
        try (PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                names.add(rs.getString("beneficiaryName"));
            }
        }
        return names;
    }

    public List<Service> getAllServices() throws SQLException {
        List<Service> list = new ArrayList<>();
        // first grab all the IDs
        String sql = "SELECT serviceID FROM services";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("serviceID");
                Service svc = getServiceById(id);
                if (svc != null) {
                    list.add(svc);
                }
            }
        }
        return list;
    }

    public int createService(
            String name,
            int categoryID,
            int coordinatorID,
            String location,
            String startDate, // in "YYYY-MM-DD"
            String startTime, // in "HH:mm:ss"
            String endDate,   // in "YYYY-MM-DD"
            String endTime,   // in "HH:mm:ss"
            String status) throws SQLException {

        String sql = """
            INSERT INTO services (
                serviceName, categoryID, coordinatorID, 
                location, startDate, startTime, 
                endDate, endTime, serviceStatus
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setInt(2, categoryID);
            ps.setInt(3, coordinatorID);
            ps.setString(4, location);
            ps.setDate(5, Date.valueOf(startDate));
            ps.setTime(6, Time.valueOf(startTime));
            ps.setDate(7, Date.valueOf(endDate));
            ps.setTime(8, Time.valueOf(endTime));
            ps.setString(9, status);

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating service failed, no rows affected.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1); // Return the generated service ID
                } else {
                    throw new SQLException("Creating service failed, no ID obtained.");
                }
            }
        }
    }
}