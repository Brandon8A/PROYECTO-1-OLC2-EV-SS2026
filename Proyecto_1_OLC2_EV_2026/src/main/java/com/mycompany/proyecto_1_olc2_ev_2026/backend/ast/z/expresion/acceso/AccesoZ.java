package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public abstract class AccesoZ extends ASTNodo {

    public AccesoZ(int linea, int columna) {
        super(linea, columna);
    }
    
    public abstract void accept(VisitanteSemanticoZ visitante);
}