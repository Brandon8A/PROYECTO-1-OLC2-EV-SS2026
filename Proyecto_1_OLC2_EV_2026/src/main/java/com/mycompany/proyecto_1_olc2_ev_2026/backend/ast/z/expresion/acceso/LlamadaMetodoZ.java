package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class LlamadaMetodoZ extends AccesoZ {

    private List<ExpresionZ> argumentos;

    public LlamadaMetodoZ(
            int linea,
            int columna,
            List<ExpresionZ> argumentos
    ) {
        super(linea, columna);
        this.argumentos = argumentos;
    }

    public List<ExpresionZ> getArgumentos() {
        return argumentos;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarLlamadaMetodo(this);
    }
}
