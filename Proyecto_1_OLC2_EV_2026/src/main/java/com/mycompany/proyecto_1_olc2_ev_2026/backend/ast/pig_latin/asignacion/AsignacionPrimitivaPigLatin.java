/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class AsignacionPrimitivaPigLatin extends AsignacionPigLatin {

    private String nombre;
    private ExpresionPigLatin valor;
    private TipoOperacionPigLatin tipoOperacion;

    public AsignacionPrimitivaPigLatin(int linea, int columna,
            String nombre, ExpresionPigLatin valor,
            TipoOperacionPigLatin tipoOperacion) {

        super(linea, columna);
        this.nombre = nombre;
        this.valor = valor;
        this.tipoOperacion = tipoOperacion;
    }

    public String getNombre() {
        return nombre;
    }

    public ExpresionPigLatin getValor() {
        return valor;
    }

    public TipoOperacionPigLatin getTipoOperacion() {
        return tipoOperacion;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarAsignacionPrimitiva(this);
    }
}