package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class OperacionUnariaZ extends ExpresionZ implements AceptaVisitanteCuartetasZ {

    private String operador;
    private ExpresionZ expresion;

    public OperacionUnariaZ(
            int linea,
            int columna,
            String operador,
            ExpresionZ expresion
    ) {
        super(linea, columna);
        this.operador = operador;
        this.expresion = expresion;
    }

    public String getOperador() {
        return operador;
    }

    public ExpresionZ getExpresion() {
        return expresion;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarOperacionUnaria(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarOperacionUnaria(this);
    }
}
