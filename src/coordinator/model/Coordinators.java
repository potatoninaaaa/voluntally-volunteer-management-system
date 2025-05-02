package coordinator.model;

import java.io.Serializable;

public class Coordinators implements Serializable {
    private int coordinatorID;
    private String coordinatorName, coordEmail, coordPassword;;

    public Coordinators(int coordinatorID, String coordinatorName, String coordEmail, String coordPassword) {
        this.coordinatorID = coordinatorID;
        this.coordinatorName = coordinatorName;
        this.coordEmail = coordEmail;
        this.coordPassword = coordPassword;
    }

    // Getters and Setters
    public int getCoordinatorID() {
        return coordinatorID;
    }

    public void setCoordinatorId(int coordinatorId) {
        this.coordinatorID = coordinatorId;
    }

    public String getCoordPassword() {
        return coordPassword;
    }

    public void setCoordPassword(String password) {
        this.coordPassword = password;
    }

    public String getCoordinatorName() {
        return coordinatorName;
    }

    public void setCoordinatorName(String name) {
        this.coordinatorName = name;
    }

    public void setCoordinatorID(int coordinatorID) {
        this.coordinatorID = coordinatorID;
    }

    public String getCoordEmail() {
        return coordEmail;
    }

    public void setCoordEmail(String coordEmail) {
        this.coordEmail = coordEmail;
    }
}
