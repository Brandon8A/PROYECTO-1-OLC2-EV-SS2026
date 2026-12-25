/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.TipoDatoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class DeclaracionPrimitivaPigLatin extends DeclaracionPigLatin {

    private String nombre;
    private TipoDatoPigLatin tipoDato;
    private ExpresionPigLatin valor;

    public DeclaracionPrimitivaPigLatin(int linea, int columna,
            String nombre, TipoDatoPigLatin tipoDato,
            ExpresionPigLatin valor) {

        super(linea, columna);
        this.nombre = nombre;
        this.tipoDato = tipoDato;
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoDatoPigLatin getTipoDato() {
        return tipoDato;
    }

    public ExpresionPigLatin getValor() {
        return valor;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarDeclaracionPrimitiva(this);
    }
}