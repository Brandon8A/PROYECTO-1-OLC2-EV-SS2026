/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class AsignacionArregloPigLatin extends AsignacionPigLatin {

    private String nombre;
    private List<ExpresionPigLatin> dimensiones;
    private List<ExpresionPigLatin> valores;
    private ExpresionPigLatin valor;
    private TipoAsignacionArregloPigLatin tipoAsignacion;

    public AsignacionArregloPigLatin(int linea, int columna,
            String nombre,
            List<ExpresionPigLatin> dimensiones,
            List<ExpresionPigLatin> valores,
            ExpresionPigLatin valor,
            TipoAsignacionArregloPigLatin tipoAsignacion) {

        super(linea, columna);
        this.nombre = nombre;
        this.dimensiones = dimensiones;
        this.valores = valores;
        this.valor = valor;
        this.tipoAsignacion = tipoAsignacion;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ExpresionPigLatin> getDimensiones() {
        return dimensiones;
    }

    public List<ExpresionPigLatin> getValores() {
        return valores;
    }

    public ExpresionPigLatin getValor() {
        return valor;
    }

    public TipoAsignacionArregloPigLatin getTipoAsignacion() {
        return tipoAsignacion;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarAsignacionArreglo(this);
    }
}