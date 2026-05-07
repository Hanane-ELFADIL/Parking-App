package com.parking.model;

public class Camion extends Vehicule {
    private double longueur;

    public Camion() {}

    public Camion(String idVehicule, String immatriculation, String marque, double longueur) {
        super(idVehicule, immatriculation, marque);
        this.longueur = longueur;
    }

    public double getLongueur() { return longueur; }
    public void setLongueur(double longueur) { this.longueur = longueur; }

    @Override
    public String getType() { return "camion"; }
}