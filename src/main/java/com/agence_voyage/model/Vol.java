package com.agence_voyage.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Vol {

    private int id;
    private String numeroVol;
    private String compagnie;
    private String aeroportDepart;
    private String aeroportArrivee;
    private LocalDateTime dateDepart;
    private LocalDateTime dateArrivee;
    private int nombrePlaces;
    private double prix;
    private boolean ouvert;

    private List<Escale> escales = new ArrayList<>();

    public boolean estValide() {

        return numeroVol != null && !numeroVol.isEmpty()
                && dateDepart != null
                && dateArrivee != null
                && dateArrivee.isAfter(dateDepart)
                && nombrePlaces > 0;
    }

    public long getDuree() {
        return Duration.between(dateDepart, dateArrivee).toMinutes();
    }

    public int getPlacesLibres(int reservationsCount) {
        return nombrePlaces - reservationsCount;
    }

    public void ajouterEscale(Escale e) {
        escales.add(e);
    }

    public void supprimerEscale(Escale e) {
        escales.remove(e);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumeroVol() { return numeroVol; }
    public void setNumeroVol(String numeroVol) { this.numeroVol = numeroVol; }

    public String getCompagnie() { return compagnie; }
    public void setCompagnie(String compagnie) { this.compagnie = compagnie; }

    public String getAeroportDepart() { return aeroportDepart; }
    public void setAeroportDepart(String aeroportDepart) { this.aeroportDepart = aeroportDepart; }

    public String getAeroportArrivee() { return aeroportArrivee; }
    public void setAeroportArrivee(String aeroportArrivee) { this.aeroportArrivee = aeroportArrivee; }

    public LocalDateTime getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDateTime dateDepart) { this.dateDepart = dateDepart; }

    public LocalDateTime getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(LocalDateTime dateArrivee) { this.dateArrivee = dateArrivee; }

    public int getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(int nombrePlaces) { this.nombrePlaces = nombrePlaces; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public boolean isOuvert() { return ouvert; }
    public void setOuvert(boolean ouvert) { this.ouvert = ouvert; }

    public List<Escale> getEscales() { return escales; }
}
