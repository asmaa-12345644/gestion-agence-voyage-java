package com.agence_voyage.util;


import javax.swing.*;

public class FormUtils {

    public static void clear(JTextField... fields) {

        for (JTextField f : fields) {
            f.setText("");
        }
    }
}