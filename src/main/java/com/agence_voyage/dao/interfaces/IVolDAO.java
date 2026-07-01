package com.agence_voyage.dao.interfaces;


import com.agence_voyage.model.Vol;
import java.util.List;

public interface IVolDAO {

    boolean ajouter(Vol v);

    boolean supprimer(int id);

    boolean modifier(Vol v);

    List<Vol> afficherTous();

    boolean existeNumero(String numero);

    int nombreVols();

    List<Vol> rechercher(String key);
}
