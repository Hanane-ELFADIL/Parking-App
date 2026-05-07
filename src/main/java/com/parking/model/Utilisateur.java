package com.parking.model;

public class Utilisateur {
    private String idUser;
    private String nomUser;
    private String role;
    private String motDePasse;

    public Utilisateur() {}

    public Utilisateur(String idUser, String nomUser, String role, String motDePasse) {
        this.idUser = idUser;
        this.nomUser = nomUser;
        this.role = role;
        this.motDePasse = motDePasse;
    }

    public String getIdUser() { return idUser; }
    public void setIdUser(String idUser) { this.idUser = idUser; }

    public String getNomUser() { return nomUser; }
    public void setNomUser(String nomUser) { this.nomUser = nomUser; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
}