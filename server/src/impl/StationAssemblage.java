package impl;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;
import interfaces.IStationAssemblage;
import interfaces.IController;
import model.StorageZone;

public class StationAssemblage extends UnicastRemoteObject implements IStationAssemblage {
    private Map<String, StorageZone> storageZones;
    private IController controller;

    public StationAssemblage(IController controller) throws RemoteException {
        super();
        this.controller = controller;
        this.storageZones = new HashMap<>();
        
        // Initialize some zones
        storageZones.put("A", new StorageZone("A", 10));
        storageZones.put("B", new StorageZone("B", 10));
    }

    @Override
    public synchronized boolean receivePart(String partType, int machineId) throws RemoteException {
        StorageZone zone = storageZones.get(partType);
        if (zone == null) {
            System.err.println("Unknown part type: " + partType);
            return false;
        }

        if (zone.deposerPartie()) {
            System.out.println("[Station] Received part " + partType + " from Machine " + machineId + ". Current: " + zone.getQuantiteActuelle());
            
            if (zone.estPleine()) {
                controller.notifyStorageStatus("Zone " + partType + " is FULL!");
            }
            return true;
        } else {
            System.out.println("[Station] Refused part " + partType + " from Machine " + machineId + " (Zone Full)");
            controller.notifyStorageStatus("Zone " + partType + " overflow attempt!");
            return false;
        }
    }

    @Override
    public String getStockStatus() throws RemoteException {
        StringBuilder sb = new StringBuilder("Stock Status:\n");
        for (StorageZone z : storageZones.values()) {
            sb.append(z.getTypePartie()).append(": ")
              .append(z.getQuantiteActuelle()).append("/")
              .append(z.getCapaciteMax()).append("\n");
        }
        return sb.toString();
    }
}
