/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class CasoZ extends ASTNodo implements AceptaVisitanteCuartetasZ {

    private ExpresionZ valor;
    private BloqueZ bloque;
    private RomperZ romper;

    public CasoZ(
            int linea,
            int columna,
            ExpresionZ valor,
            BloqueZ bloque,
            RomperZ romper) {

        super(linea, columna);
        this.valor = valor;
        this.bloque = bloque;
        this.romper = romper;
    }

    public ExpresionZ getValor() {
        return valor;
    }

    public BloqueZ getBloque() {
        return bloque;
    }

    public RomperZ getRomper() {
        return romper;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarCaso(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarCaso(this);
    }
}
