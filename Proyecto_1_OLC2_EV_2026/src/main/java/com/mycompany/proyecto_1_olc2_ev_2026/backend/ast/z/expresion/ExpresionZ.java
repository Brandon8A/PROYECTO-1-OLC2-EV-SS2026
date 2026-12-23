package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public abstract class ExpresionZ extends ASTNodo {

    public ExpresionZ(int linea, int columna) {
        super(linea, columna);
    }
    
    public abstract void accept(VisitanteSemanticoZ visitante);

}