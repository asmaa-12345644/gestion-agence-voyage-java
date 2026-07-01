package com.agence_voyage.dao.interfaces;


import com.agence_voyage.model.Reservation;
import java.util.List;

public interface IReservationDAO {

    boolean ajouter(Reservation r);

    boolean supprimer(int id);

    boolean modifier(Reservation r);

    List<Reservation> afficherToutes();

    Reservation trouverParId(int id);

    int nombreReservations();

    List<Reservation> rechercher(String key);
}