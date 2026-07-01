package com.agence_voyage.service;


import com.agence_voyage.dao.interfaces.IEscaleDAO;
import com.agence_voyage.model.Escale;

import java.util.List;

public class EscaleService {

    private IEscaleDAO dao;

    public EscaleService(IEscaleDAO dao) {
        this.dao = dao;
    }

    public boolean ajouterEscale(Escale e) {

        if (e == null) return false;
        if (!e.estCoherent()) return false;

        return dao.ajouter(e);
    }

    public boolean modifierEscale(Escale e) {

        if (e == null || e.getId() <= 0) return false;

        return dao.modifier(e);
    }

    public boolean supprimerEscale(int id) {

        if (id <= 0) return false;

        return dao.supprimer(id);
    }

    public List<Escale> afficherToutes() {
        return dao.afficherToutes();
    }

    public List<Escale> rechercher(String key) {
        return dao.rechercher(key);
    }

    public int statistiques() {
        return dao.nombreEscales();
    }
}