/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author brandon
 */
public class PanelTablaSimbolos extends JPanel{
    private final DefaultTableModel modelo;
    private final JTable tabla;

    public PanelTablaSimbolos() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        String[] columnas = {"ID / Símbolo", "Tipo", "Ámbito", "Línea", "Valor"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void limpiarTabla() {
        modelo.setRowCount(0);
    }

    public void agregarSimbolo(String id, String tipo, String ambito, int linea, String valor) {
        modelo.addRow(new Object[]{id, tipo, ambito, linea, valor});
    }
}
