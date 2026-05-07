package com.parking.model;

public class Voiture extends Vehicule {
    private int nbrPortes;

    public Voiture() {}

    public Voiture(String idVehicule, String immatriculation, String marque, int nbrPortes) {
        super(idVehicule, immatriculation, marque);
        this.nbrPortes = nbrPortes;
    }

    public int getNbrPortes() { return nbrPortes; }
    public void setNbrPortes(int nbrPortes) { this.nbrPortes = nbrPortes; }

    @Override
    public String getType() { return "voiture"; }
}