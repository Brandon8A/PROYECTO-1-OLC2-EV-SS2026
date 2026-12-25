/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class ValoresEstructuraPigLatin extends ExpresionPigLatin {

    private final List<ExpresionPigLatin> valores;

    public ValoresEstructuraPigLatin(
            int linea,
            int columna,
            List<ExpresionPigLatin> valores) {

        super(linea, columna);
        this.valores = valores;
    }

    public List<ExpresionPigLatin> getValores() {
        return valores;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarValoresEstructura(this);
    }
}
