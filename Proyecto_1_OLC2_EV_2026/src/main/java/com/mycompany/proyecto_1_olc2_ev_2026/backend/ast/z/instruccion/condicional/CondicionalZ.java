/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaControlZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class CondicionalZ extends SentenciaControlZ {

    private ExpresionZ condicion;
    private BloqueZ bloqueIf;
    private List<ElseIfZ> ramasElseIf;
    private BloqueZ bloqueElse;

    public CondicionalZ(
            int linea,
            int columna,
            ExpresionZ condicion,
            BloqueZ bloqueIf,
            List<ElseIfZ> ramasElseIf,
            BloqueZ bloqueElse) {

        super(linea, columna);
        this.condicion = condicion;
        this.bloqueIf = bloqueIf;
        this.ramasElseIf = ramasElseIf;
        this.bloqueElse = bloqueElse;
    }

    public ExpresionZ getCondicion() {
        return condicion;
    }

    public BloqueZ getBloqueIf() {
        return bloqueIf;
    }

    public List<ElseIfZ> getRamasElseIf() {
        return ramasElseIf;
    }

    public BloqueZ getBloqueElse() {
        return bloqueElse;
    }   

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}