/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoMiembroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class SentenciaLlamadaMiembroZ extends InstruccionZ
        implements AceptaVisitanteCuartetasZ {

    private AccesoMiembroZ acceso;

    public SentenciaLlamadaMiembroZ(
            int linea,
            int columna,
            AccesoMiembroZ acceso) {

        super(linea, columna);
        this.acceso = acceso;
    }

    public AccesoMiembroZ getAcceso() {
        return acceso;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarSentenciaLlamadaMiembro(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarSentenciaLlamadaMiembro(this);
    }
}
