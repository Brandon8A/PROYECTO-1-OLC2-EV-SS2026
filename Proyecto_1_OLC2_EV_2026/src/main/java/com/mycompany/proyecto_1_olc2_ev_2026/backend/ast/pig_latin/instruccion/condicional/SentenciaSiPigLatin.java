/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InstruccionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoPigLatin;
import java.util.List;

/**
 *
 * @author brandon
 */
public class SentenciaSiPigLatin extends InstruccionPigLatin {

    private final CondicionalPigLatin condicional;
    private final List<CondicionalAliterSiPigLatin> alternativas;
    private final CondicionalAliterPigLatin alternativaFinal;

    public SentenciaSiPigLatin(
            int linea,
            int columna,
            CondicionalPigLatin condicional,
            List<CondicionalAliterSiPigLatin> alternativas,
            CondicionalAliterPigLatin alternativaFinal) {

        super(linea, columna);
        this.condicional = condicional;
        this.alternativas = alternativas;
        this.alternativaFinal = alternativaFinal;
    }

    public CondicionalPigLatin getCondicional() {
        return condicional;
    }

    public List<CondicionalAliterSiPigLatin> getAlternativas() {
        return alternativas;
    }

    public CondicionalAliterPigLatin getAlternativaFinal() {
        return alternativaFinal;
    }

    @Override
    public void accept(VisitanteSemanticoPigLatin visitante) {
        // visitante.visitarSentenciaSi(this);
    }
}
