package com.agence_voyage.dao.implementation;



import com.agence_voyage.dao.interfaces.IVolDAO;
import com.agence_voyage.model.Vol;
import com.agence_voyage.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class VolDAO implements IVolDAO {

    public boolean ajouter(Vol v) {

        String sql = "INSERT INTO vol(numero_vol, compagnie, aeroport_depart, aeroport_arrivee, date_depart, date_arrivee, nombre_places, prix, ouvert) VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, v.getNumeroVol());
            ps.setString(2, v.getCompagnie());
            ps.setString(3, v.getAeroportDepart());
            ps.setString(4, v.getAeroportArrivee());
            ps.setTimestamp(5, Timestamp.valueOf(v.getDateDepart()));
            ps.setTimestamp(6, Timestamp.valueOf(v.getDateArrivee()));
            ps.setInt(7, v.getNombrePlaces());
            ps.setDouble(8, v.getPrix());
            ps.setBoolean(9, v.isOuvert());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean supprimer(int id) {

        String sql = "DELETE FROM vol WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean modifier(Vol v) {

        String sql = "UPDATE vol SET numero_vol=?, compagnie=?, aeroport_depart=?, aeroport_arrivee=?, date_depart=?, date_arrivee=?, nombre_places=?, prix=?, ouvert=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, v.getNumeroVol());
            ps.setString(2, v.getCompagnie());
            ps.setString(3, v.getAeroportDepart());
            ps.setString(4, v.getAeroportArrivee());
            ps.setTimestamp(5, Timestamp.valueOf(v.getDateDepart()));
            ps.setTimestamp(6, Timestamp.valueOf(v.getDateArrivee()));
            ps.setInt(7, v.getNombrePlaces());
            ps.setDouble(8, v.getPrix());
            ps.setBoolean(9, v.isOuvert());
            ps.setInt(10, v.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Vol> afficherTous() {

        List<Vol> list = new ArrayList<>();

        String sql = "SELECT * FROM vol";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Vol v = new Vol();

                v.setId(rs.getInt("id"));
                v.setNumeroVol(rs.getString("numero_vol"));
                v.setCompagnie(rs.getString("compagnie"));
                v.setAeroportDepart(rs.getString("aeroport_depart"));
                v.setAeroportArrivee(rs.getString("aeroport_arrivee"));
                v.setDateDepart(rs.getTimestamp("date_depart").toLocalDateTime());
                v.setDateArrivee(rs.getTimestamp("date_arrivee").toLocalDateTime());
                v.setNombrePlaces(rs.getInt("nombre_places"));
                v.setPrix(rs.getDouble("prix"));
                v.setOuvert(rs.getBoolean("ouvert"));

                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean existeNumero(String num) {

        String sql = "SELECT 1 FROM vol WHERE numero_vol=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, num);   // Seulement un "1" est chargé en mémoire => Moins de données à transférer = plus rapide

            ResultSet rs = ps.executeQuery();

            return rs.next();  // On veut juste savoir si la ligne EXISTE et non utilisé les valeurs retournées

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public int nombreVols() {

        String sql = "SELECT COUNT(*) FROM vol";

        try (Connection c = DBConnection.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            if (rs.next())
                return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    

     /*  String sql = "SELECT COUNT(*) FROM vol";
     
             1. Exécute la requête
            ResultSet rs = st.executeQuery(sql);
                ↑ rs contient le RÉSULTAT de la requête
     
             2. rs est un tableau avec 1 ligne et 1 colonne
                rs = [ [ 42 ] ]  ← C'est un ResultSet, pas un int !
     
             3. On doit "naviguer" dans le ResultSet
                 rs.next();     ← Va à la première ligne
     
             4. On récupère la valeur de la colonne 1
                  int count = rs.getInt(1);  // 42 
     */




     public List<Vol> rechercher(String key) {
         List<Vol> list = new ArrayList<>();

         if (key == null || key.trim().isEmpty()) {
             return afficherTous();
         }

         String sql = """
                 SELECT * FROM vol
                 WHERE
                     numero_vol ILIKE ? OR
                     compagnie ILIKE ? OR
                     aeroport_depart ILIKE ? OR
                     aeroport_arrivee ILIKE ?
                 """;

         try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {

             String pattern = "%" + key + "%";
             ps.setString(1, pattern);
             ps.setString(2, pattern);
             ps.setString(3, pattern);
             ps.setString(4, pattern);

             ResultSet rs = ps.executeQuery();

             while (rs.next()) {
                 Vol v = new Vol();

                 
                 v.setId(rs.getInt("id")); 
                 v.setNumeroVol(rs.getString("numero_vol"));
                 v.setCompagnie(rs.getString("compagnie"));
                 v.setAeroportDepart(rs.getString("aeroport_depart"));
                 v.setAeroportArrivee(rs.getString("aeroport_arrivee"));
                 v.setDateDepart(
                         rs.getTimestamp("date_depart") != null ? rs.getTimestamp("date_depart").toLocalDateTime()
                                 : null);
                 v.setDateArrivee(
                         rs.getTimestamp("date_arrivee") != null ? rs.getTimestamp("date_arrivee").toLocalDateTime()
                                 : null);
                 v.setNombrePlaces(rs.getInt("nombre_places"));
                 v.setPrix(rs.getDouble("prix"));
                 v.setOuvert(rs.getBoolean("ouvert"));

                 list.add(v);
             }

         } catch (Exception e) {
             e.printStackTrace();
         }

         return list;
     }

    
}
