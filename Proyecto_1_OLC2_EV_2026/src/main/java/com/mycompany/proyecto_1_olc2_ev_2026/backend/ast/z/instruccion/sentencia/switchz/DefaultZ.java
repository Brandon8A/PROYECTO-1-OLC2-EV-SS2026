/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class DefaultZ extends ASTNodo implements AceptaVisitanteCuartetasZ {

    private BloqueZ bloque;
    private RomperZ romper;

    public DefaultZ(
            int linea,
            int columna,
            BloqueZ bloque,
            RomperZ romper) {

        super(linea, columna);
        this.bloque = bloque;
        this.romper = romper;
    }

    public BloqueZ getBloque() {
        return bloque;
    }

    public RomperZ getRomper() {
        return romper;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarDefault(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarDefault(this);
    }
}
