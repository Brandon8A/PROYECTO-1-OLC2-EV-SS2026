/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloqueInstruccionesPigLatin;

/**
 *
 * @author brandon
 */
public class CondicionalAliterPigLatin extends ASTNodo {

    private final BloqueInstruccionesPigLatin bloque;

    public CondicionalAliterPigLatin(
            int linea,
            int columna,
            BloqueInstruccionesPigLatin bloque) {

        super(linea, columna);
        this.bloque = bloque;
    }

    public BloqueInstruccionesPigLatin getBloque() {
        return bloque;
    }
}
