package com.parking.controller;

import com.parking.dao.ParkingDAOImpl;
import com.parking.metier.IParkingMetier;
import com.parking.metier.ParkingMetierImpl;
import com.parking.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/utilisateur")
public class UtilisateurServlet extends HttpServlet {

    private IParkingMetier metier;

    @Override
    public void init() {
        metier = new ParkingMetierImpl(new ParkingDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setAttribute("utilisateurs", metier.getUtilisateurs());
        req.getRequestDispatcher("/vues/utilisateur.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String nom  = req.getParameter("nomUser");
        String pass = req.getParameter("motDePasse");
        String role = req.getParameter("role");

        if (nom == null || nom.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
            req.setAttribute("erreur", "Nom et mot de passe obligatoires.");
        } else {
            Utilisateur u = new Utilisateur(null, nom, role, pass);
            metier.ajouterUtilisateur(u);
            req.setAttribute("success", "Utilisateur ajouté : " + nom);
        }

        req.setAttribute("utilisateurs", metier.getUtilisateurs());
        req.getRequestDispatcher("/vues/utilisateur.jsp").forward(req, res);
    }
}