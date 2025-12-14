package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IStationAssemblage extends Remote {
    // Receive parts from machines
    // Returns true if stored successfully, false otherwise (e.g. full)
    boolean receivePart(String partType, int machineId) throws RemoteException;
    
    // Optional: monitoring methods if needed for client visualization
    String getStockStatus() throws RemoteException;
}
