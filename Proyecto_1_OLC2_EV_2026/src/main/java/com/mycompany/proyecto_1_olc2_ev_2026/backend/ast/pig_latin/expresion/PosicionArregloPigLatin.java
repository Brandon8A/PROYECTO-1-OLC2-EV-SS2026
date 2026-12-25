/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class PosicionArregloPigLatin extends ExpresionPigLatin {

    private final String nombre;
    private final List<ExpresionPigLatin> indices;

    public PosicionArregloPigLatin(
            int linea,
            int columna,
            String nombre,
            List<ExpresionPigLatin> indices) {

        super(linea, columna);
        this.nombre = nombre;
        this.indices = indices;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ExpresionPigLatin> getIndices() {
        return indices;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarPosicionArreglo(this);
    }
}
