package com.agence_voyage.dao.interfaces;

import com.agence_voyage.model.Passager;
import java.util.List;

public interface IPassagerDAO {

    boolean ajouter(Passager p);

    boolean supprimer(int id);

    boolean modifier(Passager p);

    List<Passager> afficherTous();

    boolean existeEmail(String email);

    boolean existePasseport(String passeport);

    int nombrePassagers();

    List<Passager> rechercher(String key);
}
