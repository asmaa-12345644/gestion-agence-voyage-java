package com.agence_voyage.util;


import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class PlaceholderUtils {

    
    public static void setPlaceholder(JTextField field, String placeholder) {
        field.setForeground(Color.GRAY);
        field.setText(placeholder);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                }
            }
        });
    }

    

    public static boolean isPlaceholderOrEmpty(JTextField field, String placeholder) {
        String text = field.getText();
        return text.isEmpty() || text.equals(placeholder);
    }

   
    public static void resetPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(Color.GRAY);
    }

    
    public static boolean sontVidesOuPlaceholders(Object[][] fields) {
        for (Object[] entry : fields) {
            JTextField field = (JTextField) entry[0];
            String placeholder = (String) entry[1];
            if (isPlaceholderOrEmpty(field, placeholder)) {
                return true;
            }
        }
        return false;
    }

    
    public static void resetPlaceholders(Object[][] fields) {
        for (Object[] entry : fields) {
            JTextField field = (JTextField) entry[0];
            String placeholder = (String) entry[1];
            resetPlaceholder(field, placeholder);
        }
    }
}