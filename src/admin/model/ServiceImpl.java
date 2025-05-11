package admin.model;

import admin.interfaces.ServiceRemote;
import connection.MySQLConnection;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServiceImpl extends UnicastRemoteObject implements ServiceRemote {
    private final Connection conn;

    public ServiceImpl() throws RemoteException {
        super();
        this.conn = MySQLConnection.getConnection();
    }

    @Override
    public List<Service> getAllServices() throws RemoteException, SQLException {
        return fetchAllServices();
    }

    @Override
    public Service getServiceById(int serviceId) throws RemoteException, SQLException {
        return fetchServiceById(serviceId);
    }

    @Override
    public int getVolunteerCount(int serviceId) throws RemoteException, SQLException {
        return fetchVolunteerCount(serviceId);
    }

    @Override
    public String getServiceDuration(int serviceId) throws RemoteException, SQLException {
        Service s = fetchServiceById(serviceId);
        return (s == null ? "" : s.getServiceDuration());
    }

    @Override
    public List<String> getBeneficiaries(int serviceId) throws RemoteException, SQLException {
        return fetchBeneficiaries(serviceId);
    }

    @Override
    public List<Volunteers> fetchVolunteersByService(int serviceId)
            throws RemoteException, SQLException {
        return fetchVolunteersForService(serviceId);
    }

    @Override
    public int createService(String name,
                             int categoryID,
                             int coordinatorID,
                             String location,
                             String startDate,
                             String startTime,
                             String endDate,
                             String endTime,
                             String status)
            throws RemoteException, SQLException {
        return createServiceJdbc(name, categoryID, coordinatorID, location,
                startDate, startTime, endDate, endTime, status);
    }

    @Override
    public void updateService(int serviceId,
                              String name,
                              int categoryID,
                              int coordinatorID,
                              String location,
                              String startDate,
                              String startTime,
                              String endDate,
                              String endTime,
                              String status)
            throws RemoteException, SQLException {
        updateServiceJdbc(serviceId, name, categoryID, coordinatorID,
                location, startDate, startTime, endDate, endTime, status);
    }

    @Override
    public void replaceBeneficiaries(int serviceId, List<String> beneficiaries)
            throws RemoteException, SQLException {
        replaceBeneficiariesJdbc(serviceId, beneficiaries);
    }

    @Override
    public boolean deleteServiceById(int serviceId)
            throws RemoteException, SQLException {
        return deleteServiceByIdJdbc(serviceId);
    }

    @Override
    public List<String> getAllBeneficiaryNames() throws RemoteException, SQLException {
        return getAllBeneficiaryNamesJdbc();
    }

    private List<Service> fetchAllServices() throws SQLException {
        List<Service> list = new ArrayList<>();
        String sql = "SELECT serviceID FROM services";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Service s = fetchServiceById(rs.getInt("serviceID"));
                if (s != null) list.add(s);
            }
        }
        return list;
    }

    private Service fetchServiceById(int serviceId) throws SQLException {
        String sql = """
            SELECT s.serviceID, s.serviceName, s.serviceStatus,
                   s.coordinatorID, s.categoryID, cat.categoryName,
                   s.location, s.startDate, s.startTime,
                   s.endDate,   s.endTime
              FROM services s
              JOIN category cat ON s.categoryID = cat.categoryID
             WHERE s.serviceID = ?
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;

                Date startDate = rs.getDate("startDate");
                Time startTime = rs.getTime("startTime");
                Date endDate   = rs.getDate("endDate");
                Time endTime   = rs.getTime("endTime");

                // compute duration
                LocalDateTime st = LocalDateTime.of(
                        startDate.toLocalDate(), startTime.toLocalTime());
                LocalDateTime en = LocalDateTime.of(
                        endDate.toLocalDate(),   endTime.toLocalTime());
                Duration d = Duration.between(st, en);
                long days = d.toDays(), hrs = d.toHours() % 24, mins = d.toMinutes() % 60;
                String durationStr;
                if (days > 0) {
                    String dayLabel = days == 1 ? "day" : "days";
                    String hrLabel  = hrs  == 1 ? "hr"  : "hrs";
                    durationStr = String.format("%d %s %d %s", days, dayLabel, hrs, hrLabel);
                } else if (hrs > 0) {
                    String hrLabel  = hrs  == 1 ? "hr"  : "hrs";
                    String minLabel = mins == 1 ? "min" : "mins";
                    durationStr = String.format("%d %s %d %s", hrs, hrLabel, mins, minLabel);
                } else {
                    String minLabel = mins == 1 ? "min" : "mins";
                    durationStr = String.format("%d %s", mins, minLabel);
                }

                return new Service(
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
                        fetchVolunteerCount(serviceId),
                        durationStr
                );
            }
        }
    }

    private int fetchVolunteerCount(int serviceId) throws SQLException {
        String sql = "SELECT COUNT(*) AS cnt FROM volassignment WHERE serviceID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("cnt") : 0;
            }
        }
    }

    private List<String> fetchBeneficiaries(int serviceId) throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT beneficiaryName FROM beneficiary WHERE serviceID=? ORDER BY beneficiaryID";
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

    private List<Volunteers> fetchVolunteersForService(int serviceId) throws SQLException {
        List<Volunteers> list = new ArrayList<>();
        String sql = """
            SELECT v.volunteerID, v.volunteerName, v.contactInfo,
                   v.age, v.gender, v.address, v.password
              FROM volunteer v
              JOIN volassignment a ON v.volunteerID = a.volunteerID
             WHERE a.serviceID = ?
             ORDER BY v.volunteerID
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        }
        return list;
    }

    private void updateServiceJdbc(int serviceId,
                                   String name,
                                   int categoryID,
                                   int coordinatorID,
                                   String location,
                                   String startDate,
                                   String startTime,
                                   String endDate,
                                   String endTime,
                                   String status)
            throws SQLException {
        String sql = """
            UPDATE services
               SET serviceName   = ?,
                   categoryID    = ?,
                   coordinatorID = ?,
                   location      = ?,
                   startDate     = ?,
                   startTime     = ?,
                   endDate       = ?,
                   endTime       = ?,
                   serviceStatus = ?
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

    private void replaceBeneficiariesJdbc(int serviceId, List<String> beneficiaries)
            throws SQLException {
        boolean old = conn.getAutoCommit();
        conn.setAutoCommit(false);
        try (PreparedStatement del =
                     conn.prepareStatement("DELETE FROM beneficiary WHERE serviceID = ?");
             PreparedStatement ins =
                     conn.prepareStatement("INSERT INTO beneficiary (serviceID, beneficiaryName, type) VALUES (?, ?, '')")) {

            del.setInt(1, serviceId);
            del.executeUpdate();

            for (String b : beneficiaries) {
                ins.setInt(1, serviceId);
                ins.setString(2, b);
                ins.addBatch();
            }
            ins.executeBatch();
            conn.commit();
        } catch (SQLException ex) {
            conn.rollback();
            throw ex;
        } finally {
            conn.setAutoCommit(old);
        }
    }

    private boolean deleteServiceByIdJdbc(int serviceId) throws SQLException {
        Service s = fetchServiceById(serviceId);
        if (s == null) return false;

        int volCount = s.getVolunteerCount();
        String st    = s.getServiceStatus();
        if (volCount > 0 &&
                !st.equalsIgnoreCase("Completed") &&
                !st.equalsIgnoreCase("Cancelled")) {
            throw new IllegalStateException(
                    "Cannot delete service with active volunteers unless Completed or Cancelled");
        }

        boolean old = conn.getAutoCommit();
        conn.setAutoCommit(false);
        try (PreparedStatement delA = conn.prepareStatement(
                "DELETE FROM volassignment WHERE serviceID = ?");
             PreparedStatement delS = conn.prepareStatement(
                     "DELETE FROM services WHERE serviceID = ?")) {
            delA.setInt(1, serviceId);
            delA.executeUpdate();
            delS.setInt(1, serviceId);
            int rows = delS.executeUpdate();
            conn.commit();
            return rows > 0;
        } catch (SQLException ex) {
            conn.rollback();
            throw ex;
        } finally {
            conn.setAutoCommit(old);
        }
    }

    private List<String> getAllBeneficiaryNamesJdbc() throws SQLException {
        List<String> names = new ArrayList<>();
        String sql = "SELECT DISTINCT beneficiaryName FROM beneficiary ORDER BY beneficiaryName";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                names.add(rs.getString(1));
            }
        }
        return names;
    }

    private int createServiceJdbc(String name,
                                  int categoryID,
                                  int coordinatorID,
                                  String location,
                                  String startDate,
                                  String startTime,
                                  String endDate,
                                  String endTime,
                                  String status)
            throws SQLException {
        String sql = """
            INSERT INTO services (
                serviceName, categoryID, coordinatorID,
                location, startDate, startTime,
                endDate, endTime, serviceStatus
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setInt(2, categoryID);
            ps.setInt(3, coordinatorID);
            ps.setString(4, location);
            ps.setDate(5, Date.valueOf(startDate));
            ps.setTime(6, Time.valueOf(startTime));
            ps.setDate(7, Date.valueOf(endDate));
            ps.setTime(8, Time.valueOf(endTime));
            ps.setString(9, status);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
                else throw new SQLException("No ID obtained");
            }
        }
    }
}