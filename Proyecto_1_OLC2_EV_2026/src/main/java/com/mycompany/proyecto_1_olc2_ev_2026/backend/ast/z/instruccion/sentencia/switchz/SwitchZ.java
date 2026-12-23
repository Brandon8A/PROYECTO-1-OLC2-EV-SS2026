/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.IdentificadorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaControlZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class SwitchZ extends SentenciaControlZ implements AceptaVisitanteCuartetasZ {

    private ExpresionZ expresion;
    private List<CasoZ> casos;
    private DefaultZ defecto;

    public SwitchZ(
            int linea,
            int columna,
            ExpresionZ expresion,
            List<CasoZ> casos,
            DefaultZ defecto) {

        super(linea, columna);
        this.expresion = expresion;
        this.casos = casos;
        this.defecto = defecto;
    }

    public ExpresionZ getExpresion() {
        return expresion;
    }

    public List<CasoZ> getCasos() {
        return casos;
    }

    public DefaultZ getDefecto() {
        return defecto;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarSwitch(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarSwitch(this);
    }
}
