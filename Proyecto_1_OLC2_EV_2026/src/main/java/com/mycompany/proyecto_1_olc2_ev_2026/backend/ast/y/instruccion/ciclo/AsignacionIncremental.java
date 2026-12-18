/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Instruccion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class AsignacionIncremental extends Instruccion {
    
    private String variable;
    private String operador;
    
    public AsignacionIncremental(int linea, int columna, String variable, String operador) {
        super(linea, columna);
        this.variable = variable;
        this.operador = operador;
    }
    
    

    public String getVariable() {
        return variable;
    }

    public String getOperador() {
        return operador;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
