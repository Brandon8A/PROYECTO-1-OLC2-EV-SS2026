/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.TipoDatoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.objeto.InstanciaObjetoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class DeclaracionObjetoPigLatin extends DeclaracionPigLatin {

    private String nombre;
    private TipoDatoPigLatin tipoDato;
    private InstanciaObjetoPigLatin instancia;

    public DeclaracionObjetoPigLatin(int linea, int columna,
            String nombre, TipoDatoPigLatin tipoDato,
            InstanciaObjetoPigLatin instancia) {

        super(linea, columna);
        this.nombre = nombre;
        this.tipoDato = tipoDato;
        this.instancia = instancia;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoDatoPigLatin getTipoDato() {
        return tipoDato;
    }

    public InstanciaObjetoPigLatin getInstancia() {
        return instancia;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarDeclaracionObjeto(this);
    }
}