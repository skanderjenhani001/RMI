package model;

import java.io.Serializable;

public class StorageZone implements Serializable {
    private String typePartie;
    private int capaciteMax;
    private int quantiteActuelle;

    public StorageZone(String typePartie, int capaciteMax) {
        this.typePartie = typePartie;
        this.capaciteMax = capaciteMax;
        this.quantiteActuelle = 0;
    }

    public synchronized boolean deposerPartie() {
        if (!estPleine()) {
            quantiteActuelle++;
            return true;
        }
        return false;
    }

    public synchronized boolean retirerPartie() {
        if (!estVide()) {
            quantiteActuelle--;
            return true;
        }
        return false;
    }

    public boolean estVide() {
        return quantiteActuelle == 0;
    }

    public boolean estPleine() {
        return quantiteActuelle >= capaciteMax;
    }

    // Getters
    public String getTypePartie() { return typePartie; }
    public int getCapaciteMax() { return capaciteMax; }
    public int getQuantiteActuelle() { return quantiteActuelle; }
}
