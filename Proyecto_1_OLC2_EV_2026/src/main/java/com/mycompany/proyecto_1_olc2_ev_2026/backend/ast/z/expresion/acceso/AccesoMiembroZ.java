package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class AccesoMiembroZ extends ExpresionZ {

    private ExpresionZ base;
    private List<AccesoZ> accesos;

    public AccesoMiembroZ(
            int linea,
            int columna,
            ExpresionZ base,
            List<AccesoZ> accesos
    ) {
        super(linea, columna);
        this.base = base;
        this.accesos = accesos;
    }

    public ExpresionZ getBase() {
        return base;
    }

    public List<AccesoZ> getAccesos() {
        return accesos;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarAccesoMiembro(this);
    }
}
