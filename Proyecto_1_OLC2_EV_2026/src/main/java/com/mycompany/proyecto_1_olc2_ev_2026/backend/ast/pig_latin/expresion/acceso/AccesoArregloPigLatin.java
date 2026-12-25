/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class AccesoArregloPigLatin extends AccesoDatosPigLatin {

    private List<ExpresionPigLatin> indices;

    public AccesoArregloPigLatin(int linea, int columna,
            List<ExpresionPigLatin> indices) {
        super(linea, columna);
        this.indices = indices;
    }

    public List<ExpresionPigLatin> getIndices() {
        return indices;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarAccesoArreglo(this);
    }
}
