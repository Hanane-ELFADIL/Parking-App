package com.parking.controller;

import com.parking.dao.ParkingDAOImpl;
import com.parking.metier.IParkingMetier;
import com.parking.metier.ParkingMetierImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/abonnement")
public class AbonnementServlet extends HttpServlet {

    private IParkingMetier metier;

    @Override
    public void init() {
        metier = new ParkingMetierImpl(new ParkingDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setAttribute("abonnements",  metier.getAbonnements());
        req.setAttribute("utilisateurs", metier.getUtilisateurs());
        req.getRequestDispatcher("/vues/abonnement.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String userId  = req.getParameter("userId");
        String immat   = req.getParameter("immatriculation");
        String sDebut  = req.getParameter("dateDebut");
        String sFin    = req.getParameter("dateFin");
        String sMontant= req.getParameter("montant");

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dateDebut = sdf.parse(sDebut);
            Date dateFin   = sdf.parse(sFin);
            double montant = Double.parseDouble(sMontant);

            boolean ok = metier.creerAbonnement(userId, immat, dateDebut, dateFin, montant);
            if (ok) {
                req.setAttribute("success", "Abonnement créé avec succès !");
            } else {
                req.setAttribute("erreur", "Utilisateur introuvable.");
            }
        } catch (Exception e) {
            req.setAttribute("erreur", "Erreur : " + e.getMessage());
        }

        req.setAttribute("abonnements",  metier.getAbonnements());
        req.setAttribute("utilisateurs", metier.getUtilisateurs());
        req.getRequestDispatcher("/vues/abonnement.jsp").forward(req, res);
    }
}