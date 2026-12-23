/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class ProgramaZ extends EstructuraZ implements AceptaVisitanteCuartetasZ {

    private List<PaqueteZ> paquetes;
    private List<ImportacionZ> importaciones;
    private List<ClaseZ> clases;

    public ProgramaZ(
            int linea,
            int columna,
            List<PaqueteZ> paquetes,
            List<ImportacionZ> importaciones,
            List<ClaseZ> clases) {

        super(linea, columna);

        this.paquetes = paquetes;
        this.importaciones = importaciones;
        this.clases = clases;
    }

    public List<PaqueteZ> getPaquetes() {
        return paquetes;
    }

    public List<ImportacionZ> getImportaciones() {
        return importaciones;
    }

    public List<ClaseZ> getClases() {
        return clases;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarPrograma(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarPrograma(this);
    }
}
