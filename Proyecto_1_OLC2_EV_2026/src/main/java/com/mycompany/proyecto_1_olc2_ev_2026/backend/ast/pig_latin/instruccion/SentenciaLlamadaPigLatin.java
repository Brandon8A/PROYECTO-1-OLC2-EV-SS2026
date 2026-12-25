/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class SentenciaLlamadaPigLatin extends InstruccionPigLatin {

    private ExpresionPigLatin llamada;

    public SentenciaLlamadaPigLatin(
            int linea,
            int columna,
            ExpresionPigLatin llamada) {

        super(linea, columna);
        this.llamada = llamada;
    }

    public ExpresionPigLatin getLlamada() {
        return llamada;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarSentenciaLlamada(this);
    }
}