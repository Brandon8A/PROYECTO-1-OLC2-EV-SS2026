/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

/**
 *
 * @author brandon
 */
public class ImportacionZ extends EstructuraZ{
    
    private String ruta;
    
    public ImportacionZ(int linea, int columna, String ruta) {
        super(linea, columna);
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }
    
    
    
}
