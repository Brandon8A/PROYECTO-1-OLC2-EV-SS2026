/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import java.util.List;

/**
 *
 * @author brandon
 */
public class DefVariablePigLatin extends ASTNodo {

    private List<ASTNodo> declaraciones;

    public DefVariablePigLatin(int linea, int columna, List<ASTNodo> declaraciones) {
        super(linea, columna);
        this.declaraciones = declaraciones;
    }

    public List<ASTNodo> getDeclaraciones() {
        return declaraciones;
    }
}
