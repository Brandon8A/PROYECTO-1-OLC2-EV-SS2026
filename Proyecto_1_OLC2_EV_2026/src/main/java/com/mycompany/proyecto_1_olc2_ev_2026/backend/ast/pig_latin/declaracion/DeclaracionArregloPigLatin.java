/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.TipoDatoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class DeclaracionArregloPigLatin extends DeclaracionPigLatin {

    private String nombre;
    private List<ExpresionPigLatin> dimensiones;
    private TipoDatoPigLatin tipoDato;

    public DeclaracionArregloPigLatin(int linea, int columna,
            String nombre, List<ExpresionPigLatin> dimensiones,
            TipoDatoPigLatin tipoDato) {

        super(linea, columna);
        this.nombre = nombre;
        this.dimensiones = dimensiones;
        this.tipoDato = tipoDato;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ExpresionPigLatin> getDimensiones() {
        return dimensiones;
    }

    public TipoDatoPigLatin getTipoDato() {
        return tipoDato;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarDeclaracionArreglo(this);
    }
}
