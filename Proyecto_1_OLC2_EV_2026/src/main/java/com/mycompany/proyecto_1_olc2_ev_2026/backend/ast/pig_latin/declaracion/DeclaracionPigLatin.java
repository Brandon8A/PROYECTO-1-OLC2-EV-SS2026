/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;

/**
 *
 * @author brandon
 */
public abstract class DeclaracionPigLatin extends ASTNodo {

    public DeclaracionPigLatin(int linea, int columna) {
        super(linea, columna);
    }
    
    public abstract void accept(VisitanteSemanticoPigLatin visitante);
}
