package com.parking.dao;

import com.parking.model.*;
import java.util.List;

public interface IParkingDAO {


    List<Place> getPlacesDisponibles(String typeVehicule);
    Place getPlaceById(String id);
    void occuperPlace(String idPlace);
    void libererPlace(String idPlace);


    void enregistrerTicket(Ticket ticket);
    Ticket getTicketActifByImmat(String immatriculation);
    List<Ticket> getTicketsActifs();
    List<Ticket> getHistorique();
    void cloturerTicket(Ticket ticket);


    void creerAbonnement(Abonnement abonnement);
    List<Abonnement> getAbonnements();


    void ajouterUtilisateur(Utilisateur utilisateur);
    List<Utilisateur> getUtilisateurs();
    Utilisateur getUtilisateurById(String id);
    Utilisateur authentifier(String nomUser, String motDePasse);


    Tarif getTarifByType(String typeVehicule);


    Parking getParkingPrincipal();
    List<Etage> getEtages();
}