package com.agence_voyage.service;

import com.agence_voyage.dao.interfaces.IReservationDAO;
import com.agence_voyage.model.Reservation;

import java.util.List;


/*(logique métier)
        validation
        règles métier
         ex: réservation valide ou non 
        sinon  L'UI doit gérer TOUTES les validations !*/
public class ReservationService {

    private IReservationDAO dao;

    public ReservationService(IReservationDAO dao) {
        this.dao = dao;
    }

    public boolean effectuerReservation(Reservation r) {

        if (r == null) return false;
        if (!r.estValide()) return false;

        return dao.ajouter(r);
    }

    public boolean confirmerReservation(int id) {

        Reservation r = dao.trouverParId(id);

        if (r == null) return false;

        r.confirmer();

        return dao.modifier(r);
    }

    public boolean annulerReservation(int id) {

        if (id <= 0) return false;

        return dao.supprimer(id);
    }

    public List<Reservation> afficherToutes() {
        return dao.afficherToutes();
    }

    public List<Reservation> rechercher(String key) {
        return dao.rechercher(key);
    }

    public int statistiques() {
        return dao.nombreReservations();
    }
}