/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class LeerTextoPigLatin extends InstruccionPigLatin {

    private final String nombreVariable;

    public LeerTextoPigLatin(
            int linea,
            int columna,
            String nombreVariable) {

        super(linea, columna);
        this.nombreVariable = nombreVariable;
    }

    public String getNombreVariable() {
        return nombreVariable;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarLeerTexto(this);
    }
}
