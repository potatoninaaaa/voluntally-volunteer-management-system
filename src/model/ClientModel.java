package model;

import interfaces.Login;
import interfaces.Volunteers;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientModel {
    private Login login;
    private Volunteers volunteers;

    public boolean connectToServer(String ip) {
        try{
            Registry registry = LocateRegistry.getRegistry(ip, 1099);
            login = (Login) registry.lookup("Login");
            volunteers = (Volunteers) registry.lookup("voluntally");
            System.out.println("sumakses na sa server " + ip);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Login getLoginStub() {
        return login;
    }

    public Volunteers getVolunteersStub() {
        return volunteers;
    }
}
