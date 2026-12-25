/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.objeto;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.TipoDatoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class InstanciaObjetoPigLatin extends ExpresionPigLatin {

    private TipoDatoPigLatin tipoObjeto;
    private List<ExpresionPigLatin> argumentos;

    public InstanciaObjetoPigLatin(int linea, int columna,
            TipoDatoPigLatin tipoObjeto,
            List<ExpresionPigLatin> argumentos) {

        super(linea, columna);
        this.tipoObjeto = tipoObjeto;
        this.argumentos = argumentos;
    }

    public TipoDatoPigLatin getTipoObjeto() {
        return tipoObjeto;
    }

    public List<ExpresionPigLatin> getArgumentos() {
        return argumentos;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarInstanciaObjeto(this);
    }
}