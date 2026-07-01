package com.agence_voyage.ui;





import javax.swing.*;
import java.awt.*;


public class LoginFrame extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;

    public LoginFrame() {

        setTitle("Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2));

        txtUser = new JTextField();
        txtPass = new JPasswordField();

        JButton btnLogin = new JButton("Login");

        add(new JLabel("Username"));
        add(txtUser);

        add(new JLabel("Password"));
        add(txtPass);

        add(new JLabel());
        add(btnLogin);

        btnLogin.addActionListener(e -> login());
    }

    private void login() {

        String username = txtUser.getText().trim();
        String password = new String(txtPass.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez remplir tous les champs.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (username.equals("admin") && password.equals("admin")) {

            dispose();
            new MainFrame().setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Nom d'utilisateur ou mot de passe incorrect.",
                    "Échec de connexion",
                    JOptionPane.ERROR_MESSAGE
            );

            txtPass.setText("");
            txtPass.requestFocus();
        }
    }
}