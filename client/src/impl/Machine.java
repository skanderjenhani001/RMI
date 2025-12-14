package impl;

import java.util.Random;
import interfaces.IController;
import interfaces.IStationAssemblage;

public class Machine implements Runnable {
    private int id;
    private IController controller;
    private IStationAssemblage station;
    private Random random;
    private String[] partTypes = {"A", "B"};

    public Machine(int id, IController controller, IStationAssemblage station) {
        this.id = id;
        this.controller = controller;
        this.station = station;
        this.random = new Random();
    }

    @Override
    public void run() {
        try {
            // Register with controller
            controller.registerMachine(id);

            while (true) {
                // Check if allowed to produce
                if (controller.canProduce(id)) {
                    producePart();
                } else {
                    System.out.println("[Machine " + id + "] Stopped by Controller. Waiting...");
                    Thread.sleep(5000); 
                }
                
                // Simulate periodic failure or anomaly check
                if (random.nextInt(100) < 5) { // 5% chance
                   simulateAnomaly();
                }
            }
        } catch (Exception e) {
            System.err.println("Machine " + id + " exception: " + e.getMessage());
        }
    }

    private void producePart() throws Exception {
        // Simulate production time
        int prodTime = 1000 + random.nextInt(2000);
        System.out.println("[Machine " + id + "] Producing part...");
        Thread.sleep(prodTime);

        // Determine part type
        String partType = partTypes[random.nextInt(partTypes.length)];
        
        // Deliver to station
        boolean success = station.receivePart(partType, id);
        if (success) {
            System.out.println("[Machine " + id + "] Delivered part " + partType);
        } else {
            System.err.println("[Machine " + id + "] Delivery FAILED (Station Full?)");
            // Could retry or notify controller (controller already notified by station)
            Thread.sleep(2000); // Backoff
        }
    }

    private void simulateAnomaly() throws Exception {
        System.out.println("[Machine " + id + "] Detected ANOMALY!");
        controller.notifyAnomaly(id);
        // If it was a critical failure (panne), we would call notifyFailure and maybe stop loop
        if (random.nextInt(100) < 10) { // 10% chance of anomaly being a failure
             System.err.println("[Machine " + id + "] CRITICAL FAILURE!");
             controller.notifyFailure(id);
             // Stop logical execution
             Thread.currentThread().join(); 
        }
    }
}
