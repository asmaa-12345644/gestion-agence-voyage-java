package com.agence_voyage.ui;

import com.agence_voyage.app.AppContext;
import com.agence_voyage.model.Reservation;
import com.agence_voyage.model.Vol;
import com.agence_voyage.model.Passager;
import com.agence_voyage.util.FormUtils;
import com.agence_voyage.util.PlaceholderUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class GestionReservationFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;


    private JTextField txtNumeroVol = new JTextField();
    private JTextField txtEmailPassager = new JTextField();
    private JTextField txtSiege = new JTextField();
    private JTextField txtDateReservation = new JTextField();
    private JTextField txtHeureReservation = new JTextField();
    private JCheckBox chkConfirmee = new JCheckBox("Confirmee");

   
    private JTextField txtVolInfo = new JTextField();
    private JTextField txtPassagerInfo = new JTextField();

    private static final String PH_NUMERO_VOL = "Ex: AF123";
    private static final String PH_EMAIL = "Ex: email@domaine.com";
    private static final String PH_SIEGE = "Ex: 12A";
    private static final String PH_DATE = "yyyy-MM-dd";
    private static final String PH_HEURE = "HH:mm";

    private Object[][] fieldsWithPlaceholders;

    private static final DateTimeFormatter FORMAT_DATETIME = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

   
    private Vol volTrouve;
    private Passager passagerTrouve;

    public GestionReservationFrame() {
        setTitle("Reservations");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initTable();
        initForm();
        load();
    }

    private void initTable() {
        model = new DefaultTableModel(new String[]{
                "ID", "Vol", "Compagnie", "Passager", "Siege", "Confirmee"
        }, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void initForm() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        JPanel p = new JPanel(new GridLayout(8, 2));

        JButton btnChercherVol = new JButton("🔍 Chercher Vol");
        JButton btnChercherPassager = new JButton("🔍 Chercher Passager");
        JButton add = new JButton("Add");
        JButton confirm = new JButton("Confirm");
        JButton cancel = new JButton("Cancel");

       
        PlaceholderUtils.setPlaceholder(txtNumeroVol, PH_NUMERO_VOL);
        PlaceholderUtils.setPlaceholder(txtEmailPassager, PH_EMAIL);
        PlaceholderUtils.setPlaceholder(txtSiege, PH_SIEGE);
        PlaceholderUtils.setPlaceholder(txtDateReservation, PH_DATE);
        PlaceholderUtils.setPlaceholder(txtHeureReservation, PH_HEURE);

        
        txtVolInfo.setEditable(false);
        txtVolInfo.setBackground(Color.LIGHT_GRAY);
        txtPassagerInfo.setEditable(false);
        txtPassagerInfo.setBackground(Color.LIGHT_GRAY);

        fieldsWithPlaceholders = new Object[][]{
            {txtNumeroVol, PH_NUMERO_VOL},
            {txtEmailPassager, PH_EMAIL},
            {txtSiege, PH_SIEGE},
            {txtDateReservation, PH_DATE},
            {txtHeureReservation, PH_HEURE}
        };

     
        p.add(new JLabel("Numero Vol")); 
        p.add(txtNumeroVol);
        p.add(new JLabel("")); 
        p.add(btnChercherVol);

       
        p.add(new JLabel("Vol trouve")); 
        p.add(txtVolInfo);

       
        p.add(new JLabel("Email Passager")); 
        p.add(txtEmailPassager);
        p.add(new JLabel("")); 
        p.add(btnChercherPassager);

       
        p.add(new JLabel("Passager trouve")); 
        p.add(txtPassagerInfo);

       
        p.add(new JLabel("Siege")); 
        p.add(txtSiege);

        
        p.add(new JLabel("Date Reservation (yyyy-MM-dd)")); 
        p.add(txtDateReservation);
        p.add(new JLabel("Heure Reservation (HH:mm)")); 
        p.add(txtHeureReservation);

      
        p.add(new JLabel("")); 
        p.add(chkConfirmee);

       
        p.add(add);
        p.add(confirm);
        p.add(cancel);

        panelPrincipal.add(p, BorderLayout.WEST);
        add(panelPrincipal, BorderLayout.WEST);


        btnChercherVol.addActionListener(e -> chercherVol());
        btnChercherPassager.addActionListener(e -> chercherPassager());
        add.addActionListener(e -> add());
        confirm.addActionListener(e -> confirm());
        cancel.addActionListener(e -> cancel());
    }

   
    private void chercherVol() {
        String numero = txtNumeroVol.getText().trim();
        if (numero.isEmpty() || numero.equals(PH_NUMERO_VOL)) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez saisir un numéro de vol !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Recherche dans la BDD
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

    //  Méthode pour chercher un passager par email
    private void chercherPassager() {
        String email = txtEmailPassager.getText().trim();
        if (email.isEmpty() || email.equals(PH_EMAIL)) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez saisir un email !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Recherche dans la BDD
        List<Passager> passagers = AppContext.passagerService.rechercher(email);
        
        if (passagers.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "❌ Aucun passager trouvé avec l'email : " + email,
                "Erreur", JOptionPane.ERROR_MESSAGE);
            txtPassagerInfo.setText("");
            passagerTrouve = null;
            return;
        }

        passagerTrouve = passagers.get(0);
        txtPassagerInfo.setText(passagerTrouve.getPrenom() + " " + 
                               passagerTrouve.getNom() + " (" + 
                               passagerTrouve.getEmail() + ")");
        txtPassagerInfo.setForeground(Color.BLUE);
        
        JOptionPane.showMessageDialog(this,
            "✅ Passager trouvé : " + passagerTrouve.getPrenom() + " " + passagerTrouve.getNom() + "\n" +
            "Email : " + passagerTrouve.getEmail() + "\n" +
            "Téléphone : " + passagerTrouve.getTelephone(),
            "Passager trouvé", JOptionPane.INFORMATION_MESSAGE);
    }

    private void load() {
        model.setRowCount(0);
        List<Reservation> list = AppContext.reservationService.afficherToutes();

        for (Reservation r : list) {
            model.addRow(new Object[] {
                    r.getId(),
                    r.getVol() != null ? r.getVol().getNumeroVol() : "N/A",
                    r.getVol() != null ? r.getVol().getCompagnie() : "N/A", // ✅ Compagnie
                    r.getPassager() != null ? r.getPassager().getPrenom() + " " + r.getPassager().getNom() : "N/A", // ✅ Prénom + Nom
                    r.getNumeroSiege(),
                    r.isEstConfirmee() ? "✅ Oui" : "❌ Non"
            });
        }
    }

    
    
    private void add() {
        try {
            //  Vérifier qu'un vol et un passager ont été trouvés
            if (volTrouve == null) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ Veuillez d'abord chercher et sélectionner un vol !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (passagerTrouve == null) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ Veuillez d'abord chercher et sélectionner un passager !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            
            if (PlaceholderUtils.sontVidesOuPlaceholders(
                new Object[][]{{txtSiege, PH_SIEGE},
                               {txtDateReservation, PH_DATE},
                               {txtHeureReservation, PH_HEURE}})) {
                
                JOptionPane.showMessageDialog(this,
                    "⚠️ Tous les champs sont obligatoires !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String dateResStr = txtDateReservation.getText().trim() + " " + txtHeureReservation.getText().trim();
            LocalDateTime dateReservation = LocalDateTime.parse(dateResStr, FORMAT_DATETIME);

         
            Reservation r = new Reservation();
            r.setVol(volTrouve);
            r.setPassager(passagerTrouve);
            r.setNumeroSiege(txtSiege.getText().trim());
            r.setDateReservation(dateReservation);
            r.setEstConfirmee(chkConfirmee.isSelected());

            boolean success = AppContext.reservationService.effectuerReservation(r);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Réservation ajoutée avec succès !\n" +
                    "Vol : " + volTrouve.getNumeroVol() + "\n" +
                    "Passager : " + passagerTrouve.getPrenom() + " " + passagerTrouve.getNom(),
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                
                // Reset des champs
                FormUtils.clear(txtNumeroVol, txtEmailPassager, txtSiege, 
                               txtDateReservation, txtHeureReservation);
                txtVolInfo.setText("");
                txtPassagerInfo.setText("");
                volTrouve = null;
                passagerTrouve = null;
                chkConfirmee.setSelected(false);
                PlaceholderUtils.resetPlaceholders(fieldsWithPlaceholders);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur : La réservation n'a pas pu être ajoutée.",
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

    private void confirm() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez sélectionner une réservation à confirmer !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Confirmer cette réservation ?",
            "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(row, 0);
            boolean success = AppContext.reservationService.confirmerReservation(id);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Réservation confirmée !",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur lors de la confirmation !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cancel() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez sélectionner une réservation à annuler !",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Annuler cette réservation ?",
            "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(row, 0);
            boolean success = AppContext.reservationService.annulerReservation(id);

            if (success) {
                JOptionPane.showMessageDialog(this,
                    "✅ Réservation annulée !",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Erreur lors de l'annulation !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}