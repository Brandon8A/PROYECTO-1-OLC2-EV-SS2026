/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *Esta clase almacena informacion sobre variables creadas
 * @author brandon
 */
public class DeclararVariable extends Instruccion{
    
    private String tipo;
    private String nombre;
    private Expresion inicializacion;
    
    public DeclararVariable(int linea, int columna, String tipo, String nombre, Expresion inicializacion) {
        super(linea, columna);
        this.tipo = tipo;
        this.nombre = nombre;
        this.inicializacion = inicializacion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public Expresion getInicializacion() {
        return inicializacion;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
