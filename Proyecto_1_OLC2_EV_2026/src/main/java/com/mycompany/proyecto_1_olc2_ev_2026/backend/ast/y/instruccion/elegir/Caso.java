/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.elegir;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Bloque;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class Caso extends ASTNodo{
    
    private Expresion expresion;
    private Bloque cuerpo;
    
    public Caso(int linea, int columna, Expresion expresion, Bloque cuerpo) {
        super(linea, columna);
        this.expresion = expresion;
        this.cuerpo = cuerpo;
    }

    public Expresion getExpresion() {
        return expresion;
    }

    public Bloque getCuerpo() {
        return cuerpo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
