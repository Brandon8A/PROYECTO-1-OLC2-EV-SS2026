/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.estructura;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class AtributoPrimitivo extends ASTNodo{
    
    private String tipo;
    private String nombre;
    
    public AtributoPrimitivo(int linea, int columna, String tipo, String nombre) {
        super(linea, columna);
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
