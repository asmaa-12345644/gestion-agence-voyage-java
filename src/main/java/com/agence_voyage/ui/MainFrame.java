package com.agence_voyage.ui;



import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Agence Voyage Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton b1 = new JButton("Vols");
        JButton b2 = new JButton("Passagers");
        JButton b3 = new JButton("Reservations");
        JButton b4 = new JButton("Escales");

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);

        add(panel);

        b1.addActionListener(e -> new GestionVolFrame().setVisible(true));
        b2.addActionListener(e -> new GestionPassagerFrame().setVisible(true));
        b3.addActionListener(e -> new GestionReservationFrame().setVisible(true));
        b4.addActionListener(e -> new GestionEscaleFrame().setVisible(true));
    }
}