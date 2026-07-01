package com.agence_voyage.ui;

import com.agence_voyage.app.AppContext;
import com.agence_voyage.model.Escale;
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

public class GestionEscaleFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;

    //  Recherche par numéro de vol 
    private JTextField txtNumeroVol = new JTextField();
    private JTextField txtAeroport = new JTextField();
    private JTextField txtDateDep = new JTextField();
    private JTextField txtHeureDep = new JTextField();
    private JTextField txtDateArr = new JTextField();
    private JTextField txtHeureArr = new JTextField();

    
    private JTextField txtVolInfo = new JTextField();

    private static final String PH_NUMERO_VOL = "Ex: AF123";
    private static final String PH_AEROPORT = "Ex: Dubai";
    private static final String PH_DATE = "yyyy-MM-dd";
    private static final String PH_HEURE = "HH:mm";

    private Object[][] fieldsWithPlaceholders;

    private static final DateTimeFormatter FORMAT_DATETIME = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

   
    private Vol volTrouve;

    public GestionEscaleFrame() {
        setTitle("Escales");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initTable();
        initForm();
        load();
    }

    private void initTable() {
        model = new DefaultTableModel(new String[]{
                "ID", "Vol", "Compagnie", "Aeroport", "Depart", "Arrivee"
        }, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void initForm() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        JPanel p = new JPanel(new GridLayout(8, 2));

        JButton btnChercherVol = new JButton("🔍 Chercher Vol");
        JButton add = new JButton("Add");
        JButton del = new JButton("Delete");

        
        PlaceholderUtils.setPlaceholder(txtNumeroVol, PH_NUMERO_VOL);
        PlaceholderUtils.setPlaceholder(txtAeroport, PH_AEROPORT);
        PlaceholderUtils.setPlaceholder(txtDateDep, PH_DATE);
        PlaceholderUtils.setPlaceholder(txtHeureDep, PH_HEURE);
        PlaceholderUtils.setPlaceholder(txtDateArr, PH_DATE);
        PlaceholderUtils.setPlaceholder(txtHeureArr, PH_HEURE);


        txtVolInfo.setEditable(false);
        txtVolInfo.setBackground(Color.LIGHT_GRAY);

        fieldsWithPlaceholders = new Object[][]{
            {txtNumeroVol, PH_NUMERO_VOL},
            {txtAeroport, PH_AEROPORT},
            {txtDateDep, PH_DATE},
            {txtHeureDep, PH_HEURE},
            {txtDateArr, PH_DATE},
            {txtHeureArr, PH_HEURE}
        };

        //  Recherche Vol
        p.add(new JLabel("Numero Vol")); 
        p.add(txtNumeroVol);
        p.add(new JLabel("")); 
        p.add(btnChercherVol);

        //  Info Vol trouvé
        p.add(new JLabel("Vol trouve")); 
        p.add(txtVolInfo);

      
        p.add(new JLabel("Aeroport")); 
        p.add(txtAeroport);

      
        p.add(new JLabel("Date Depart (yyyy-MM-dd)")); 
        p.add(txtDateDep);
        p.add(new JLabel("Heure Depart (HH:mm)")); 
        p.add(txtHeureDep);

        //  Date et heure Arrivée
        p.add(new JLabel("Date Arrivee (yyyy-MM-dd)")); 
        p.add(txtDateArr);
        p.add(new JLabel("Heure Arrivee (HH:mm)")); 
        p.add(txtHeureArr);

        //  Boutons
        p.add(add); 
        p.add(del);

        panelPrincipal.add(p, BorderLayout.WEST);
        add(panelPrincipal, BorderLayout.WEST);

      
        btnChercherVol.addActionListener(e -> chercherVol());
        add.addActionListener(e -> add());
        del.addActionListener(e -> delete());
    }

    //  par numéro
    private void chercherVol() {
        String numero = txtNumeroVol.getText().trim();
        if (numero.isEmpty() || numero.equals(PH_NUMERO_VOL)) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez saisir un numéro de vol !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        List<Vol> vols = AppContext.volService.rechercher(numero);
        
        if (vols.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "❌ Aucun vol trouvé avec le numéro : " + numero,
                "Erreur", JOptionPane.ERROR_MESSAGE);
            txtVolInfo.setText("");
            volTrouve = null;
            return;
        }

        volTrouve = vols.get(0);
        txtVolInfo.setText(volTrouve.getNumeroVol() + " - " + 
                          volTrouve.getCompagnie() + " (" + 
                          volTrouve.getAeroportDepart() + " → " + 
                          volTrouve.getAeroportArrivee() + ")");
        txtVolInfo.setForeground(Color.BLUE);
        
        JOptionPane.showMessageDialog(this,
            "✅ Vol trouvé : " + volTrouve.getNumeroVol() + "\n" +
            "Compagnie : " + volTrouve.getCompagnie() + "\n" +
            "Départ : " + volTrouve.getAeroportDepart() + "\n" +
            "Arrivée : " + volTrouve.getAeroportArrivee(),
            "Vol trouvé", JOptionPane.INFORMATION_MESSAGE);
    }

    private void load() {
        model.setRowCount(0);
        List<Escale> list = AppContext.escaleService.afficherToutes();

        for (Escale e : list) {
            model.addRow(new Object[]{
                    e.getId(),
                    e.getVol() != null ? e.getVol().getNumeroVol() : "N/A",
                    e.getVol() != null ? e.getVol().getCompagnie() : "N/A",
                    e.getAeroport(),
                    e.getHeureDepart(),
                    e.getHeureArrivee()
            });
        }
    }

    private void add() {
        try {
           
            if (volTrouve == null) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ Veuillez d'abord chercher et sélectionner un vol !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

           
            if (PlaceholderUtils.sontVidesOuPlaceholders(
                new Object[][]{
                    {txtAeroport, PH_AEROPORT},
                    {txtDateDep, PH_DATE},
                    {txtHeureDep, PH_HEURE},
                    {txtDateArr, PH_DATE},
                    {txtHeureArr, PH_HEURE}
                })) {
                
                JOptionPane.showMessageDialog(this,
                    "⚠️ Tous les champs sont obligatoires !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String depStr = txtDateDep.getText().trim() + " " + txtHeureDep.getText().trim();
            String arrStr = txtDateArr.getText().trim() + " " + txtHeureArr.getText().trim();

            LocalDateTime heureDepart = LocalDateTime.parse(depStr, FORMAT_DATETIME);
            LocalDateTime heureArrivee = LocalDateTime.parse(arrStr, FORMAT_DATETIME);

            if (heureDepart.isAfter(heureArrivee)) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ L'heure de départ doit être avant l'heure d'arrivée !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            
            Escale e = new Escale();
            e.setVol(volTrouve);  
            e.setAeroport(txtAeroport.getText().trim());
            e.setHeureDepart(heureDepart);
            e.setHeureArrivee(heureArrivee);

            boolean success = AppContext.escaleService.ajouterEscale(e);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Escale ajoutée avec succès !\n" +
                    "Vol : " + volTrouve.getNumeroVol() + "\n" +
                    "Aéroport : " + txtAeroport.getText(),
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                
                // Reset
                FormUtils.clear(txtNumeroVol, txtAeroport, txtDateDep, txtHeureDep, txtDateArr, txtHeureArr);
                txtVolInfo.setText("");
                volTrouve = null;
                PlaceholderUtils.resetPlaceholders(fieldsWithPlaceholders);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur : L'escale n'a pas pu être ajoutée.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Format de date/heure invalide !\n" +
                "Date : yyyy-MM-dd (ex: 2024-12-25)\n" +
                "Heure : HH:mm (ex: 14:30)",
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
                "⚠️ Veuillez sélectionner une escale à supprimer !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Êtes-vous sûr de vouloir supprimer cette escale ?",
            "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(row, 0);
            boolean success = AppContext.escaleService.supprimerEscale(id);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Escale supprimée avec succès !",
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