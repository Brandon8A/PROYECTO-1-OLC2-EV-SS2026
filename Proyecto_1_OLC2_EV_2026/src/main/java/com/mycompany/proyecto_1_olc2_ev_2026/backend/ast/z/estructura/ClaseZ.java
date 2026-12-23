package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class ClaseZ extends EstructuraZ implements AceptaVisitanteCuartetasZ {

    private String nombre;
    private String clasePadre;
    private List<MiembroClaseZ> miembros;

    public ClaseZ(
            int linea,
            int columna,
            String nombre,
            String clasePadre,
            List<MiembroClaseZ> miembros) {

        super(linea, columna);

        this.nombre = nombre;
        this.clasePadre = clasePadre;
        this.miembros = miembros;
    }

    public String getNombre() {
        return nombre;
    }

    public String getClasePadre() {
        return clasePadre;
    }

    public List<MiembroClaseZ> getMiembros() {
        return miembros;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarClase(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarClase(this);
    }
}
