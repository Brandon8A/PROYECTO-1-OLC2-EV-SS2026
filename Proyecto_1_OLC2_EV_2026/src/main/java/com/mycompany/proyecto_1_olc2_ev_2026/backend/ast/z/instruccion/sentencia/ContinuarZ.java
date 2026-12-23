/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class ContinuarZ extends InstruccionZ implements AceptaVisitanteCuartetasZ {

    public ContinuarZ(int linea, int columna) {
        super(linea, columna);
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarContinuar(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarContinuar(this);
    }
}
