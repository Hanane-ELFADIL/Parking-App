package com.parking.metier;

import com.parking.dao.IParkingDAO;
import com.parking.model.*;
import java.util.Date;
import java.util.List;

public class ParkingMetierImpl implements IParkingMetier {


    private IParkingDAO dao;

    public ParkingMetierImpl(IParkingDAO dao) {
        this.dao = dao;
    }



    @Override
    public Ticket enregistrerEntree(Vehicule vehicule) {
        // 1. Chercher une place disponible selon le type
        List<Place> places = dao.getPlacesDisponibles(vehicule.getType());
        if (places.isEmpty()) {
            throw new RuntimeException("Aucune place disponible pour : " + vehicule.getType());
        }


        Place place = places.get(0);


        Ticket ticket = new Ticket(null, new Date(), vehicule, place);


        dao.occuperPlace(place.getId());
        dao.enregistrerTicket(ticket);

        return ticket;
    }



    @Override
    public double calculerMontant(Ticket ticket) {
        Tarif tarif = dao.getTarifByType(ticket.getVehicule().getType());
        long heures = ticket.getDureeHeures();

        if (heures >= 24) {
            long jours = heures / 24 + 1;
            return jours * tarif.getPrixJour();
        }
        return heures * tarif.getPrixHeure();
    }

    @Override
    public Ticket enregistrerSortie(String immatriculation) {

        Ticket ticket = dao.getTicketActifByImmat(immatriculation);
        if (ticket == null) {
            throw new RuntimeException("Aucun ticket actif pour : " + immatriculation);
        }


        double montant = calculerMontant(ticket);
        ticket.setMontant(montant);


        dao.cloturerTicket(ticket);
        dao.libererPlace(ticket.getPlace().getId());

        return ticket;
    }



    @Override
    public boolean creerAbonnement(String userId, String immat,
                                   Date dateDebut, Date dateFin, double montant) {
        Utilisateur utilisateur = dao.getUtilisateurById(userId);
        if (utilisateur == null) return false;

        Abonnement ab = new Abonnement(null, dateDebut, dateFin,
                montant, utilisateur, immat);
        dao.creerAbonnement(ab);
        return true;
    }

    @Override
    public List<Abonnement> getAbonnements() {
        return dao.getAbonnements();
    }



    @Override
    public Parking getParkingPrincipal() {
        return dao.getParkingPrincipal();
    }

    @Override
    public List<Ticket> getTicketsActifs() {
        return dao.getTicketsActifs();
    }

    @Override
    public List<Ticket> getHistorique() {
        return dao.getHistorique();
    }



    @Override
    public Utilisateur authentifier(String nomUser, String motDePasse) {
        return dao.authentifier(nomUser, motDePasse);
    }

    @Override
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        dao.ajouterUtilisateur(utilisateur);
    }

    @Override
    public List<Utilisateur> getUtilisateurs() {
        return dao.getUtilisateurs();
    }
}