/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.IdentificadorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaControlZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class SwitchZ extends SentenciaControlZ{
    
    private IdentificadorZ variable;
    private List<CasoZ> casos;
    private DefaultZ defecto;

    public SwitchZ(
            int linea,
            int columna,
            IdentificadorZ variable,
            List<CasoZ> casos,
            DefaultZ defecto) {

        super(linea, columna);
        this.variable = variable;
        this.casos = casos;
        this.defecto = defecto;
    }

    public IdentificadorZ getVariable() {
        return variable;
    }

    public List<CasoZ> getCasos() {
        return casos;
    }

    public DefaultZ getDefecto() {
        return defecto;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
