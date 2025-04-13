package model;

import interfaces.VolunteerLogin;
import interfaces.Volunteers;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientModel {
    private VolunteerLogin login;
    private Volunteers volunteers;

    public boolean connectToServer(String ip) {
        try{
            Registry registry = LocateRegistry.getRegistry(ip, 1099);
            login = (VolunteerLogin) registry.lookup("Login");
            volunteers = (Volunteers) registry.lookup("voluntally");
            System.out.println("sumakses na sa server " + ip);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public VolunteerLogin getLoginStub() {
        return login;
    }

    public Volunteers getVolunteersStub() {
        return volunteers;
    }
}
