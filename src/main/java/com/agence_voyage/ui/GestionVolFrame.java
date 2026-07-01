package com.agence_voyage.ui;

import com.agence_voyage.app.AppContext;
import com.agence_voyage.model.Vol;
import com.agence_voyage.util.FormUtils;
import com.agence_voyage.util.PlaceholderUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class GestionVolFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;

    private JTextField txtNumero = new JTextField();
    private JTextField txtCompagnie = new JTextField();
    private JTextField txtDepart = new JTextField();
    private JTextField txtArrivee = new JTextField();
    private JTextField txtDateDep = new JTextField();
    private JTextField txtHeureDep = new JTextField();
    private JTextField txtDateArr = new JTextField();
    private JTextField txtHeureArr = new JTextField();
    private JTextField txtPlaces = new JTextField();
    private JTextField txtPrix = new JTextField();
    private JCheckBox chkOuvert = new JCheckBox("Ouvert");

    private static final String PH_NUMERO = "Ex: AF123";
    private static final String PH_COMPAGNIE = "Ex: Air France";
    private static final String PH_DEPART = "Ex: Paris CDG";
    private static final String PH_ARRIVEE = "Ex: New York JFK";
    private static final String PH_DATE = "yyyy-MM-dd";
    private static final String PH_HEURE = "HH:mm";
    private static final String PH_PLACES = "Ex: 150";
    private static final String PH_PRIX = "Ex: 750.00";

    private Object[][] fieldsWithPlaceholders;

    private static final DateTimeFormatter FORMAT_DATETIME = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public GestionVolFrame() {
        setTitle("Vols");
        setSize(1200, 600);  // Agrandi pour plus de colonnes
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initTable();
        initForm();
        load();
    }

    private void initTable() {
        // Tableau avec TOUTES les colonnes
        model = new DefaultTableModel(new String[]{
                "ID", 
                "Numero", 
                "Compagnie", 
                "Depart", 
                "Arrivee",
                "Date Depart",
                "Date Arrivee",
                "Places",
                "Prix",
                "Ouvert"
        }, 0);
        table = new JTable(model);
        
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void initForm() {
        JPanel p = new JPanel(new GridLayout(12, 2));

        JButton add = new JButton("Add");
        JButton del = new JButton("Delete");

        
        PlaceholderUtils.setPlaceholder(txtNumero, PH_NUMERO);
        PlaceholderUtils.setPlaceholder(txtCompagnie, PH_COMPAGNIE);
        PlaceholderUtils.setPlaceholder(txtDepart, PH_DEPART);
        PlaceholderUtils.setPlaceholder(txtArrivee, PH_ARRIVEE);
        PlaceholderUtils.setPlaceholder(txtDateDep, PH_DATE);
        PlaceholderUtils.setPlaceholder(txtHeureDep, PH_HEURE);
        PlaceholderUtils.setPlaceholder(txtDateArr, PH_DATE);
        PlaceholderUtils.setPlaceholder(txtHeureArr, PH_HEURE);
        PlaceholderUtils.setPlaceholder(txtPlaces, PH_PLACES);
        PlaceholderUtils.setPlaceholder(txtPrix, PH_PRIX);

        fieldsWithPlaceholders = new Object[][]{
            {txtNumero, PH_NUMERO},
            {txtCompagnie, PH_COMPAGNIE},
            {txtDepart, PH_DEPART},
            {txtArrivee, PH_ARRIVEE},
            {txtDateDep, PH_DATE},
            {txtHeureDep, PH_HEURE},
            {txtDateArr, PH_DATE},
            {txtHeureArr, PH_HEURE},
            {txtPlaces, PH_PLACES},
            {txtPrix, PH_PRIX}
        };

        p.add(new JLabel("Numero")); p.add(txtNumero);
        p.add(new JLabel("Compagnie")); p.add(txtCompagnie);
        p.add(new JLabel("Depart")); p.add(txtDepart);
        p.add(new JLabel("Arrivee")); p.add(txtArrivee);
        p.add(new JLabel("Date Depart (yyyy-MM-dd)")); p.add(txtDateDep);
        p.add(new JLabel("Heure Depart (HH:mm)")); p.add(txtHeureDep);
        p.add(new JLabel("Date Arrivee (yyyy-MM-dd)")); p.add(txtDateArr);
        p.add(new JLabel("Heure Arrivee (HH:mm)")); p.add(txtHeureArr);
        p.add(new JLabel("Places")); p.add(txtPlaces);
        p.add(new JLabel("Prix")); p.add(txtPrix);
        p.add(chkOuvert);

        p.add(add); p.add(del);
        add(p, BorderLayout.WEST);

        add.addActionListener(e -> add());
        del.addActionListener(e -> delete());
    }

    private void load() {
        model.setRowCount(0);
        List<Vol> list = AppContext.volService.afficherTous();

        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Vol v : list) {
            model.addRow(new Object[]{
                    v.getId(),
                    v.getNumeroVol(),
                    v.getCompagnie(),
                    v.getAeroportDepart(),
                    v.getAeroportArrivee(),
                    v.getDateDepart() != null ? v.getDateDepart().format(formatter) : "N/A",
                    v.getDateArrivee() != null ? v.getDateArrivee().format(formatter) : "N/A",
                    v.getNombrePlaces(),
                    v.getPrix() + " dhs",
                    v.isOuvert() ? "✅ Oui" : "❌ Non"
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

            String dateDepStr = txtDateDep.getText().trim() + " " + txtHeureDep.getText().trim();
            String dateArrStr = txtDateArr.getText().trim() + " " + txtHeureArr.getText().trim();

            LocalDateTime dateDepart = LocalDateTime.parse(dateDepStr, FORMAT_DATETIME);
            LocalDateTime dateArrivee = LocalDateTime.parse(dateArrStr, FORMAT_DATETIME);

            if (dateDepart.isAfter(dateArrivee)) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ La date de départ doit être avant la date d'arrivée !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Vol v = new Vol();
            v.setNumeroVol(txtNumero.getText().trim());
            v.setCompagnie(txtCompagnie.getText().trim());
            v.setAeroportDepart(txtDepart.getText().trim());
            v.setAeroportArrivee(txtArrivee.getText().trim());
            v.setDateDepart(dateDepart);
            v.setDateArrivee(dateArrivee);
            v.setNombrePlaces(Integer.parseInt(txtPlaces.getText().trim()));
            v.setPrix(Double.parseDouble(txtPrix.getText().trim()));
            v.setOuvert(chkOuvert.isSelected());

            boolean success = AppContext.volService.ajouterVol(v);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Vol ajouté avec succès !",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                
                FormUtils.clear(txtNumero, txtCompagnie, txtDepart, txtArrivee,
                               txtDateDep, txtHeureDep, txtDateArr, txtHeureArr,
                               txtPlaces, txtPrix);
                PlaceholderUtils.resetPlaceholders(fieldsWithPlaceholders);
                chkOuvert.setSelected(true);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur : Le vol n'a pas pu être ajouté.\n" +
                    "Vérifie que le numéro de vol n'existe pas déjà.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Format de date/heure invalide !\n" +
                "Date : yyyy-MM-dd (ex: 2024-12-25)\n" +
                "Heure : HH:mm (ex: 14:30)",
                "Erreur de format", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Les places et le prix doivent être des nombres !\n" +
                "Places : nombre entier (ex: 150)\n" +
                "Prix : nombre décimal (ex: 750.00)",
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
                "⚠️ Veuillez sélectionner un vol à supprimer !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Êtes-vous sûr de vouloir supprimer ce vol ?",
            "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(row, 0);
            boolean success = AppContext.volService.supprimerVol(id);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Vol supprimé avec succès !",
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