/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class OperacionUnariaPigLatin extends ExpresionPigLatin {

    private ExpresionPigLatin expresion;
    private TipoOperacionUnariaPigLatin tipoOperacion;

    public OperacionUnariaPigLatin(int linea, int columna,
            ExpresionPigLatin expresion,
            TipoOperacionUnariaPigLatin tipoOperacion) {

        super(linea, columna);
        this.expresion = expresion;
        this.tipoOperacion = tipoOperacion;
    }

    public ExpresionPigLatin getExpresion() {
        return expresion;
    }

    public TipoOperacionUnariaPigLatin getTipoOperacion() {
        return tipoOperacion;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarOperacionUnaria(this);
    }
}