/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

/**
 *
 * @author brandon
 */
public class BloqueZ extends ASTNodo {

    private List<InstruccionZ> instrucciones;

    public BloqueZ(int linea, int columna, List<InstruccionZ> instrucciones) {
        super(linea, columna);
        this.instrucciones = instrucciones;
    }

    public List<InstruccionZ> getInstrucciones() {
        return instrucciones;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarBloque(this);
    }
}
