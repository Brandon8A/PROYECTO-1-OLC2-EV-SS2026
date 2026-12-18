/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author brandon
 */
public class PanelC3D extends JPanel{
    private final JTextArea areaC3D;

    public PanelC3D() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        areaC3D = new JTextArea("// Código de Tres Direcciones (C3D) aparecerá aquí...");
        areaC3D.setEditable(false);
        areaC3D.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaC3D.setBorder(new EmptyBorder(10, 12, 10, 12));

        JScrollPane scroll = new JScrollPane(areaC3D);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    public void setCodigo3D(String c3d) {
        areaC3D.setText(c3d);
        areaC3D.setCaretPosition(0);
    }
}
