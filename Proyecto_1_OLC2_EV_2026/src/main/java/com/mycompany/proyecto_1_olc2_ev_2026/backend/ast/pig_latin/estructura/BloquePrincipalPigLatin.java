/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InstruccionPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class BloquePrincipalPigLatin extends ASTNodo {

    private List<InstruccionPigLatin> instrucciones;

    public BloquePrincipalPigLatin(int linea, int columna,
            List<InstruccionPigLatin> instrucciones) {
        super(linea, columna);
        this.instrucciones = instrucciones;
    }

    public List<InstruccionPigLatin> getInstrucciones() {
        return instrucciones;
    }
}
