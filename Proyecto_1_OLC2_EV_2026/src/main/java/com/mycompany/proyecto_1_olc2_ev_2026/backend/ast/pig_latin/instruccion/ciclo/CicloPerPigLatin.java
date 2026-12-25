/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionPrimitivaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloqueInstruccionesPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InstruccionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class CicloPerPigLatin extends InstruccionPigLatin {

    private final ASTNodo inicializacion;
    private final ExpresionPigLatin condicion;
    private final AsignacionPrimitivaPigLatin incremento;
    private final BloqueInstruccionesPigLatin bloque;

    public CicloPerPigLatin(
            int linea,
            int columna,
            ASTNodo inicializacion,
            ExpresionPigLatin condicion,
            AsignacionPrimitivaPigLatin incremento,
            BloqueInstruccionesPigLatin bloque) {

        super(linea, columna);
        this.inicializacion = inicializacion;
        this.condicion = condicion;
        this.incremento = incremento;
        this.bloque = bloque;
    }

    public ASTNodo getInicializacion() {
        return inicializacion;
    }

    public ExpresionPigLatin getCondicion() {
        return condicion;
    }

    public AsignacionPrimitivaPigLatin getIncremento() {
        return incremento;
    }

    public BloqueInstruccionesPigLatin getBloque() {
        return bloque;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarCicloPer(this);
    }
}
