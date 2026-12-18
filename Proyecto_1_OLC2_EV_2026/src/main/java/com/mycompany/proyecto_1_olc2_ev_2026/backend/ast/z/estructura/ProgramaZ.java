/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class ProgramaZ extends EstructuraZ{
    
    private List<PaqueteZ> paquetes;
    private List<ImportacionZ> importaciones;
    private ClaseZ clase;
    
    public ProgramaZ(int linea, int columna, List<PaqueteZ> paquetes, List<ImportacionZ> importaciones, ClaseZ clase) {
        super(linea, columna);
        this.paquetes = paquetes;
        this.importaciones = importaciones;
        this.clase = clase;
    }

    public List<PaqueteZ> getPaquetes() {
        return paquetes;
    }

    public List<ImportacionZ> getImportaciones() {
        return importaciones;
    }

    public ClaseZ getClase() {
        return clase;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarPrograma(this);
    }
    
    
    
}
