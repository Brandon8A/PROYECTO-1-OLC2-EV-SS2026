/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.objeto.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.*;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.*;

/**
 *
 * @author brandon
 */
public interface VisitanteSemanticoPigLatin {

    void visitarPrograma(ProgramaPigLatin nodo);

    void visitarImportacion(ImportacionPigLatin nodo);

    void visitarDefVariable(DefVariablePigLatin nodo);

    void visitarBloquePrincipal(BloquePrincipalPigLatin nodo);

    void visitarBloqueInstrucciones(BloqueInstruccionesPigLatin nodo);

    void visitarTipoDato(TipoDatoPigLatin nodo);

    void visitarDeclaracionVariable(DeclaracionVariablePigLatin nodo);

    void visitarDeclaracionArreglo(DeclaracionArregloPigLatin nodo);

    void visitarDeclaracionObjeto(DeclaracionObjetoPigLatin nodo);

    void visitarDeclaracionPrimitiva(DeclaracionPrimitivaPigLatin nodo);

    void visitarDeclaracionArregloInicializado(DeclaracionArregloInicializadoPigLatin nodo);

    void visitarAsignacionPrimitiva(AsignacionPrimitivaPigLatin nodo);

    void visitarAsignacionArreglo(AsignacionArregloPigLatin nodo);

    void visitarAsignacionObjeto(AsignacionObjetoPigLatin nodo);

    void visitarAsignacionEstructura(AsignacionEstructuraPigLatin nodo);

    void visitarLiteral(LiteralPigLatin nodo);

    void visitarVariable(VariablePigLatin nodo);

    void visitarPosicionArreglo(PosicionArregloPigLatin nodo);

    void visitarOperacionBinaria(OperacionBinariaPigLatin nodo);

    void visitarOperacionUnaria(OperacionUnariaPigLatin nodo);

    void visitarValoresEstructura(ValoresEstructuraPigLatin nodo);

    void visitarLlamadaFuncion(LlamadaFuncionPigLatin nodo);

    void visitarInstanciaObjeto(InstanciaObjetoPigLatin nodo);

    void visitarAccesoPropiedad(AccesoPropiedadPigLatin nodo);

    void visitarAccesoMetodo(AccesoMetodoPigLatin nodo);

    void visitarAccesoArreglo(AccesoArregloPigLatin nodo);

    void visitarCadenaAcceso(CadenaAccesoPigLatin nodo);

    void visitarLeerTexto(LeerTextoPigLatin nodo);

    void visitarImprimirTexto(ImprimirTextoPigLatin nodo);

    void visitarInterrupcion(InterrupcionPigLatin nodo);

    void visitarSentenciaLlamada(SentenciaLlamadaPigLatin nodo);

    void visitarSentenciaSi(SentenciaSiPigLatin nodo);

    void visitarCondicional(CondicionalPigLatin nodo);

    void visitarCondicionalAliterSi(CondicionalAliterSiPigLatin nodo);

    void visitarCondicionalAliter(CondicionalAliterPigLatin nodo);

    void visitarCicloDum(CicloDumPigLatin nodo);

    void visitarCicloFacereDum(CicloFacereDumPigLatin nodo);

    void visitarCicloPer(CicloPerPigLatin nodo);

}