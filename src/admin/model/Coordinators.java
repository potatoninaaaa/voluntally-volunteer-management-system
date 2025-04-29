package admin.model;

import java.io.Serializable;

public class Coordinators implements Serializable {
    private static final long serialVersionUID = 1L;
    public int coordinatorID;
    public String coordinatorName, coordPassword;


    //for id and name only
    public Coordinators(int coordinatorID, String coordinatorName) {
        this.coordinatorID = coordinatorID;
        this.coordinatorName = coordinatorName;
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
