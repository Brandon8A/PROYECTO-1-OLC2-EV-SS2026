/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class TipoDatoPigLatin extends ASTNodo {

    private String nombre;
    private boolean primitivo;

    public TipoDatoPigLatin(int linea, int columna, String nombre, boolean primitivo) {
        super(linea, columna);
        this.nombre = nombre;
        this.primitivo = primitivo;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isPrimitivo() {
        return primitivo;
    }

    public void accept(VisitanteSemanticoPigLatin visitante) {
        //visitante.visitarTipoDato(this);
    }
}
