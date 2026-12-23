package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class InstanciaObjetoZ extends ExpresionZ implements AceptaVisitanteCuartetasZ {

    private TipoDatoZ tipo;
    private List<ExpresionZ> argumentos;

    public InstanciaObjetoZ(
            int linea,
            int columna,
            TipoDatoZ tipo,
            List<ExpresionZ> argumentos) {

        super(linea, columna);
        this.tipo = tipo;
        this.argumentos = argumentos;
    }

    public TipoDatoZ getTipo() {
        return tipo;
    }

    public List<ExpresionZ> getArgumentos() {
        return argumentos;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarInstanciaObjeto(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarInstanciaObjeto(this);
    }
}
