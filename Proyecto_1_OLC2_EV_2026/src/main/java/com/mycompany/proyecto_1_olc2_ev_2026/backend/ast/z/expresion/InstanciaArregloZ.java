package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class InstanciaArregloZ extends ExpresionZ {

    private TipoDatoZ tipo;
    private List<ExpresionZ> dimensiones;

    public InstanciaArregloZ(
            int linea,
            int columna,
            TipoDatoZ tipo,
            List<ExpresionZ> dimensiones) {

        super(linea, columna);
        this.tipo = tipo;
        this.dimensiones = dimensiones;
    }

    public TipoDatoZ getTipo() {
        return tipo;
    }

    public List<ExpresionZ> getDimensiones() {
        return dimensiones;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}