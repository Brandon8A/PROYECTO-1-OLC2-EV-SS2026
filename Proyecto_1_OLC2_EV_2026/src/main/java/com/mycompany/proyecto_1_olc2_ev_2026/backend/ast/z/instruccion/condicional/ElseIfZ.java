/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class ElseIfZ extends ASTNodo implements AceptaVisitanteCuartetasZ {

    private ExpresionZ condicion;
    private BloqueZ bloque;

    public ElseIfZ(
            int linea,
            int columna,
            ExpresionZ condicion,
            BloqueZ bloque) {

        super(linea, columna);
        this.condicion = condicion;
        this.bloque = bloque;
    }

    public ExpresionZ getCondicion() {
        return condicion;
    }

    public BloqueZ getBloque() {
        return bloque;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarElseIf(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarElseIf(this);
    }

}
