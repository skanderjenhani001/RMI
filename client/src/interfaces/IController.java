package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IController extends Remote {
    // Machine registration and control
    boolean registerMachine(int idMachine) throws RemoteException;
    boolean canProduce(int idMachine) throws RemoteException; // "Start/stop machines remotely" via pull control

    // Alerts from Machines
    void notifyFailure(int idMachine) throws RemoteException; // "panne"
    void notifyAnomaly(int idMachine) throws RemoteException; // "anomaly"

    // Alerts from Assembly Station
    void notifyStorageStatus(String zoneDetails) throws RemoteException;
}
