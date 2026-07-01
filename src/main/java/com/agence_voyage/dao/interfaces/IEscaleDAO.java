package com.agence_voyage.dao.interfaces;

import com.agence_voyage.model.Escale;
import java.util.List;

public interface IEscaleDAO {

    boolean ajouter(Escale e);

    boolean supprimer(int id);

    boolean modifier(Escale e);

    List<Escale> afficherToutes();

    int nombreEscales();

    List<Escale> rechercher(String key);
}
