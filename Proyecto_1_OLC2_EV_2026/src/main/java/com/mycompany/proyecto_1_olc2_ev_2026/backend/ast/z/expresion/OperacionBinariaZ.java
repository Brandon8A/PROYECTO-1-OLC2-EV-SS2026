package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class OperacionBinariaZ extends ExpresionZ implements AceptaVisitanteCuartetasZ {

    private ExpresionZ izquierda;
    private String operador;
    private ExpresionZ derecha;

    public OperacionBinariaZ(
            int linea,
            int columna,
            ExpresionZ izquierda,
            String operador,
            ExpresionZ derecha
    ) {
        super(linea, columna);
        this.izquierda = izquierda;
        this.operador = operador;
        this.derecha = derecha;
    }

    public ExpresionZ getIzquierda() {
        return izquierda;
    }

    public String getOperador() {
        return operador;
    }

    public ExpresionZ getDerecha() {
        return derecha;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarOperacionBinaria(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarOperacionBinaria(this);
    }
}
