package com.agence_voyage.model;


import java.time.LocalDateTime;

public class Reservation {

    private int id;
    private Vol vol;
    private Passager passager;
    private String numeroSiege;
    private LocalDateTime dateReservation = LocalDateTime.now();
    private boolean estConfirmee;

    public boolean estValide() {

        return vol != null
                && passager != null
                && numeroSiege != null
                && !numeroSiege.isEmpty();
    }

    public void confirmer() {
        this.estConfirmee = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Vol getVol() { return vol; }
    public void setVol(Vol vol) { this.vol = vol; }

    public Passager getPassager() { return passager; }
    public void setPassager(Passager passager) { this.passager = passager; }

    public String getNumeroSiege() { return numeroSiege; }
    public void setNumeroSiege(String numeroSiege) { this.numeroSiege = numeroSiege; }

    public LocalDateTime getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDateTime dateReservation) { this.dateReservation = dateReservation; }

    public boolean isEstConfirmee() { return estConfirmee; }
    public void setEstConfirmee(boolean estConfirmee) { this.estConfirmee = estConfirmee; }
}