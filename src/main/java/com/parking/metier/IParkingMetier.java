package com.parking.metier;

import com.parking.model.*;
import java.util.Date;
import java.util.List;

public interface IParkingMetier {


    Ticket enregistrerEntree(Vehicule vehicule);


    double calculerMontant(Ticket ticket);
    Ticket enregistrerSortie(String immatriculation);


    boolean creerAbonnement(String userId, String immat,
                            Date dateDebut, Date dateFin, double montant);
    List<Abonnement> getAbonnements();


    Parking getParkingPrincipal();
    List<Ticket> getTicketsActifs();
    List<Ticket> getHistorique();


    Utilisateur authentifier(String nomUser, String motDePasse);
    void ajouterUtilisateur(Utilisateur utilisateur);
    List<Utilisateur> getUtilisateurs();
}