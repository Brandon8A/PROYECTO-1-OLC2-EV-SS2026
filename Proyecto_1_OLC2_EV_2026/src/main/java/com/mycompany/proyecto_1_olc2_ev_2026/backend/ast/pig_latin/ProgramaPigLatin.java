/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloquePrincipalPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.DefVariablePigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.ImportacionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class ProgramaPigLatin extends ASTNodo {

    private List<ImportacionPigLatin> importaciones;
    private DefVariablePigLatin declaracionesGlobales;
    private BloquePrincipalPigLatin principal;

    public ProgramaPigLatin(
            int linea,
            int columna,
            List<ImportacionPigLatin> importaciones,
            DefVariablePigLatin declaracionesGlobales,
            BloquePrincipalPigLatin principal) {

        super(linea, columna);
        this.importaciones = importaciones;
        this.declaracionesGlobales = declaracionesGlobales;
        this.principal = principal;
    }

    public List<ImportacionPigLatin> getImportaciones() {
        return importaciones;
    }

    public DefVariablePigLatin getDeclaracionesGlobales() {
        return declaracionesGlobales;
    }

    public BloquePrincipalPigLatin getPrincipal() {
        return principal;
    }

    public void accept(VisitanteSemanticoPigLatin visitante) {
        visitante.visitarPrograma(this);
    }
}
