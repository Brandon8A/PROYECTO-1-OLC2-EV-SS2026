/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;

/**
 *
 * @author brandon
 */
public class DefaultZ extends ASTNodo {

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
}
