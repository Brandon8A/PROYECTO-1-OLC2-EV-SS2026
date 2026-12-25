/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;

/**
 *
 * @author brandon
 */
public class ImportacionPigLatin extends ASTNodo {

    private String ruta;
    private String nombreArchivo;
    private String extension;

    public ImportacionPigLatin(
            int linea,
            int columna,
            String ruta,
            String nombreArchivo,
            String extension) {

        super(linea, columna);
        this.ruta = ruta;
        this.nombreArchivo = nombreArchivo;
        this.extension = extension;
    }

    public String getRuta() {
        return ruta;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getExtension() {
        return extension;
    }
}
