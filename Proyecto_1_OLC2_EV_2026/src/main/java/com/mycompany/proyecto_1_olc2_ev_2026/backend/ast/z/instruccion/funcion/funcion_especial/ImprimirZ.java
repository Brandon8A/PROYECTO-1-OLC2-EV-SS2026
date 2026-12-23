/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.funcion_especial;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class ImprimirZ extends InstruccionZ
        implements AceptaVisitanteCuartetasZ {

    private ExpresionZ expresion;
    private boolean saltoLinea;

    public ImprimirZ(
            int linea,
            int columna,
            ExpresionZ expresion,
            boolean saltoLinea) {

        super(linea, columna);

        this.expresion = expresion;
        this.saltoLinea = saltoLinea;
    }

    public ExpresionZ getExpresion() {
        return expresion;
    }

    public boolean isSaltoLinea() {
        return saltoLinea;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarImprimir(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarImprimir(this);
    }
}
