/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.elegir.Caso;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.elegir.Siempre;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class Elegir extends Instruccion{
    
    private Expresion expresion;
    private List<Caso> casos;
    private Siempre siempre;
    
    public Elegir(int linea, int columna, Expresion expresion, List<Caso> casos, Siempre siempre) {
        super(linea, columna);
        this.expresion = expresion;
        this.casos = casos;
        this.siempre = siempre;
    }

    public Expresion getExpresion() {
        return expresion;
    }

    public List<Caso> getCasos() {
        return casos;
    }

    public Siempre getSiempre() {
        return siempre;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
