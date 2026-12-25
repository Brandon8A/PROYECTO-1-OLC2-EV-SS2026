/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloqueInstruccionesPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InstruccionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class CicloFacereDumPigLatin extends InstruccionPigLatin {

    private final BloqueInstruccionesPigLatin bloque;
    private final ExpresionPigLatin condicion;

    public CicloFacereDumPigLatin(
            int linea,
            int columna,
            BloqueInstruccionesPigLatin bloque,
            ExpresionPigLatin condicion) {

        super(linea, columna);
        this.bloque = bloque;
        this.condicion = condicion;
    }

    public BloqueInstruccionesPigLatin getBloque() {
        return bloque;
    }

    public ExpresionPigLatin getCondicion() {
        return condicion;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarCicloFacereDum(this);
    }
}
