/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloqueInstruccionesPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;

/**
 *
 * @author brandon
 */
public class CondicionalAliterSiPigLatin extends ASTNodo {

    private final ExpresionPigLatin condicion;
    private final BloqueInstruccionesPigLatin bloque;

    public CondicionalAliterSiPigLatin(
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
}
