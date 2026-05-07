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

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private IParkingMetier metier;

    @Override
    public void init() {
        metier = new ParkingMetierImpl(new ParkingDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("parking",      metier.getParkingPrincipal());
        req.setAttribute("ticketsActifs", metier.getTicketsActifs());
        req.setAttribute("historique",   metier.getHistorique());

        req.getRequestDispatcher("/vues/dashboard.jsp").forward(req, res);
    }
}