/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.funcion.Funcion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class Programa extends ASTNodo {

    private List<ASTNodo> estructuras;
    private List<Funcion> funciones;

    public Programa(
            int linea,
            int columna,
            List<ASTNodo> estructuras,
            List<Funcion> funciones) {

        super(linea, columna);
        this.estructuras = estructuras;
        this.funciones = funciones;
    }

    public List<ASTNodo> getEstructuras() {
        return estructuras;
    }

    public List<Funcion> getFunciones() {
        return funciones;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
