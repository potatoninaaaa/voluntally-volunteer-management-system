package admin.model;

import admin.interfaces.AdminLogin;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class AdminLoginImpl extends UnicastRemoteObject implements AdminLogin {
    public AdminLoginImpl() throws RemoteException{}

    @Override
    public boolean login(String email, String password) throws RemoteException {
        return email.equals("voluntally@admin.ph") && password.equals("123456789");
    }
}
