package com.agence_voyage.ui;

import com.agence_voyage.app.AppContext;
import com.agence_voyage.model.Passager;
import com.agence_voyage.util.FormUtils;
import com.agence_voyage.util.PlaceholderUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class GestionPassagerFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;

    private JTextField txtNom = new JTextField();
    private JTextField txtPrenom = new JTextField();
    private JTextField txtDate = new JTextField();
    private JTextField txtTel = new JTextField();
    private JTextField txtEmail = new JTextField();
    private JTextField txtPasseport = new JTextField();
    private JTextField txtNat = new JTextField();

    private static final String PH_NOM = "Ex: Martin";
    private static final String PH_PRENOM = "Ex: Jean";
    private static final String PH_DATE = "yyyy-MM-dd";
    private static final String PH_TEL = "Ex: 0612345678";
    private static final String PH_EMAIL = "Ex: email@domaine.com";
    private static final String PH_PASSEPORT = "Ex: AB123456";
    private static final String PH_NAT = "Ex: Française";

    private Object[][] fieldsWithPlaceholders;

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public GestionPassagerFrame() {
        setTitle("Passagers");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initTable();
        initForm();
        load();
    }

    private void initTable() {
        model = new DefaultTableModel(new String[]{
                "ID", "Nom", "Prenom", "Email"
        }, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void initForm() {
        JPanel p = new JPanel(new GridLayout(8, 2));

        JButton add = new JButton("Add");
        JButton del = new JButton("Delete");

        
        PlaceholderUtils.setPlaceholder(txtNom, PH_NOM);
        PlaceholderUtils.setPlaceholder(txtPrenom, PH_PRENOM);
        PlaceholderUtils.setPlaceholder(txtDate, PH_DATE);
        PlaceholderUtils.setPlaceholder(txtTel, PH_TEL);
        PlaceholderUtils.setPlaceholder(txtEmail, PH_EMAIL);
        PlaceholderUtils.setPlaceholder(txtPasseport, PH_PASSEPORT);
        PlaceholderUtils.setPlaceholder(txtNat, PH_NAT);

        fieldsWithPlaceholders = new Object[][]{
            {txtNom, PH_NOM},
            {txtPrenom, PH_PRENOM},
            {txtDate, PH_DATE},
            {txtTel, PH_TEL},
            {txtEmail, PH_EMAIL},
            {txtPasseport, PH_PASSEPORT},
            {txtNat, PH_NAT}
        };

        p.add(new JLabel("Nom")); p.add(txtNom);
        p.add(new JLabel("Prenom")); p.add(txtPrenom);
        p.add(new JLabel("Date Naissance (yyyy-MM-dd)")); p.add(txtDate);
        p.add(new JLabel("Tel")); p.add(txtTel);
        p.add(new JLabel("Email")); p.add(txtEmail);
        p.add(new JLabel("Passeport")); p.add(txtPasseport);
        p.add(new JLabel("Nationalite")); p.add(txtNat);

        p.add(add); p.add(del);
        add(p, BorderLayout.WEST);

        add.addActionListener(e -> add());
        del.addActionListener(e -> delete());
    }

    private void load() {
        model.setRowCount(0);
        List<Passager> list = AppContext.passagerService.afficherTous();

        for (Passager p : list) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getNom(),
                    p.getPrenom(),
                    p.getEmail()
            });
        }
    }

    private void add() {
        try {
            if (PlaceholderUtils.sontVidesOuPlaceholders(fieldsWithPlaceholders)) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ Tous les champs sont obligatoires !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate dateNaissance = LocalDate.parse(txtDate.getText().trim(), FORMAT_DATE);

            Passager p = new Passager();
            p.setNom(txtNom.getText().trim());
            p.setPrenom(txtPrenom.getText().trim());
            p.setDateNaissance(dateNaissance);
            p.setTelephone(txtTel.getText().trim());
            p.setEmail(txtEmail.getText().trim());
            p.setPasseport(txtPasseport.getText().trim());
            p.setNationalite(txtNat.getText().trim());

            boolean success = AppContext.passagerService.ajouterPassager(p);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Passager ajouté avec succès !",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                
                FormUtils.clear(txtNom, txtPrenom, txtDate, txtTel, txtEmail, txtPasseport, txtNat);
                PlaceholderUtils.resetPlaceholders(fieldsWithPlaceholders);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur : Le passager n'a pas pu être ajouté.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Format de date invalide !\nUtilisez : yyyy-MM-dd (ex: 1990-05-15)",
                "Erreur de format", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "❌ Erreur inattendue : " + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void delete() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez sélectionner un passager à supprimer !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Êtes-vous sûr de vouloir supprimer ce passager ?",
            "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(row, 0);
            boolean success = AppContext.passagerService.supprimerPassager(id);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Passager supprimé avec succès !",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur lors de la suppression !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}