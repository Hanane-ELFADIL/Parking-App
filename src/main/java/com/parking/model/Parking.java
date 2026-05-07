package com.parking.model;

import java.util.ArrayList;
import java.util.List;

public class Parking {
    private String idParking;
    private String nom;
    private String adresse;
    private List<Etage> etages;

    public Parking() { this.etages = new ArrayList<>(); }

    public Parking(String idParking, String nom, String adresse) {
        this.idParking = idParking;
        this.nom = nom;
        this.adresse = adresse;
        this.etages = new ArrayList<>();
    }

    public String getIdParking() { return idParking; }
    public void setIdParking(String idParking) { this.idParking = idParking; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public int getPlacesDisponibles() {
        return etages.stream().mapToInt(Etage::getPlacesLibres).sum();
    }

    public List<Etage> getEtages() { return etages; }
    public void setEtages(List<Etage> etages) { this.etages = etages; }

    public void addEtage(Etage etage) { this.etages.add(etage); }
}