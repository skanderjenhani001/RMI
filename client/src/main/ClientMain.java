package main;

import java.rmi.Naming;
import interfaces.IController;
import interfaces.IStationAssemblage;
import impl.Machine;

public class ClientMain {
    public static void main(String[] args) {
        try {
            System.out.println("Looking up Remote Objects...");
            IController controller = (IController) Naming.lookup("rmi://localhost:1099/Controller");
            IStationAssemblage station = (IStationAssemblage) Naming.lookup("rmi://localhost:1099/Station");

            System.out.println("Starting Machines...");
            // Create 3 machines
            for (int i = 1; i <= 3; i++) {
                Machine m = new Machine(i, controller, station);
                new Thread(m).start();
                System.out.println("Started Machine " + i);
            }
            
        } catch (Exception e) {
            System.err.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
