package coordinator.interfaces;

public interface CoordinatorLoginInterface {
    boolean authenticate(String coordinatorId, String password);

    void login();

    void logout();
}