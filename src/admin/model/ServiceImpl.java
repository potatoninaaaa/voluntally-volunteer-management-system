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
        String sql =
                "SELECT s.serviceID, s.serviceName, s.serviceStatus, " +
                        "       s.coordinatorID, s.categoryID, cat.categoryName, " +
                        "       s.location, s.startDate, s.startTime, s.endDate, s.endTime " +
                        "FROM services s " +
                        "JOIN category cat ON s.categoryID = cat.categoryID " +
                        "WHERE s.serviceID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;

                Date startDate = rs.getDate("startDate");
                Time startTime = rs.getTime("startTime");
                Date endDate   = rs.getDate("endDate");
                Time endTime   = rs.getTime("endTime");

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
                        rs.getString("serviceStatus")
                );

                // compute volunteer count
                svc.setVolunteerCount(getVolunteerCount(serviceId));

                // compute and set duration
                LocalDateTime start = LocalDateTime.of(startDate.toLocalDate(), startTime.toLocalTime());
                LocalDateTime end   = LocalDateTime.of(endDate.toLocalDate(),   endTime.toLocalTime());
                Duration duration = Duration.between(start, end);
                long days   = duration.toDays();
                long hours  = duration.toHours() % 24;
                long mins   = duration.toMinutes() % 60;
                String durationStr;
                if (days > 0) durationStr = String.format("%d days %d hrs", days, hours);
                else if (hours > 0) durationStr = String.format("%d hrs %d min", hours, mins);
                else durationStr = String.format("%d min", mins);
                svc.setServiceDuration(durationStr);

                return svc;
            }
        }
    }

    public int getVolunteerCount(int serviceId) throws SQLException {
        String sql =
                "SELECT COUNT(*) AS cnt " +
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
        String sql =
                "SELECT beneficiaryName " +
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
        if (svc == null) return false;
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
        String sql =
                "SELECT v.volunteerID,\n" +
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
                            rs.getString("password")
                    ));
                }
                return list;
            }
        }
    }
}