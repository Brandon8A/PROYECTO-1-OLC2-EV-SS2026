/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.CadenaAccesoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public class AsignacionObjetoPigLatin extends AsignacionPigLatin {

    private CadenaAccesoPigLatin destino;
    private ExpresionPigLatin valor;

    public AsignacionObjetoPigLatin(int linea, int columna, CadenaAccesoPigLatin destino, ExpresionPigLatin valor) {
        super(linea, columna);
        this.destino = destino;
        this.valor = valor;
    }

    public CadenaAccesoPigLatin getDestino() {
        return destino;
    }

    public ExpresionPigLatin getValor() {
        return valor;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarAsignacionObjeto(this);
    }
}