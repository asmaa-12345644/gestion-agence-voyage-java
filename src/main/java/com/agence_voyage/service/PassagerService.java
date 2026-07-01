package com.agence_voyage.service;


import com.agence_voyage.dao.interfaces.IPassagerDAO;
import com.agence_voyage.model.Passager;

import java.util.List;

public class PassagerService {

    private IPassagerDAO dao;

    public PassagerService(IPassagerDAO dao) {
        this.dao = dao;
    }

    public boolean ajouterPassager(Passager p) {

        if (p == null) return false;
        if (!p.estValide()) return false;

        if (dao.existeEmail(p.getEmail())) return false;
        if (dao.existePasseport(p.getPasseport())) return false;

        return dao.ajouter(p);
    }

    public boolean modifierPassager(Passager p) {

        if (p == null || p.getId() <= 0) return false;

        return dao.modifier(p);
    }

    public boolean supprimerPassager(int id) {

        if (id <= 0) return false;

        return dao.supprimer(id);
    }

    public List<Passager> afficherTous() {
        return dao.afficherTous();
    }

    public List<Passager> rechercher(String key) {
        return dao.rechercher(key);
    }

    public int statistiques() {
        return dao.nombrePassagers();
    }
}
