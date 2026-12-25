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
public class DeclaracionArregloInicializadoPigLatin extends DeclaracionPigLatin {

    private String nombre;
    private List<ExpresionPigLatin> dimensiones;
    private TipoDatoPigLatin tipoDato;
    private List<ExpresionPigLatin> valores;

    public DeclaracionArregloInicializadoPigLatin(int linea, int columna,
            String nombre,
            List<ExpresionPigLatin> dimensiones,
            TipoDatoPigLatin tipoDato,
            List<ExpresionPigLatin> valores) {

        super(linea, columna);
        this.nombre = nombre;
        this.dimensiones = dimensiones;
        this.tipoDato = tipoDato;
        this.valores = valores;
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

    public List<ExpresionPigLatin> getValores() {
        return valores;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarDeclaracionArregloInicializado(this);
    }
}