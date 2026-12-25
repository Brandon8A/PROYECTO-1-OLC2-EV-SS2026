/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloqueInstruccionesPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InstruccionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class CondicionalPigLatin extends InstruccionPigLatin {

    private final ExpresionPigLatin condicion;
    private final BloqueInstruccionesPigLatin bloque;

    public CondicionalPigLatin(
            int linea,
            int columna,
            ExpresionPigLatin condicion,
            BloqueInstruccionesPigLatin bloque) {

        super(linea, columna);
        this.condicion = condicion;
        this.bloque = bloque;
    }

    public ExpresionPigLatin getCondicion() {
        return condicion;
    }

    public BloqueInstruccionesPigLatin getBloque() {
        return bloque;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarCondicional(this);
    }
}
