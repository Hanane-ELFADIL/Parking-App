package com.parking.model;

public abstract class Vehicule {
    private String idVehicule;
    private String immatriculation;
    private String marque;

    public Vehicule() {}

    public Vehicule(String idVehicule, String immatriculation, String marque) {
        this.idVehicule = idVehicule;
        this.immatriculation = immatriculation;
        this.marque = marque;
    }

    public String getIdVehicule() { return idVehicule; }
    public void setIdVehicule(String id) { this.idVehicule = id; }

    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immat) { this.immatriculation = immat; }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public abstract String getType();
}