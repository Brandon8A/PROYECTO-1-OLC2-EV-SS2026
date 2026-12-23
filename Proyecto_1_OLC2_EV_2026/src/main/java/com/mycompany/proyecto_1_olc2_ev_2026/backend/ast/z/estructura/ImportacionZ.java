/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

/**
 *
 * @author brandon
 */
public class ImportacionZ extends EstructuraZ implements AceptaVisitanteCuartetasZ {

    private String ruta;

    public ImportacionZ(int linea, int columna, String ruta) {
        super(linea, columna);
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarImportacion(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarImportacion(this);
    }
}
