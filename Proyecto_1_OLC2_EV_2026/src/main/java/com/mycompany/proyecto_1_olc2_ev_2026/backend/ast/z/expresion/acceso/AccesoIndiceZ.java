package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class AccesoIndiceZ extends AccesoZ implements AceptaVisitanteCuartetasZ {

    private ExpresionZ indice;

    public AccesoIndiceZ(int linea, int columna, ExpresionZ indice) {
        super(linea, columna);
        this.indice = indice;
    }

    public ExpresionZ getIndice() {
        return indice;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarAccesoIndice(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarAccesoIndice(this);
    }
}
