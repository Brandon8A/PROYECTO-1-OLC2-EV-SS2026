/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.forZ;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaControlZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class ForZ extends SentenciaControlZ implements AceptaVisitanteCuartetasZ {

    private InstruccionZ inicializacion;
    private ExpresionZ condicion;
    private InstruccionZ incremento;
    private BloqueZ cuerpo;

    public ForZ(
            int linea,
            int columna,
            InstruccionZ inicializacion,
            ExpresionZ condicion,
            InstruccionZ incremento,
            BloqueZ cuerpo) {

        super(linea, columna);
        this.inicializacion = inicializacion;
        this.condicion = condicion;
        this.incremento = incremento;
        this.cuerpo = cuerpo;
    }

    public InstruccionZ getInicializacion() {
        return inicializacion;
    }

    public ExpresionZ getCondicion() {
        return condicion;
    }

    public InstruccionZ getIncremento() {
        return incremento;
    }

    public BloqueZ getCuerpo() {
        return cuerpo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarFor(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarFor(this);
    }
}
