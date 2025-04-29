package admin.model;

import admin.interfaces.Admin;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class AdminImpl extends UnicastRemoteObject implements Admin {
    public AdminImpl() throws RemoteException{}

    //implementation here....
}
