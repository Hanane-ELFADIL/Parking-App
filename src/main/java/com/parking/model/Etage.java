package com.parking.model;

import java.util.ArrayList;
import java.util.List;

public class Etage {
    private String id;
    private int num;
    private int placesLibres;
    private List<Place> places;

    public Etage() { this.places = new ArrayList<>(); }

    public Etage(String id, int num) {
        this.id = id;
        this.num = num;
        this.places = new ArrayList<>();
        this.placesLibres = 0;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getNum() { return num; }
    public void setNum(int num) { this.num = num; }

    public int getPlacesLibres() { return placesLibres; }
    public void setPlacesLibres(int placesLibres) { this.placesLibres = placesLibres; }

    public List<Place> getPlaces() { return places; }
    public void setPlaces(List<Place> places) {
        this.places = places;
        this.placesLibres = (int) places.stream().filter(Place::isDisponible).count();
    }

    public void addPlace(Place place) {
        this.places.add(place);
        if (place.isDisponible()) this.placesLibres++;
    }
}