package com.parking.controller;

import com.parking.dao.ParkingDAOImpl;
import com.parking.metier.IParkingMetier;
import com.parking.metier.ParkingMetierImpl;
import com.parking.model.Ticket;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/sortie")
public class SortieServlet extends HttpServlet {

    private IParkingMetier metier;

    @Override
    public void init() {
        metier = new ParkingMetierImpl(new ParkingDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setAttribute("historique", metier.getHistorique());
        req.getRequestDispatcher("/vues/sortie.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String immat = req.getParameter("immatriculation");

        if (immat == null || immat.trim().isEmpty()) {
            req.setAttribute("erreur", "Veuillez saisir une immatriculation.");
            req.setAttribute("historique", metier.getHistorique());
            req.getRequestDispatcher("/vues/sortie.jsp").forward(req, res);
            return;
        }

        try {
            Ticket ticket = metier.enregistrerSortie(immat);
            req.setAttribute("ticket",  ticket);
            req.setAttribute("success", "Sortie enregistrée — Montant : " + ticket.getMontant() + " MAD");
        } catch (Exception e) {
            req.setAttribute("erreur", e.getMessage());
        }

        req.setAttribute("historique", metier.getHistorique());
        req.getRequestDispatcher("/vues/sortie.jsp").forward(req, res);
    }
}