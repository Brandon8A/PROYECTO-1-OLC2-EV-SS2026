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
public class LlamadaFuncionPigLatin extends ExpresionPigLatin {

    private final String nombre;
    private final List<ExpresionPigLatin> argumentos;

    public LlamadaFuncionPigLatin(
            int linea,
            int columna,
            String nombre,
            List<ExpresionPigLatin> argumentos) {

        super(linea, columna);
        this.nombre = nombre;
        this.argumentos = argumentos;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ExpresionPigLatin> getArgumentos() {
        return argumentos;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarLlamadaFuncion(this);
    }
}
