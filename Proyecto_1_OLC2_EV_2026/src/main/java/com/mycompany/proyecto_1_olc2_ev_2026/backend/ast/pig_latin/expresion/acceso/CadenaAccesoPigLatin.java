/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class CadenaAccesoPigLatin extends ExpresionPigLatin {

    private String nombreBase;
    private List<AccesoDatosPigLatin> accesos;

    public CadenaAccesoPigLatin(int linea, int columna,
            String nombreBase,
            List<AccesoDatosPigLatin> accesos) {
        super(linea, columna);
        this.nombreBase = nombreBase;
        this.accesos = accesos;
    }

    public String getNombreBase() {
        return nombreBase;
    }

    public List<AccesoDatosPigLatin> getAccesos() {
        return accesos;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarCadenaAcceso(this);
    }
}