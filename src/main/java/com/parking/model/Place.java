package com.parking.model;

public class Place {
    private String id;
    private int num;
    private boolean disponible;
    private String typeVehicule; // "voiture" ou "camion"

    public Place() {}

    public Place(String id, int num, boolean disponible, String typeVehicule) {
        this.id = id;
        this.num = num;
        this.disponible = disponible;
        this.typeVehicule = typeVehicule;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getNum() { return num; }
    public void setNum(int num) { this.num = num; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public String getTypeVehicule() { return typeVehicule; }
    public void setTypeVehicule(String typeVehicule) { this.typeVehicule = typeVehicule; }
}