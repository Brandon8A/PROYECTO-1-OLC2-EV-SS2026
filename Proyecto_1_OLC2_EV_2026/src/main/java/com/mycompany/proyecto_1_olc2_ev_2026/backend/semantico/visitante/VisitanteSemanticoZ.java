/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.AtributoClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ImportacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.PaqueteZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ArregloLiteralZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.IdentificadorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.InstanciaArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.InstanciaObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.LiteralZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.OperacionBinariaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.OperacionUnariaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.TernarioZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoIndiceZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoMiembroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoPropiedadZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.LlamadaMetodoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.AsignacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional.CondicionalZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional.ElseIfZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionVariableZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ConstructorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.FuncionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ParametroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.funcion_especial.ImprimirZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.ContinuarZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.RetornoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaLlamadaMiembroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.do_while.DoWhileZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.forZ.ForZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.CasoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.DefaultZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.RomperZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.SwitchZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.whileZ.WhileZ;

/**
 *
 * @author brandon
 */
public interface VisitanteSemanticoZ {

    void visitarPrograma(ProgramaZ programa);

    void visitarPaquete(PaqueteZ paquete);

    void visitarImportacion(ImportacionZ importacion);

    void visitarClase(ClaseZ clase);

    void visitarAtributoClase(AtributoClaseZ atributo);

    void visitarTipoDato(TipoDatoZ tipo);

    void visitarDeclaracionVariable(DeclaracionVariableZ declaracion);

    void visitarDeclaracionObjeto(DeclaracionObjetoZ declaracion);

    void visitarDeclaracionArreglo(DeclaracionArregloZ declaracion);

    void visitarConstructor(ConstructorZ constructor);

    void visitarParametro(ParametroZ parametro);

    void visitarBloque(BloqueZ bloque);

    void visitarIdentificador(IdentificadorZ identificador);

    void visitarLiteral(LiteralZ literal);

    void visitarOperacionBinaria(OperacionBinariaZ operacion);

    void visitarOperacionUnaria(OperacionUnariaZ operacion);

    void visitarAccesoMiembro(AccesoMiembroZ acceso);

    void visitarArregloLiteral(ArregloLiteralZ arreglo);

    void visitarInstanciaArreglo(InstanciaArregloZ instancia);

    void visitarInstanciaObjeto(InstanciaObjetoZ instancia);

    void visitarAccesoPropiedad(AccesoPropiedadZ acceso);

    void visitarAccesoIndice(AccesoIndiceZ acceso);

    void visitarLlamadaMetodo(LlamadaMetodoZ llamada);

    void visitarFuncion(FuncionZ funcion);

    void visitarImprimir(ImprimirZ imprimir);

    void visitarTernario(TernarioZ ternario);

    void visitarSentenciaLlamadaMiembro(SentenciaLlamadaMiembroZ sentencia);

    void visitarCondicional(CondicionalZ condicional);

    void visitarElseIf(ElseIfZ elseIf);

    void visitarAsignacion(AsignacionZ asignacion);

    void visitarWhile(WhileZ ciclo);

    void visitarDoWhile(DoWhileZ ciclo);

    void visitarFor(ForZ ciclo);

    void visitarRomper(RomperZ sentencia);

    void visitarContinuar(ContinuarZ sentencia);

    void visitarRetorno(RetornoZ sentencia);

    void visitarSwitch(SwitchZ sentencia);

    void visitarCaso(CasoZ caso);

    void visitarDefault(DefaultZ defecto);

}
