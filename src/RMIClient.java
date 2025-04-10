import interfaces.Login;
import controller.LoginController;
import interfaces.Volunteers;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class RMIClient {
    public static void main(String[] args) {
        try{
//            Scanner scanner = new Scanner(System.in);
//            System.out.println("Enter RMI Server IP Address: ");
//            String host = scanner.nextLine();
//            Registry registy = LocateRegistry.getRegistry(host, 1099);


            Registry registy = LocateRegistry.getRegistry(1099);
            Volunteers stub = (Volunteers) registy.lookup("voluntally");

            //for testing
            List<String> volunteers = stub.getAllVolunteers();
            System.out.println("\n--- interfaces.Volunteers List ---");
            for (String name : volunteers) {
                System.out.println("- " + name);
            }


            //login
            Login login = (Login) registy.lookup("Login");
            new LoginController(login);
        } catch (Exception e) {
            System.out.println("ayaw nnmn sumakses ni bading: " +e.getMessage());
            e.printStackTrace();
        }
    }
}
