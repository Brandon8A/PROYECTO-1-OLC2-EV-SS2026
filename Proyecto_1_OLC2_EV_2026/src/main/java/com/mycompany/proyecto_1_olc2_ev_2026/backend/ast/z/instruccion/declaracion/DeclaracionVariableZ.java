/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class DeclaracionVariableZ extends DeclaracionZ implements AceptaVisitanteCuartetasZ {

    private TipoDatoZ tipo;
    private String nombre;
    private ExpresionZ inicializador;

    public DeclaracionVariableZ(int linea, int columna, TipoDatoZ tipo, String nombre, ExpresionZ inicializacion) {
        super(linea, columna);
        this.tipo = tipo;
        this.nombre = nombre;
        this.inicializador = inicializacion;
    }

    public DeclaracionVariableZ(int linea, int columna, TipoDatoZ tipo, String nombre) {
        super(linea, columna);
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public TipoDatoZ getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public ExpresionZ getInicializador() {
        return inicializador;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarDeclaracionVariable(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarDeclaracionVariable(this);
    }

}
