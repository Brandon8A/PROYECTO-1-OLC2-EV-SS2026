/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class AtributoClaseZ extends MiembroClaseZ implements AceptaVisitanteCuartetasZ {

    private String modificadorAcceso;
    private DeclaracionZ declaracion;

    public AtributoClaseZ(int linea, int columna, String modificadorAcceso, DeclaracionZ declaracion) {
        super(linea, columna);
        this.modificadorAcceso = modificadorAcceso;
        this.declaracion = declaracion;
    }

    public String getModificadorAcceso() {
        return modificadorAcceso;
    }

    public DeclaracionZ getDeclaracion() {
        return declaracion;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarAtributoClase(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarAtributoClase(this);
    }
}
