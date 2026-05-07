package com.parking.dao;

import com.parking.model.*;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingDAOImpl implements IParkingDAO {

    private static List<Utilisateur> utilisateurs = new ArrayList<>();
    private static List<Ticket> tickets = new ArrayList<>();
    private static List<Abonnement> abonnements = new ArrayList<>();
    private static Parking parking;
    private static Map<String, Tarif> tarifs = new HashMap<>();
    private static int ticketCounter = 1;
    private static int abCounter = 1;

    static {

        tarifs.put("voiture", new Tarif("T1", "voiture", 10.0, 80.0));
        tarifs.put("camion",  new Tarif("T2", "camion",  25.0, 180.0));


        parking = new Parking("P1", "Parking Al Massira", "Rue Al Massira, Marrakech");
        for (int e = 1; e <= 4; e++) {
            Etage etage = new Etage("E" + e, e);
            for (int p = 1; p <= 20; p++) {
                String type = (p % 5 == 0) ? "camion" : "voiture";
                Place place = new Place(
                        "E" + e + "-P" + String.format("%02d", p), p, true, type
                );
                etage.addPlace(place);
            }
            parking.addEtage(etage);
        }


        utilisateurs.add(new Utilisateur("U001", "Admin",       "admin",  "admin123"));
        utilisateurs.add(new Utilisateur("U002", "Sara Idrissi","client", "sara123"));
        utilisateurs.add(new Utilisateur("U003", "Khalid Mrani","client", "khalid123"));
    }



    @Override
    public List<Place> getPlacesDisponibles(String typeVehicule) {
        return parking.getEtages().stream()
                .flatMap(e -> e.getPlaces().stream())
                .filter(p -> p.isDisponible() && p.getTypeVehicule().equals(typeVehicule))
                .collect(Collectors.toList());
    }

    @Override
    public Place getPlaceById(String id) {
        return parking.getEtages().stream()
                .flatMap(e -> e.getPlaces().stream())
                .filter(p -> p.getId().equals(id))
                .findFirst().orElse(null);
    }

    @Override
    public void occuperPlace(String idPlace) {
        for (Etage etage : parking.getEtages()) {
            for (Place place : etage.getPlaces()) {
                if (place.getId().equals(idPlace)) {
                    place.setDisponible(false);
                    etage.setPlacesLibres(etage.getPlacesLibres() - 1);
                    return;
                }
            }
        }
    }

    @Override
    public void libererPlace(String idPlace) {
        for (Etage etage : parking.getEtages()) {
            for (Place place : etage.getPlaces()) {
                if (place.getId().equals(idPlace)) {
                    place.setDisponible(true);
                    etage.setPlacesLibres(etage.getPlacesLibres() + 1);
                    return;
                }
            }
        }
    }



    @Override
    public void enregistrerTicket(Ticket ticket) {
        ticket.setIdTicket("TK" + String.format("%03d", ticketCounter++));
        tickets.add(ticket);
    }

    @Override
    public Ticket getTicketActifByImmat(String immatriculation) {
        return tickets.stream()
                .filter(t -> t.isActif() &&
                        t.getVehicule().getImmatriculation().equalsIgnoreCase(immatriculation))
                .findFirst().orElse(null);
    }

    @Override
    public List<Ticket> getTicketsActifs() {
        return tickets.stream().filter(Ticket::isActif).collect(Collectors.toList());
    }

    @Override
    public List<Ticket> getHistorique() {
        return tickets.stream().filter(t -> !t.isActif()).collect(Collectors.toList());
    }

    @Override
    public void cloturerTicket(Ticket ticket) {
        ticket.setActif(false);
        ticket.setDateSortie(new Date());
    }



    @Override
    public void creerAbonnement(Abonnement abonnement) {
        abonnement.setIdAb("AB" + String.format("%03d", abCounter++));
        abonnements.add(abonnement);
    }

    @Override
    public List<Abonnement> getAbonnements() {
        return abonnements;
    }

    // ---- UTILISATEURS ----

    @Override
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        utilisateur.setIdUser("U" + String.format("%03d", utilisateurs.size() + 1));
        utilisateurs.add(utilisateur);
    }

    @Override
    public List<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    @Override
    public Utilisateur getUtilisateurById(String id) {
        return utilisateurs.stream()
                .filter(u -> u.getIdUser().equals(id))
                .findFirst().orElse(null);
    }

    @Override
    public Utilisateur authentifier(String nomUser, String motDePasse) {
        return utilisateurs.stream()
                .filter(u -> u.getNomUser().equals(nomUser) &&
                        u.getMotDePasse().equals(motDePasse))
                .findFirst().orElse(null);
    }



    @Override
    public Tarif getTarifByType(String typeVehicule) {
        return tarifs.get(typeVehicule);
    }



    @Override
    public Parking getParkingPrincipal() {
        return parking;
    }

    @Override
    public List<Etage> getEtages() {
        return parking.getEtages();
    }
}