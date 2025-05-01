package coordinator.model;

public class CoordinatorModel {
    private String coordinatorId;
    private String password;
    private String name;

    public CoordinatorModel(String coordinatorId, String password, String name) {
        this.coordinatorId = coordinatorId;
        this.password = password;
        this.name = name;
    }

    // Getters and Setters
    public String getCoordinatorId() {
        return coordinatorId;
    }

    public void setCoordinatorId(String coordinatorId) {
        this.coordinatorId = coordinatorId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}