/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Bloque;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Instruccion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class Para extends Instruccion{
    
    private ASTNodo inicializacion;
    private Expresion condicion;
    private ASTNodo actualizacion;
    private Bloque cuerpo;
    
    
    public Para(int linea, int columna, ASTNodo inicializacion, Expresion condicion, ASTNodo actualizacion, Bloque cuerpo) {
        super(linea, columna);
        this.inicializacion = inicializacion;
        this.condicion = condicion;
        this.actualizacion = actualizacion;
        this.cuerpo = cuerpo;
    }

    public ASTNodo getInicializacion() {
        return inicializacion;
    }

    public Expresion getCondicion() {
        return condicion;
    }

    public ASTNodo getActualizacion() {
        return actualizacion;
    }

    public Bloque getCuerpo() {
        return cuerpo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
