/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Bloque;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Instruccion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class HacerMientras extends Instruccion{
    
    private Expresion condicion;
    private Bloque cuerpo;
    
    public HacerMientras(int linea, int columna, Expresion condicion, Bloque cuerpo) {
        super(linea, columna);
        this.condicion = condicion;
        this.cuerpo = cuerpo;
    }

    public Expresion getCondicion() {
        return condicion;
    }

    public Bloque getCuerpo() {
        return cuerpo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
