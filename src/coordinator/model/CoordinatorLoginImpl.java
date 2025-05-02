package coordinator.model;

import connection.LogManager;
import connection.MySQLConnection;
import coordinator.interfaces.CoordinatorLogin;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CoordinatorLoginImpl extends UnicastRemoteObject implements CoordinatorLogin {
    private final LogManager logs;

    public CoordinatorLoginImpl(LogManager logs) throws RemoteException {
        super();
        this.logs = logs;
    }

    Connection connection = MySQLConnection.getConnection();

    @Override
    public boolean authenticate(String coordEmail, String password) {
        logs.logEvent("Connection", "CoordinatorLoginAttempt", "email=" + coordEmail);
        String query = "SELECT * FROM coordinator WHERE coordEmail = ? AND coordPassword = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, coordEmail);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            logs.logEvent("Coordinator", "LoginError", "email=" + coordEmail + "; error=" + e.getMessage());
            return false;
        }
    }

    public Coordinators getCoordinatorByEmail(String email) throws RemoteException {
        Coordinators coordinator = null;
        try {
            String sql = "SELECT * FROM coordinator WHERE coordEmail = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, email);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                coordinator = new Coordinators (
                        rs.getInt("coordinatorID"),
                        rs.getString("coordinatorName"),
                        rs.getString("coordEmail"),
                        rs.getString("coordPassword")
                );
            }
        } catch (SQLException ee) {
            ee.printStackTrace();

        }
        return coordinator;
    }
}
