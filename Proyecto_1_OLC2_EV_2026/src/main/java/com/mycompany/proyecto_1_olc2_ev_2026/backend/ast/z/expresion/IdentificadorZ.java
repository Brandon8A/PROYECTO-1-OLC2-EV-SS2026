package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;

public class IdentificadorZ extends ExpresionZ implements AceptaVisitanteCuartetasZ{

    private String nombre;

    public IdentificadorZ(int linea, int columna, String nombre) {
        super(linea, columna);
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarIdentificador(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarIdentificador(this);
    }
}
