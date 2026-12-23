/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class TipoDatoZ extends ASTNodo implements AceptaVisitanteCuartetasZ {

    private String nombre;
    private boolean primitivo;

    public TipoDatoZ(int linea, int columna, String nombre, boolean primitivo) {
        super(linea, columna);
        this.nombre = nombre;
        this.primitivo = primitivo;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isPrimitivo() {
        return primitivo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarTipoDato(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarTipoDato(this);
    }
}
