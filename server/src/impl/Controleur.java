package impl;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;
import interfaces.IController;

public class Controleur extends UnicastRemoteObject implements IController {
    private Map<Integer, Boolean> machines; // ID -> isProducing

    public Controleur() throws RemoteException {
        super();
        machines = new HashMap<>();
    }

    @Override
    public synchronized boolean registerMachine(int idMachine) throws RemoteException {
        machines.put(idMachine, true); // Default start producing
        System.out.println("[Controller] Machine " + idMachine + " registered.");
        return true;
    }

    @Override
    public synchronized boolean canProduce(int idMachine) throws RemoteException {
        // Simple logic: if machine is registered and value is true, allow.
        return machines.getOrDefault(idMachine, false);
    }

    @Override
    public void notifyFailure(int idMachine) throws RemoteException {
        System.err.println("[ALERT] FAILURE reported by Machine " + idMachine);
        // Logic to stop machine?
        machines.put(idMachine, false);
        System.out.println("[Controller] Machine " + idMachine + " stopped due to failure.");
    }

    @Override
    public void notifyAnomaly(int idMachine) throws RemoteException {
        System.out.println("[WARNING] Anomaly reported by Machine " + idMachine);
    }

    @Override
    public void notifyStorageStatus(String zoneDetails) throws RemoteException {
        System.out.println("[STATION MSG] " + zoneDetails);
    }

    // Administrative method to start/stop machine (simulated)
    public synchronized void setMachineStatus(int id, boolean active) {
        if (machines.containsKey(id)) {
            machines.put(id, active);
            System.out.println("[Controller] Machine " + id + " status set to: " + (active ? "RUNNING" : "STOPPED"));
        } else {
            System.out.println("Machine " + id + " not found.");
        }
    }
}
