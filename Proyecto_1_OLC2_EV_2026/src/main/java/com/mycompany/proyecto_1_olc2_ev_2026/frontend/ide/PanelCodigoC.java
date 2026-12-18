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
public class PanelCodigoC extends JPanel{
    private final JTextArea areaCodigoC;

    public PanelCodigoC() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        areaCodigoC = new JTextArea("// Código C generado aparecerá aquí...");
        areaCodigoC.setEditable(false);
        areaCodigoC.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaCodigoC.setBorder(new EmptyBorder(10, 12, 10, 12));

        JScrollPane scroll = new JScrollPane(areaCodigoC);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    public void setCodigoC(String codigo) {
        areaCodigoC.setText(codigo);
        areaCodigoC.setCaretPosition(0);
    }
}
