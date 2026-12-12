/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;

/**
 *
 * @author brandon
 */
public abstract class Instruccion extends ASTNodo {
    
    public Instruccion(int linea, int columna) {
        super(linea, columna);
    }
    
}
