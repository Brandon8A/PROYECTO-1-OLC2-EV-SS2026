package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class AsignacionZ extends InstruccionZ implements AceptaVisitanteCuartetasZ {

    private ExpresionZ destino;
    private String operador;
    private ExpresionZ valor;

    public AsignacionZ(
            int linea,
            int columna,
            ExpresionZ destino,
            String operador,
            ExpresionZ valor) {

        super(linea, columna);
        this.destino = destino;
        this.operador = operador;
        this.valor = valor;
    }

    public ExpresionZ getDestino() {
        return destino;
    }

    public String getOperador() {
        return operador;
    }

    public ExpresionZ getValor() {
        return valor;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarAsignacion(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarAsignacion(this);
    }
}
