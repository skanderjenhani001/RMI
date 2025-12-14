package main;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import impl.Controleur;
import impl.StationAssemblage;
import interfaces.IController;
import interfaces.IStationAssemblage;

public class ServerMain {
    public static void main(String[] args) {
        try {
            System.out.println("Starting RMI Registry...");
            LocateRegistry.createRegistry(1099);

            System.out.println("Instantiating Remote Objects...");
            IController controller = new Controleur();
            IStationAssemblage station = new StationAssemblage(controller);

            System.out.println("Binding Remote Objects...");
            Naming.rebind("rmi://localhost:1099/Controller", controller);
            Naming.rebind("rmi://localhost:1099/Station", station);

            System.out.println("Server is ready and running.");
            
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
