/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.do_while;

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
public class DoWhileZ extends SentenciaControlZ implements AceptaVisitanteCuartetasZ {

    private BloqueZ cuerpo;
    private ExpresionZ condicion;

    public DoWhileZ(
            int linea,
            int columna,
            BloqueZ cuerpo,
            ExpresionZ condicion) {

        super(linea, columna);
        this.cuerpo = cuerpo;
        this.condicion = condicion;
    }

    public BloqueZ getCuerpo() {
        return cuerpo;
    }

    public ExpresionZ getCondicion() {
        return condicion;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarDoWhile(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarDoWhile(this);
    }
}
