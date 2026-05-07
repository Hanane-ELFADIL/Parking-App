package com.parking.model;

import java.util.Date;

public class Abonnement {
    private String idAb;
    private Date dateDebut;
    private Date dateFin;
    private double montant;
    private String etat;
    private Utilisateur utilisateur;
    private String immatriculation;

    public Abonnement() {}

    public Abonnement(String idAb, Date dateDebut, Date dateFin,
                      double montant, Utilisateur utilisateur, String immatriculation) {
        this.idAb = idAb;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.montant = montant;
        this.utilisateur = utilisateur;
        this.immatriculation = immatriculation;
        this.etat = new Date().before(dateFin) ? "actif" : "expiré";
    }

    public String getIdAb() { return idAb; }
    public void setIdAb(String idAb) { this.idAb = idAb; }

    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }

    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immat) { this.immatriculation = immat; }
}