/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.TipoDatoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class AsignacionEstructuraPigLatin extends AsignacionPigLatin {

    private String nombre;
    private TipoDatoPigLatin tipoEstructura;
    private List<ExpresionPigLatin> valores;

    public AsignacionEstructuraPigLatin(
            int linea,
            int columna,
            String nombre,
            TipoDatoPigLatin tipoEstructura,
            List<ExpresionPigLatin> valores) {

        super(linea, columna);
        this.nombre = nombre;
        this.tipoEstructura = tipoEstructura;
        this.valores = valores;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoDatoPigLatin getTipoEstructura() {
        return tipoEstructura;
    }

    public List<ExpresionPigLatin> getValores() {
        return valores;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarAsignacionEstructura(this);
    }
}