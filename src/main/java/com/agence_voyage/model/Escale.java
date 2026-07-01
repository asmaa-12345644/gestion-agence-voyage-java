package com.agence_voyage.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Escale {

    private int id;
    private Vol vol;
    private String aeroport;
    private LocalDateTime heureDepart;
    private LocalDateTime heureArrivee;

    public boolean estCoherent() {

        return aeroport != null && !aeroport.isEmpty()
                && heureDepart != null
                && heureArrivee != null
                && heureArrivee.isAfter(heureDepart);
    }

    public long getDuree() {
        return Duration.between(heureDepart, heureArrivee).toMinutes();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Vol getVol() { return vol; }
    public void setVol(Vol vol) { this.vol = vol; }

    public String getAeroport() { return aeroport; }
    public void setAeroport(String aeroport) { this.aeroport = aeroport; }

    public LocalDateTime getHeureDepart() { return heureDepart; }
    public void setHeureDepart(LocalDateTime heureDepart) { this.heureDepart = heureDepart; }

    public LocalDateTime getHeureArrivee() { return heureArrivee; }
    public void setHeureArrivee(LocalDateTime heureArrivee) { this.heureArrivee = heureArrivee; }
}