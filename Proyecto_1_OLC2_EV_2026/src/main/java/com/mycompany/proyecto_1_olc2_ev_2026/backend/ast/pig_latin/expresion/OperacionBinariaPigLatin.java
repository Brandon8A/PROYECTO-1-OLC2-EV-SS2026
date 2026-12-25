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
public class OperacionBinariaPigLatin extends ExpresionPigLatin {

    private ExpresionPigLatin izquierda;
    private ExpresionPigLatin derecha;
    private TipoOperacionBinariaPigLatin tipoOperacion;

    public OperacionBinariaPigLatin(int linea, int columna,
            ExpresionPigLatin izquierda,
            ExpresionPigLatin derecha,
            TipoOperacionBinariaPigLatin tipoOperacion) {

        super(linea, columna);
        this.izquierda = izquierda;
        this.derecha = derecha;
        this.tipoOperacion = tipoOperacion;
    }

    public ExpresionPigLatin getIzquierda() {
        return izquierda;
    }

    public ExpresionPigLatin getDerecha() {
        return derecha;
    }

    public TipoOperacionBinariaPigLatin getTipoOperacion() {
        return tipoOperacion;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarOperacionBinaria(this);
    }
}