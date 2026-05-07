package com.parking.controller;

import com.parking.dao.ParkingDAOImpl;
import com.parking.metier.IParkingMetier;
import com.parking.metier.ParkingMetierImpl;
import com.parking.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/entree")
public class EntreeServlet extends HttpServlet {

    private IParkingMetier metier;

    @Override
    public void init() {
        metier = new ParkingMetierImpl(new ParkingDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setAttribute("utilisateurs", metier.getUtilisateurs());
        req.getRequestDispatcher("/vues/entree.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String immat  = req.getParameter("immatriculation");
        String marque = req.getParameter("marque");
        String type   = req.getParameter("type");

        // Validation
        if (immat == null || immat.trim().isEmpty()) {
            req.setAttribute("erreur", "L'immatriculation est obligatoire.");
            req.setAttribute("utilisateurs", metier.getUtilisateurs());
            req.getRequestDispatcher("/vues/entree.jsp").forward(req, res);
            return;
        }

        try {
            Vehicule vehicule;
            if ("camion".equals(type)) {
                double longueur = Double.parseDouble(req.getParameter("longueur"));
                vehicule = new Camion(null, immat, marque, longueur);
            } else {
                int portes = Integer.parseInt(req.getParameter("nbrPortes"));
                vehicule = new Voiture(null, immat, marque, portes);
            }

            Ticket ticket = metier.enregistrerEntree(vehicule);
            req.setAttribute("ticket",  ticket);
            req.setAttribute("success", "Entrée enregistrée — Place : " + ticket.getPlace().getId());
            req.getRequestDispatcher("/vues/entree.jsp").forward(req, res);

        } catch (Exception e) {
            req.setAttribute("erreur", e.getMessage());
            req.setAttribute("utilisateurs", metier.getUtilisateurs());
            req.getRequestDispatcher("/vues/entree.jsp").forward(req, res);
        }
    }
}