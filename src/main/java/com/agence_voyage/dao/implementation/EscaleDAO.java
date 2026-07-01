package com.agence_voyage.dao.implementation;

import com.agence_voyage.dao.interfaces.IEscaleDAO;
import com.agence_voyage.model.Escale;
import com.agence_voyage.model.Vol;
import com.agence_voyage.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EscaleDAO implements IEscaleDAO {

    public boolean ajouter(Escale e) {
        String sql = "INSERT INTO escale(vol_id, aeroport, heure_depart, heure_arrivee) VALUES (?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, e.getVol().getId());
            ps.setString(2, e.getAeroport());
            ps.setTimestamp(3, Timestamp.valueOf(e.getHeureDepart()));
            ps.setTimestamp(4, Timestamp.valueOf(e.getHeureArrivee()));

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public boolean supprimer(int id) {
        String sql = "DELETE FROM escale WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public boolean modifier(Escale e) {
        String sql = "UPDATE escale SET aeroport=?, heure_depart=?, heure_arrivee=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, e.getAeroport());
            ps.setTimestamp(2, Timestamp.valueOf(e.getHeureDepart()));
            ps.setTimestamp(3, Timestamp.valueOf(e.getHeureArrivee()));
            ps.setInt(4, e.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }


    public List<Escale> afficherToutes() {
        List<Escale> list = new ArrayList<>();

        String sql = """
                SELECT 
                    e.*, 
                    v.numero_vol, 
                    v.compagnie,
                    v.aeroport_depart,
                    v.aeroport_arrivee
                FROM escale e
                JOIN vol v ON e.vol_id = v.id
                """;

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                // Vol COMPLET
                Vol v = new Vol();
                v.setId(rs.getInt("vol_id"));
                v.setNumeroVol(rs.getString("numero_vol"));
                v.setCompagnie(rs.getString("compagnie"));
                v.setAeroportDepart(rs.getString("aeroport_depart"));
                v.setAeroportArrivee(rs.getString("aeroport_arrivee"));

                Escale e = new Escale();
                e.setId(rs.getInt("id"));
                e.setVol(v);
                e.setAeroport(rs.getString("aeroport"));
                e.setHeureDepart(rs.getTimestamp("heure_depart") != null ? 
                                 rs.getTimestamp("heure_depart").toLocalDateTime() : null);
                e.setHeureArrivee(rs.getTimestamp("heure_arrivee") != null ? 
                                  rs.getTimestamp("heure_arrivee").toLocalDateTime() : null);

                list.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    public Escale trouverParId(int id) {
        String sql = """
                SELECT 
                    e.*, 
                    v.numero_vol, 
                    v.compagnie
                FROM escale e
                JOIN vol v ON e.vol_id = v.id
                WHERE e.id = ?
                """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Vol v = new Vol();
                v.setId(rs.getInt("vol_id"));
                v.setNumeroVol(rs.getString("numero_vol"));
                v.setCompagnie(rs.getString("compagnie"));

                Escale e = new Escale();
                e.setId(rs.getInt("id"));
                e.setVol(v);
                e.setAeroport(rs.getString("aeroport"));
                e.setHeureDepart(rs.getTimestamp("heure_depart").toLocalDateTime());
                e.setHeureArrivee(rs.getTimestamp("heure_arrivee").toLocalDateTime());

                return e;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return null;
    }

    public int nombreEscales() {
        String sql = "SELECT COUNT(*) FROM escale";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return 0;
    }

    public List<Escale> rechercher(String key) {
        List<Escale> list = new ArrayList<>();

        if (key == null || key.trim().isEmpty()) {
            return afficherToutes();
        }

        String sql = """
                SELECT 
                    e.*, 
                    v.numero_vol, 
                    v.compagnie,
                    v.aeroport_depart,
                    v.aeroport_arrivee
                FROM escale e
                JOIN vol v ON e.vol_id = v.id
                WHERE 
                    v.numero_vol ILIKE ? OR
                    v.compagnie ILIKE ? OR
                    e.aeroport ILIKE ? OR
                    CAST(e.heure_depart AS TEXT) ILIKE ? OR
                    CAST(e.heure_arrivee AS TEXT) ILIKE ?
                """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String pattern = "%" + key + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ps.setString(4, pattern);
            ps.setString(5, pattern);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Vol v = new Vol();
                v.setId(rs.getInt("vol_id"));
                v.setNumeroVol(rs.getString("numero_vol"));
                v.setCompagnie(rs.getString("compagnie"));
                v.setAeroportDepart(rs.getString("aeroport_depart"));
                v.setAeroportArrivee(rs.getString("aeroport_arrivee"));

                Escale e = new Escale();
                e.setId(rs.getInt("id"));
                e.setVol(v);
                e.setAeroport(rs.getString("aeroport"));
                e.setHeureDepart(rs.getTimestamp("heure_depart") != null ? 
                                 rs.getTimestamp("heure_depart").toLocalDateTime() : null);
                e.setHeureArrivee(rs.getTimestamp("heure_arrivee") != null ? 
                                  rs.getTimestamp("heure_arrivee").toLocalDateTime() : null);

                list.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }
}