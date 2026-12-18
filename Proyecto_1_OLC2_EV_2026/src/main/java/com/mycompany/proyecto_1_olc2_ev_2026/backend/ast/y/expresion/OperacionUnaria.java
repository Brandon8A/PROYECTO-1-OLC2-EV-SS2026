/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class OperacionUnaria extends Expresion{
    
    private String operador;
    private Expresion operando;
    
    public OperacionUnaria(int linea, int columna, String operador, Expresion operando) {
        super(linea, columna);
        this.operador = operador;
        this.operando = operando;
    }

    public String getOperador() {
        return operador;
    }

    public Expresion getOperando() {
        return operando;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
