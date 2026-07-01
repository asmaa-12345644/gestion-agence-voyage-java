package com.agence_voyage.service;



import com.agence_voyage.dao.interfaces.IVolDAO;
import com.agence_voyage.model.Vol;

import java.util.List;

public class VolService {

    private IVolDAO dao;

    public VolService(IVolDAO dao) {
        this.dao = dao;
    }

    public boolean ajouterVol(Vol v) {

        if (v == null) return false;
        if (!v.estValide()) return false;
        if (dao.existeNumero(v.getNumeroVol())) return false;

        return dao.ajouter(v);
    }

    public boolean modifierVol(Vol v) {

        if (v == null || v.getId() <= 0) return false;

        return dao.modifier(v);
    }

    public boolean supprimerVol(int id) {

        if (id <= 0) return false;

        return dao.supprimer(id);
    }

    public List<Vol> afficherTous() {
        return dao.afficherTous();
    }

    public List<Vol> rechercher(String key) {
        System.out.println("🔍 Recherche de vols avec : " + key);
        List<Vol> resultats = dao.rechercher(key);

        // afficher les IDs trouvés
        for (Vol v : resultats) {
            System.out.println("   Vol trouvé : ID=" + v.getId() +
                    ", Numéro=" + v.getNumeroVol());
        }

        return resultats;
    }


    public int statistiques() {
        return dao.nombreVols();
    }
}
