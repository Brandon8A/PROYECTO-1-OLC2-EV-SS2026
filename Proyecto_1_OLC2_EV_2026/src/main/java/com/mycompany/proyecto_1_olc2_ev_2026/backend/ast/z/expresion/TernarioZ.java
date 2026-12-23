package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class TernarioZ extends ExpresionZ implements AceptaVisitanteCuartetasZ {

    private ExpresionZ condicion;
    private ExpresionZ verdadero;
    private ExpresionZ falso;

    public TernarioZ(
            int linea,
            int columna,
            ExpresionZ condicion,
            ExpresionZ verdadero,
            ExpresionZ falso
    ) {
        super(linea, columna);
        this.condicion = condicion;
        this.verdadero = verdadero;
        this.falso = falso;
    }

    public ExpresionZ getCondicion() {
        return condicion;
    }

    public ExpresionZ getVerdadero() {
        return verdadero;
    }

    public ExpresionZ getFalso() {
        return falso;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarTernario(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarTernario(this);
    }
}
