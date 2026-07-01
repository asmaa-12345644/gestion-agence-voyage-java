package com.agence_voyage.dao.implementation;



import com.agence_voyage.dao.interfaces.IPassagerDAO;
import com.agence_voyage.model.Passager;
import com.agence_voyage.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassagerDAO implements IPassagerDAO {

    public boolean ajouter(Passager p) {

        String sql = "INSERT INTO passager(nom, prenom, date_naissance, telephone, email, passeport, nationalite) VALUES (?,?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());
            ps.setDate(3, Date.valueOf(p.getDateNaissance()));
            ps.setString(4, p.getTelephone());
            ps.setString(5, p.getEmail());
            ps.setString(6, p.getPasseport());
            ps.setString(7, p.getNationalite());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean supprimer(int id) {

        String sql = "DELETE FROM passager WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean modifier(Passager p) {

        String sql = "UPDATE passager SET nom=?, prenom=?, date_naissance=?, telephone=?, email=?, passeport=?, nationalite=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());
            ps.setDate(3, Date.valueOf(p.getDateNaissance()));
            ps.setString(4, p.getTelephone());
            ps.setString(5, p.getEmail());
            ps.setString(6, p.getPasseport());
            ps.setString(7, p.getNationalite());
            ps.setInt(8, p.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Passager> afficherTous() {

        List<Passager> list = new ArrayList<>();

        String sql = "SELECT * FROM passager";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Passager p = new Passager();

                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));
                p.setDateNaissance(rs.getDate("date_naissance").toLocalDate());
                p.setTelephone(rs.getString("telephone"));
                p.setEmail(rs.getString("email"));
                p.setPasseport(rs.getString("passeport"));
                p.setNationalite(rs.getString("nationalite"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean existeEmail(String email) {

        String sql = "SELECT 1 FROM passager WHERE email=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existePasseport(String p) {

        String sql = "SELECT 1 FROM passager WHERE passeport=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public int nombrePassagers() {

        String sql = "SELECT COUNT(*) FROM passager";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public List<Passager> rechercher(String key) {
        List<Passager> list = new ArrayList<>();

        if (key == null || key.trim().isEmpty()) {
            return afficherTous();
        }

        String sql = """
                SELECT * FROM passager
                WHERE
                    nom ILIKE ? OR
                    prenom ILIKE ? OR
                    email ILIKE ? OR
                    telephone ILIKE ? OR
                    passeport ILIKE ?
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
                Passager p = new Passager();

                //  Remplir l'ID 
                p.setId(rs.getInt("id"));

                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));
                p.setDateNaissance(
                        rs.getDate("date_naissance") != null ? rs.getDate("date_naissance").toLocalDate() : null);
                p.setEmail(rs.getString("email"));
                p.setTelephone(rs.getString("telephone"));
                p.setPasseport(rs.getString("passeport"));
                p.setNationalite(rs.getString("nationalite"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}