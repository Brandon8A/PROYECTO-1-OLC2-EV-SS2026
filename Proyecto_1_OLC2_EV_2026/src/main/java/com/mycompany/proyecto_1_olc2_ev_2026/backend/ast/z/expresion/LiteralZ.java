package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class LiteralZ extends ExpresionZ implements AceptaVisitanteCuartetasZ {

    private Object valor;
    private String tipo;

    public LiteralZ(int linea, int columna, Object valor, String tipo) {
        super(linea, columna);
        this.valor = valor;
        this.tipo = tipo;
    }

    public Object getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarLiteral(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarLiteral(this);
    }
}
