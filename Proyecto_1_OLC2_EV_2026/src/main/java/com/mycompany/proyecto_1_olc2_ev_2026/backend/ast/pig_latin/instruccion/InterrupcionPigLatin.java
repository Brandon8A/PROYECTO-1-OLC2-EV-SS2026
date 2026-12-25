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
public class InterrupcionPigLatin extends InstruccionPigLatin {

    private TipoInterrupcionPigLatin tipo;

    public InterrupcionPigLatin(
            int linea,
            int columna,
            TipoInterrupcionPigLatin tipo) {

        super(linea, columna);
        this.tipo = tipo;
    }

    public TipoInterrupcionPigLatin getTipo() {
        return tipo;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarInterrupcion(this);
    }
}