package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class ArregloLiteralZ extends ExpresionZ implements AceptaVisitanteCuartetasZ {

    private List<ExpresionZ> elementos;

    public ArregloLiteralZ(
            int linea,
            int columna,
            List<ExpresionZ> elementos) {

        super(linea, columna);
        this.elementos = elementos;
    }

    public List<ExpresionZ> getElementos() {
        return elementos;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarArregloLiteral(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarArregloLiteral(this);
    }
}