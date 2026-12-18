/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Instruccion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *Esta clase esta pensada para que represente bloques de codigo
 * Este bloque de codigo puede tener funciones, ciclos, condiciones
 * @author brandon
 */
public class Bloque extends ASTNodo{
    
    //Al ser un bloque de codigo va a almacenar varias instrucciones en una porcion de codigo (bloque)
    private List<Instruccion> instrucciones;
    
    public Bloque(int linea, int columna, List<Instruccion> instrucciones) {
        super(linea, columna);
        this.instrucciones = instrucciones;
    }

    public List<Instruccion> getInstrucciones() {
        return instrucciones;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
