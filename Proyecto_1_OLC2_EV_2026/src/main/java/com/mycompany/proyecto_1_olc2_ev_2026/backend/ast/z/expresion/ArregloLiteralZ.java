package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class ArregloLiteralZ extends ExpresionZ {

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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}