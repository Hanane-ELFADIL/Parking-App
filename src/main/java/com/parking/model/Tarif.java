package com.parking.model;

public class Tarif {
    private String id;
    private String typeVehicule;
    private double prixHeure;
    private double prixJour;

    public Tarif() {}

    public Tarif(String id, String typeVehicule, double prixHeure, double prixJour) {
        this.id = id;
        this.typeVehicule = typeVehicule;
        this.prixHeure = prixHeure;
        this.prixJour = prixJour;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTypeVehicule() { return typeVehicule; }
    public void setTypeVehicule(String t) { this.typeVehicule = t; }

    public double getPrixHeure() { return prixHeure; }
    public void setPrixHeure(double prixHeure) { this.prixHeure = prixHeure; }

    public double getPrixJour() { return prixJour; }
    public void setPrixJour(double prixJour) { this.prixJour = prixJour; }
}