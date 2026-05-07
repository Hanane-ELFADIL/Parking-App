package com.parking.model;

import java.util.Date;

public class Ticket {
    private String idTicket;
    private Date dateEntree;
    private Date dateSortie;
    private double montant;
    private Vehicule vehicule;
    private Place place;
    private boolean actif;

    public Ticket() {}

    public Ticket(String idTicket, Date dateEntree, Vehicule vehicule, Place place) {
        this.idTicket = idTicket;
        this.dateEntree = dateEntree;
        this.vehicule = vehicule;
        this.place = place;
        this.actif = true;
        this.montant = 0;
    }

    public String getIdTicket() { return idTicket; }
    public void setIdTicket(String id) { this.idTicket = id; }

    public Date getDateEntree() { return dateEntree; }
    public void setDateEntree(Date dateEntree) { this.dateEntree = dateEntree; }

    public Date getDateSortie() { return dateSortie; }
    public void setDateSortie(Date dateSortie) { this.dateSortie = dateSortie; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    public Place getPlace() { return place; }
    public void setPlace(Place place) { this.place = place; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public long getDureeHeures() {
        Date fin = (dateSortie != null) ? dateSortie : new Date();
        long diffMs = fin.getTime() - dateEntree.getTime();
        long heures = diffMs / (1000 * 60 * 60);
        return Math.max(1, heures);
    }
}