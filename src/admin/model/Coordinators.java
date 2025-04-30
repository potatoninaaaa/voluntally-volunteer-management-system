package admin.model;

import java.io.Serializable;

public class Coordinators implements Serializable {
    private int coordinatorID;
    private String coordinatorName;
    private String coordEmail;
    private String coordPassword;

    public Coordinators(int coordinatorID, String coordinatorName,
                        String coordEmail, String coordPassword) {
        this.coordinatorID = coordinatorID;
        this.coordinatorName = coordinatorName;
        this.coordEmail = coordEmail;
        this.coordPassword = coordPassword;
    }

    // Minimal constructor (if needed)
    public Coordinators(int coordinatorID, String coordinatorName) {
        this(coordinatorID, coordinatorName, "", "");
    }


    //full constructor
    public Coordinators(int coordinatorID, String coordinatorName, String coordPassword) {
        this.coordinatorID = coordinatorID;
        this.coordinatorName = coordinatorName;
        this.coordPassword = coordPassword;
    }


    public int getCoordinatorID() {
        return coordinatorID;
    }

    public String getCoordEmail() { return coordEmail;
    }

    public String getCoordinatorName() {
        return coordinatorName;
    }

    public String getCoordPassword() {
        return coordPassword;
    }

    public void setCoordinatorID(int coordinatorID) {
        this.coordinatorID = coordinatorID;
    }

    public void setCoordinatorName(String coordinatorName) {
        this.coordinatorName = coordinatorName;
    }

    public void setCoordPassword(String coordPassword) {
        this.coordPassword = coordPassword;
    }
}
