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
public class AtributoEstructura extends ASTNodo{
    
    private String tipoEstructura;
    private String nombre;
    
    public AtributoEstructura(int linea, int columna, String tipoEstructura, String nombre) {
        super(linea, columna);
        this.tipoEstructura = tipoEstructura;
        this.nombre = nombre;
    }

    public String getTipoEstructura() {
        return tipoEstructura;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
