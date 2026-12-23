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
public class DeclaracionArregloZ extends DeclaracionZ implements AceptaVisitanteCuartetasZ {

    private TipoDatoZ tipo;
    private String nombre;
    private int dimensiones;
    private ExpresionZ inicializador;

    public DeclaracionArregloZ(int linea, int columna, TipoDatoZ tipo, String nombre, int dimensiones, ExpresionZ inicializador) {
        super(linea, columna);
        this.tipo = tipo;
        this.nombre = nombre;
        this.dimensiones = dimensiones;
        this.inicializador = inicializador;
    }

    public DeclaracionArregloZ(int linea, int columna, TipoDatoZ tipo, String nombre, int dimensiones) {
        super(linea, columna);
        this.tipo = tipo;
        this.nombre = nombre;
        this.dimensiones = dimensiones;
    }

    public TipoDatoZ getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDimensiones() {
        return dimensiones;
    }

    public ExpresionZ getInicializador() {
        return inicializador;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarDeclaracionArreglo(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarDeclaracionArreglo(this);
    }
}
