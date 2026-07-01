package com.agence_voyage.dao.implementation;

import com.agence_voyage.dao.interfaces.IReservationDAO;
import com.agence_voyage.model.Reservation;
import com.agence_voyage.model.Vol;
import com.agence_voyage.model.Passager;
import com.agence_voyage.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO implements IReservationDAO {

    public boolean ajouter(Reservation r) {
        String sql = "INSERT INTO reservation(vol_id, passager_id, numero_siege, date_reservation, confirmee) VALUES (?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, r.getVol().getId());
            ps.setInt(2, r.getPassager().getId());
            ps.setString(3, r.getNumeroSiege());
            ps.setTimestamp(4, Timestamp.valueOf(r.getDateReservation()));
            ps.setBoolean(5, r.isEstConfirmee());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean supprimer(int id) {
        String sql = "DELETE FROM reservation WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean modifier(Reservation r) {
        String sql = "UPDATE reservation SET confirmee=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBoolean(1, r.isEstConfirmee());
            ps.setInt(2, r.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

  
    public List<Reservation> afficherToutes() {
        List<Reservation> list = new ArrayList<>();

        String sql = """
                SELECT 
                    r.*,
                    v.numero_vol, v.compagnie, 
                    v.aeroport_depart, v.aeroport_arrivee,
                    p.nom, p.prenom, p.email
                FROM reservation r
                JOIN vol v ON r.vol_id = v.id
                JOIN passager p ON r.passager_id = p.id
                """;

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                //  Vol complet
                Vol v = new Vol();
                v.setId(rs.getInt("vol_id"));
                v.setNumeroVol(rs.getString("numero_vol"));
                v.setCompagnie(rs.getString("compagnie"));
                v.setAeroportDepart(rs.getString("aeroport_depart"));
                v.setAeroportArrivee(rs.getString("aeroport_arrivee"));

                
                Passager p = new Passager();
                p.setId(rs.getInt("passager_id"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));
                p.setEmail(rs.getString("email"));

             
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setVol(v);
                r.setPassager(p);
                r.setNumeroSiege(rs.getString("numero_siege"));
                r.setDateReservation(rs.getTimestamp("date_reservation").toLocalDateTime());
                r.setEstConfirmee(rs.getBoolean("confirmee"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Reservation trouverParId(int id) {
        String sql = """
                SELECT 
                    r.*,
                    v.numero_vol, v.compagnie,
                    p.nom, p.prenom
                FROM reservation r
                JOIN vol v ON r.vol_id = v.id
                JOIN passager p ON r.passager_id = p.id
                WHERE r.id = ?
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

                Passager p = new Passager();
                p.setId(rs.getInt("passager_id"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));

                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setVol(v);
                r.setPassager(p);
                r.setNumeroSiege(rs.getString("numero_siege"));
                r.setDateReservation(rs.getTimestamp("date_reservation").toLocalDateTime());
                r.setEstConfirmee(rs.getBoolean("confirmee"));

                return r;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public int nombreReservations() {
        String sql = "SELECT COUNT(*) FROM reservation";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public List<Reservation> rechercher(String key) {
        List<Reservation> list = new ArrayList<>();

        if (key == null || key.trim().isEmpty()) {
            return afficherToutes();
        }

        String sql = """
                SELECT 
                    r.*,
                    v.numero_vol, v.compagnie,
                    p.nom, p.prenom, p.email
                FROM reservation r
                JOIN vol v ON r.vol_id = v.id
                JOIN passager p ON r.passager_id = p.id
                WHERE 
                    v.numero_vol ILIKE ? OR
                    v.compagnie ILIKE ? OR
                    p.nom ILIKE ? OR
                    p.prenom ILIKE ? OR
                    p.email ILIKE ? OR
                    r.numero_siege ILIKE ?
                """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String pattern = "%" + key + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ps.setString(4, pattern);
            ps.setString(5, pattern);
            ps.setString(6, pattern);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Vol v = new Vol();
                v.setId(rs.getInt("vol_id"));
                v.setNumeroVol(rs.getString("numero_vol"));
                v.setCompagnie(rs.getString("compagnie"));

                Passager p = new Passager();
                p.setId(rs.getInt("passager_id"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));
                p.setEmail(rs.getString("email"));

                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setVol(v);
                r.setPassager(p);
                r.setNumeroSiege(rs.getString("numero_siege"));
                r.setDateReservation(rs.getTimestamp("date_reservation").toLocalDateTime());
                r.setEstConfirmee(rs.getBoolean("confirmee"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}