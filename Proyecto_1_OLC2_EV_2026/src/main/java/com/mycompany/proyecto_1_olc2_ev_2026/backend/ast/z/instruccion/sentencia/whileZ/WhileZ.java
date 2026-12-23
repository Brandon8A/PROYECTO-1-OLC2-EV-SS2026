/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.whileZ;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaControlZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class WhileZ extends SentenciaControlZ implements AceptaVisitanteCuartetasZ {

    private ExpresionZ condicion;
    private BloqueZ cuerpo;

    public WhileZ(
            int linea,
            int columna,
            ExpresionZ condicion,
            BloqueZ cuerpo) {

        super(linea, columna);
        this.condicion = condicion;
        this.cuerpo = cuerpo;
    }

    public ExpresionZ getCondicion() {
        return condicion;
    }

    public BloqueZ getCuerpo() {
        return cuerpo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarWhile(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarWhile(this);
    }
}
