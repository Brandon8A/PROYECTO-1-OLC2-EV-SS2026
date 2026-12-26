/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.vista;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.ProgramaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionArregloPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionEstructuraPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionObjetoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionPrimitivaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.DeclaracionArregloInicializadoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.DeclaracionArregloPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.DeclaracionObjetoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.DeclaracionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.DeclaracionPrimitivaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.declaracion.DeclaracionVariablePigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloqueInstruccionesPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.BloquePrincipalPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.DefVariablePigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.ImportacionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.estructura.TipoDatoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ExpresionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.LiteralPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.LlamadaFuncionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.OperacionBinariaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.OperacionUnariaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.PosicionArregloPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.ValoresEstructuraPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.VariablePigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.AccesoArregloPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.AccesoDatosPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.AccesoMetodoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.AccesoPropiedadPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.acceso.CadenaAccesoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.objeto.InstanciaObjetoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ImprimirTextoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InstruccionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.InterrupcionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.LeerTextoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.SentenciaLlamadaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.CicloDumPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.CicloFacereDumPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.CicloPerPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.CondicionalAliterPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.CondicionalAliterSiPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.CondicionalPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.SentenciaSiPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Bloque;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.estructura.Estructura;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.funcion.Funcion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Programa;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.estructura.AtributoArreglo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.estructura.AtributoEstructura;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.estructura.AtributoPrimitivo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Expresion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Literal;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.OperacionAritmetica;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.OperacionLogica;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.OperacionRelacional;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.OperacionUnaria;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.expresion.Variable;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.funcion.Parametro;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Asignacion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.condicional.Condicional;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.condicional.Contrario;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.DeclararVariable;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Elegir;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Imprimir;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Instruccion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo.Para;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.condicional.RamaCondicional;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Retornar;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.Romper;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo.AsignacionIncremental;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo.HacerMientras;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.ciclo.MientrasHacer;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.elegir.Caso;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.instruccion.elegir.Siempre;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.AtributoClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.EstructuraZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ImportacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.MiembroClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.PaqueteZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
//import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.AccesoMiembroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ArregloLiteralZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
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
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.LlamadaMetodoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.AsignacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional.CondicionalZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional.ElseIfZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionVariableZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ConstructorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.FuncionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ParametroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.ContinuarZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.RetornoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.do_while.DoWhileZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.forZ.ForZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.CasoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.DefaultZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.RomperZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.SwitchZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.whileZ.WhileZ;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 *
 * @author brandon
 */
public class ASTGraphviz {

    private StringBuilder dot;
    private int contador;

    /**
     * Genera la representación DOT del AST.
     */
    public String generar(ASTNodo raiz) {
        dot = new StringBuilder();
        contador = 0;
        dot.append("digraph AST {\n");
        dot.append("  graph [rankdir=TB, bgcolor=\"white\"];\n");
        dot.append("  node [shape=box, style=\"rounded,filled\", ")
                .append("fontname=\"Arial\", fontsize=10];\n");
        dot.append("  edge [color=\"#64748b\"];\n");
        if (raiz != null) {
            recorrer(raiz);
        }
        dot.append("}\n");
        return dot.toString();
    }

    /**
     * Recorre un nodo, crea su representacion y visita sus hijos Retorna el
     * identificador DOT asignado al nodo
     */
    private int recorrer(ASTNodo nodo) {
        if (nodo == null) {
            return -1;
        }
        int id = contador++;
        String etiqueta = obtenerEtiqueta(nodo);
        String color = obtenerColor(nodo);
        dot.append("  n").append(id)
                .append(" [label=\"").append(escapar(etiqueta))
                .append("\", fillcolor=\"").append(color)
                .append("\"];\n");

        // ESTRUCTURAS PRINCIPALES DE PIGLATIN
        if (nodo instanceof ProgramaPigLatin programa) {

            for (ImportacionPigLatin importacion : programa.getImportaciones()) {
                agregarHijo(importacion, id);
            }

            agregarHijo(programa.getDeclaracionesGlobales(), id);
            agregarHijo(programa.getPrincipal(), id);

        } else if (nodo instanceof DefVariablePigLatin declaraciones) {

            for (ASTNodo declaracion : declaraciones.getDeclaraciones()) {
                agregarHijo(declaracion, id);
            }

        } else if (nodo instanceof BloquePrincipalPigLatin bloque) {

            for (InstruccionPigLatin instruccion : bloque.getInstrucciones()) {
                agregarHijo(instruccion, id);
            }

        } else if (nodo instanceof BloqueInstruccionesPigLatin bloque) {

            for (InstruccionPigLatin instruccion : bloque.getInstrucciones()) {
                agregarHijo(instruccion, id);
            }

        }
        // DECLARACIONES DE PIGLATIN
        if (nodo instanceof DeclaracionVariablePigLatin declaracion) {

            agregarHijo(declaracion.getTipoDato(), id);

        } else if (nodo instanceof DeclaracionArregloPigLatin declaracion) {

            agregarHijo(declaracion.getTipoDato(), id);

            for (ExpresionPigLatin dimension : declaracion.getDimensiones()) {
                agregarHijo(dimension, id);
            }

        } else if (nodo instanceof DeclaracionObjetoPigLatin declaracion) {

            agregarHijo(declaracion.getTipoDato(), id);
            agregarHijo(declaracion.getInstancia(), id);

        } else if (nodo instanceof DeclaracionPrimitivaPigLatin declaracion) {

            agregarHijo(declaracion.getTipoDato(), id);
            agregarHijo(declaracion.getValor(), id);

        } else if (nodo instanceof DeclaracionArregloInicializadoPigLatin declaracion) {

            agregarHijo(declaracion.getTipoDato(), id);

            for (ExpresionPigLatin dimension : declaracion.getDimensiones()) {
                agregarHijo(dimension, id);
            }

            for (ExpresionPigLatin valor : declaracion.getValores()) {
                agregarHijo(valor, id);
            }

// ASIGNACIONES DE PIGLATIN
        } else if (nodo instanceof AsignacionPrimitivaPigLatin asignacion) {
            agregarHijo(asignacion.getValor(), id);
        } else if (nodo instanceof AsignacionArregloPigLatin asignacion) {
            if (asignacion.getDimensiones() != null) {
                for (ExpresionPigLatin dimension : asignacion.getDimensiones()) {
                    agregarHijo(dimension, id);
                }
            }
            if (asignacion.getValores() != null) {
                for (ExpresionPigLatin valor : asignacion.getValores()) {
                    agregarHijo(valor, id);
                }
            }

            agregarHijo(asignacion.getValor(), id);

        } else if (nodo instanceof AsignacionObjetoPigLatin asignacion) {

            agregarHijo(asignacion.getDestino(), id);
            agregarHijo(asignacion.getValor(), id);

        } else if (nodo instanceof AsignacionEstructuraPigLatin asignacion) {

            agregarHijo(asignacion.getTipoEstructura(), id);

            for (ExpresionPigLatin valor : asignacion.getValores()) {
                agregarHijo(valor, id);
            }
            // EXPRESIONES DE PIGLATIN
        } else if (nodo instanceof OperacionBinariaPigLatin operacion) {

            agregarHijo(operacion.getIzquierda(), id);
            agregarHijo(operacion.getDerecha(), id);

        } else if (nodo instanceof OperacionUnariaPigLatin operacion) {

            agregarHijo(operacion.getExpresion(), id);

        } else if (nodo instanceof ValoresEstructuraPigLatin valores) {

            for (ExpresionPigLatin valor : valores.getValores()) {
                agregarHijo(valor, id);
            }

        } else if (nodo instanceof LlamadaFuncionPigLatin llamada) {

            for (ExpresionPigLatin argumento : llamada.getArgumentos()) {
                agregarHijo(argumento, id);
            }

        } else if (nodo instanceof InstanciaObjetoPigLatin instancia) {

            agregarHijo(instancia.getTipoObjeto(), id);

            for (ExpresionPigLatin argumento : instancia.getArgumentos()) {
                agregarHijo(argumento, id);
            }

        } else if (nodo instanceof PosicionArregloPigLatin posicion) {

            for (ExpresionPigLatin indice : posicion.getIndices()) {
                agregarHijo(indice, id);
            }

        } else if (nodo instanceof CadenaAccesoPigLatin acceso) {

            for (AccesoDatosPigLatin elemento : acceso.getAccesos()) {
                agregarHijo(elemento, id);
            }

        } else if (nodo instanceof AccesoMetodoPigLatin metodo) {

            for (ExpresionPigLatin argumento : metodo.getArgumentos()) {
                agregarHijo(argumento, id);
            }

        } else if (nodo instanceof AccesoArregloPigLatin arreglo) {

            for (ExpresionPigLatin indice : arreglo.getIndices()) {
                agregarHijo(indice, id);
            }
        }

        // Programa -> Estructuras y funciones
        if (nodo instanceof Programa programa) {
            for (ASTNodo estructura : programa.getEstructuras()) {
                agregarHijo(estructura, id);
            }
            for (Funcion funcion : programa.getFunciones()) {
                agregarHijo(funcion, id);
            }
        } else if (nodo instanceof Funcion funcion) {// Funcion -> Bloque
            if (funcion.getParametros() != null) {
                for (Parametro parametro : funcion.getParametros()) {
                    agregarHijo(parametro, id);
                }
            }
            agregarHijo(funcion.getCuerpo(), id);
        } else if (nodo instanceof Bloque bloque) { // Bloque -> instrucciones
            for (Instruccion instruccion : bloque.getInstrucciones()) {
                agregarHijo(instruccion, id);
            }
        } else if (nodo instanceof DeclararVariable variable) {// DeclararVariable -> inicializacion
            agregarHijo(variable.getInicializacion(), id);
        } else if (nodo instanceof Asignacion asignacion) {// Asignacion -> destino y valor
            agregarHijo(asignacion.getDestino(), id);
            agregarHijo(asignacion.getValor(), id);
        } else if (nodo instanceof OperacionAritmetica operacion) {// OperacionAritmetica -> izquierda y derecha
            agregarHijo(operacion.getIzquierda(), id);
            agregarHijo(operacion.getDerecha(), id);
        } else if (nodo instanceof OperacionRelacional op) {
            agregarHijo(op.getIzquierda(), id);
            agregarHijo(op.getDerecha(), id);
        } else if (nodo instanceof OperacionLogica op) {
            agregarHijo(op.getIzquierda(), id);
            agregarHijo(op.getDerecha(), id);
        } else if (nodo instanceof OperacionUnaria op) {
            agregarHijo(op.getOperando(), id);
        } else if (nodo instanceof Condicional condicional) {
            for (RamaCondicional rama : condicional.getRamas()) {
                agregarHijo(rama, id);
            }
            if (condicional.getContrario() != null) {
                agregarHijo(condicional.getContrario(), id);
            }
        } else if (nodo instanceof RamaCondicional rama) {
            agregarHijo(rama.getCondicion(), id);
            agregarHijo(rama.getCuerpo(), id);
        } else if (nodo instanceof Contrario contrario) {
            agregarHijo(contrario.getCuerpo(), id);
        } else if (nodo instanceof Imprimir imprimir) {
            agregarHijo(imprimir.getExpresion(), id);
        } else if (nodo instanceof Retornar retornar) {
            agregarHijo(retornar.getExpresion(), id);
        } else if (nodo instanceof Imprimir imprimir) {
            agregarHijo(imprimir.getExpresion(), id);
        } else if (nodo instanceof Para ciclo) {
            agregarHijo(ciclo.getInicializacion(), id);
            agregarHijo(ciclo.getCondicion(), id);
            agregarHijo(ciclo.getActualizacion(), id);
            agregarHijo(ciclo.getCuerpo(), id);
        } else if (nodo instanceof MientrasHacer mientrasHacer) {
            agregarHijo(mientrasHacer.getCondicion(), id);
            agregarHijo(mientrasHacer.getCuerpo(), id);
        } else if (nodo instanceof HacerMientras hacerMientras) {
            agregarHijo(hacerMientras.getCuerpo(), id);
            agregarHijo(hacerMientras.getCondicion(), id);
        } else if (nodo instanceof Elegir elegir) {
            // Expresión principal de elegir
            agregarHijo(elegir.getExpresion(), id);
            // Casos
            for (Caso caso : elegir.getCasos()) {
                agregarHijo(caso, id);
            }
            // Bloque siempre (si existe)
            if (elegir.getSiempre() != null) {
                agregarHijo(elegir.getSiempre(), id);
            }
        } else if (nodo instanceof Caso caso) {
            agregarHijo(caso.getExpresion(), id);
            agregarHijo(caso.getCuerpo(), id);
        } else if (nodo instanceof Siempre siempre) {
            agregarHijo(siempre.getCuerpo(), id);
        } else if (nodo instanceof Estructura estructura) {
            for (ASTNodo atributo : estructura.getAtributos()) {
                agregarHijo(atributo, id);
            }
        } else if (nodo instanceof AtributoArreglo arreglo) {
            for (Expresion dimension : arreglo.getDimensiones()) {
                agregarHijo(dimension, id);
            }
        } else if (nodo instanceof ProgramaZ programa) {
            for (PaqueteZ paquete : programa.getPaquetes()) {
                agregarHijo(paquete, id);
            }
            for (ImportacionZ importacion : programa.getImportaciones()) {
                agregarHijo(importacion, id);
            }
            if (programa.getClases() != null) {
                for (ClaseZ clase : programa.getClases()) {
                    if (clase != null) {
                        agregarHijo(clase, id);
                    }
                }
            }
        } else if (nodo instanceof ClaseZ clase) {
            for (MiembroClaseZ miembro : clase.getMiembros()) {
                agregarHijo(miembro, id);
            }
        } else if (nodo instanceof AtributoClaseZ atributo) {
            agregarHijo(atributo.getDeclaracion(), id);
        } else if (nodo instanceof DeclaracionVariableZ variable) {
            agregarHijo(variable.getTipo(), id);
        } else if (nodo instanceof DeclaracionArregloZ arreglo) {
            agregarHijo(arreglo.getTipo(), id);
        } else if (nodo instanceof DeclaracionObjetoZ objeto) {
            agregarHijo(objeto.getTipo(), id);
        } else if (nodo instanceof ConstructorZ constructor) {
            for (ParametroZ parametro : constructor.getParametros()) {
                agregarHijo(parametro, id);
            }
            agregarHijo(constructor.getCuerpo(), id);
        } else if (nodo instanceof FuncionZ funcion) {
            if (funcion.getTipoRetorno() != null) {
                agregarHijo(funcion.getTipoRetorno(), id);
            }
            for (ParametroZ parametro : funcion.getParametros()) {
                agregarHijo(parametro, id);
            }
            agregarHijo(funcion.getCuerpo(), id);
        } else if (nodo instanceof ParametroZ parametro) {
            agregarHijo(parametro.getTipo(), id);
        } else if (nodo instanceof BloqueZ bloque) {
            for (InstruccionZ instruccion : bloque.getInstrucciones()) {
                agregarHijo(instruccion, id);
            }
            // EXPRESIONES DE ZETARIANO
        } else if (nodo instanceof OperacionBinariaZ operacion) {
            agregarHijo(operacion.getIzquierda(), id);
            agregarHijo(operacion.getDerecha(), id);
        } else if (nodo instanceof OperacionUnariaZ operacion) {
            agregarHijo(operacion.getExpresion(), id);
        } else if (nodo instanceof TernarioZ ternario) {
            agregarHijo(ternario.getCondicion(), id);
            agregarHijo(ternario.getVerdadero(), id);
            agregarHijo(ternario.getFalso(), id);
        } else if (nodo instanceof AccesoMiembroZ acceso) {
            agregarHijo(acceso.getBase(), id);
            for (AccesoZ elemento : acceso.getAccesos()) {
                agregarHijo(elemento, id);
            }
        } else if (nodo instanceof AccesoIndiceZ indice) {
            agregarHijo(indice.getIndice(), id);
        } else if (nodo instanceof LlamadaMetodoZ llamada) {
            for (ExpresionZ argumento : llamada.getArgumentos()) {
                agregarHijo(argumento, id);
            }
        } else if (nodo instanceof AsignacionZ asignacion) {
            agregarHijo(asignacion.getDestino(), id);
            agregarHijo(asignacion.getValor(), id);
        } else if (nodo instanceof ArregloLiteralZ arreglo) {
            for (ExpresionZ elemento : arreglo.getElementos()) {
                agregarHijo(elemento, id);
            }
        } else if (nodo instanceof InstanciaArregloZ arreglo) {
            for (ExpresionZ dimension : arreglo.getDimensiones()) {
                agregarHijo(dimension, id);
            }
        } else if (nodo instanceof InstanciaObjetoZ objeto) {
            for (ExpresionZ argumento : objeto.getArgumentos()) {
                agregarHijo(argumento, id);
            }
        } else if (nodo instanceof DeclaracionVariableZ variable) {
            agregarHijo(variable.getInicializador(), id);
        } else if (nodo instanceof DeclaracionArregloZ arreglo) {
            agregarHijo(arreglo.getInicializador(), id);
        } else if (nodo instanceof DeclaracionObjetoZ objeto) {
            agregarHijo(objeto.getInicializador(), id);
        } else if (nodo instanceof CondicionalZ condicional) {
            agregarHijo(condicional.getCondicion(), id);
            agregarHijo(condicional.getBloqueIf(), id);
            for (ElseIfZ rama : condicional.getRamasElseIf()) {
                agregarHijo(rama, id);
            }
            if (condicional.getBloqueElse() != null) {
                agregarHijo(condicional.getBloqueElse(), id);
            }
        } else if (nodo instanceof ElseIfZ rama) {
            agregarHijo(rama.getCondicion(), id);
            agregarHijo(rama.getBloque(), id);
        } else if (nodo instanceof SwitchZ switchZ) {
            agregarHijo(switchZ.getExpresion(), id);
            for (CasoZ caso : switchZ.getCasos()) {
                agregarHijo(caso, id);
            }
            if (switchZ.getDefecto() != null) {
                agregarHijo(switchZ.getDefecto(), id);
            }
        } else if (nodo instanceof CasoZ caso) {
            agregarHijo(caso.getValor(), id);
            agregarHijo(caso.getBloque(), id);
            if (caso.getRomper() != null) {
                agregarHijo(caso.getRomper(), id);
            }
        } else if (nodo instanceof DefaultZ defecto) {
            agregarHijo(defecto.getBloque(), id);
            agregarHijo(defecto.getRomper(), id);
        } else if (nodo instanceof ForZ ciclo) {
            if (ciclo.getInicializacion() != null) {
                agregarHijo(ciclo.getInicializacion(), id);
            }
            if (ciclo.getCondicion() != null) {
                agregarHijo(ciclo.getCondicion(), id);
            }
            if (ciclo.getIncremento() != null) {
                agregarHijo(ciclo.getIncremento(), id);
            }
            agregarHijo(ciclo.getCuerpo(), id);
        } else if (nodo instanceof WhileZ ciclo) {
            agregarHijo(ciclo.getCondicion(), id);
            agregarHijo(ciclo.getCuerpo(), id);
        } else if (nodo instanceof DoWhileZ ciclo) {
            agregarHijo(ciclo.getCuerpo(), id);
            agregarHijo(ciclo.getCondicion(), id);
        } else if (nodo instanceof RetornoZ retorno) {
            if (retorno.getExpresion() != null) {
                agregarHijo(retorno.getExpresion(), id);
            }
        } else if (nodo instanceof ContinuarZ) {
            // Nodo hoja: no tiene hijos.
            // INSTRUCCIONES DE PIGLATIN
        } else if (nodo instanceof LeerTextoPigLatin) {

            // No tiene nodos hijos.
        } else if (nodo instanceof ImprimirTextoPigLatin imprimir) {

            for (ExpresionPigLatin elemento : imprimir.getElementos()) {
                agregarHijo(elemento, id);
            }

        } else if (nodo instanceof InterrupcionPigLatin) {

            // No tiene nodos hijos.
        } else if (nodo instanceof SentenciaLlamadaPigLatin llamada) {

            agregarHijo(llamada.getLlamada(), id);

// CONDICIONALES DE PIGLATIN
        } else if (nodo instanceof SentenciaSiPigLatin sentencia) {

            agregarHijo(sentencia.getCondicional(), id);

            for (CondicionalAliterSiPigLatin alternativa : sentencia.getAlternativas()) {
                agregarHijo(alternativa, id);
            }

            agregarHijo(sentencia.getAlternativaFinal(), id);

        } else if (nodo instanceof CondicionalPigLatin condicional) {

            agregarHijo(condicional.getCondicion(), id);
            agregarHijo(condicional.getBloque(), id);

        } else if (nodo instanceof CondicionalAliterSiPigLatin condicional) {

            agregarHijo(condicional.getCondicion(), id);
            agregarHijo(condicional.getBloque(), id);

        } else if (nodo instanceof CondicionalAliterPigLatin condicional) {

            agregarHijo(condicional.getBloque(), id);

// CICLOS DE PIGLATIN
        } else if (nodo instanceof CicloDumPigLatin ciclo) {

            agregarHijo(ciclo.getCondicion(), id);
            agregarHijo(ciclo.getBloque(), id);

        } else if (nodo instanceof CicloFacereDumPigLatin ciclo) {

            agregarHijo(ciclo.getBloque(), id);
            agregarHijo(ciclo.getCondicion(), id);

        } else if (nodo instanceof CicloPerPigLatin ciclo) {

            agregarHijo(ciclo.getInicializacion(), id);
            agregarHijo(ciclo.getCondicion(), id);
            agregarHijo(ciclo.getIncremento(), id);
            agregarHijo(ciclo.getBloque(), id);
        }
        // Literal y Variable son nodos hoja.
        return id;

    }

    /**
     * Crea la conexión entre un padre y su hijo.
     */
    private void agregarHijo(ASTNodo hijo, int idPadre) {
        if (hijo == null) {
            return;
        }
        int idHijo = recorrer(hijo);
        dot.append("  n").append(idPadre)
                .append(" -> n").append(idHijo)
                .append(";\n");
    }

    /**
     * Define el texto que aparecerá dentro de cada nodo.
     */
    private String obtenerEtiqueta(ASTNodo nodo) {

        // ESTRUCTURAS PRINCIPALES DE PIGLATIN
        if (nodo instanceof ProgramaPigLatin) {
            return "Programa PigLatin";
        }

        if (nodo instanceof ImportacionPigLatin importacion) {
            return "Importacion\n"
                    + importacion.getRuta()
                    + "\nArchivo: " + importacion.getNombreArchivo()
                    + "\nExtension: " + importacion.getExtension();
        }

        if (nodo instanceof DefVariablePigLatin declaraciones) {
            return "Declaraciones Globales\n"
                    + "Cantidad: " + declaraciones.getDeclaraciones().size();
        }

        if (nodo instanceof BloquePrincipalPigLatin bloque) {
            return "Bloque Principal\n"
                    + "Instrucciones: " + bloque.getInstrucciones().size();
        }

        if (nodo instanceof BloqueInstruccionesPigLatin bloque) {
            return "Bloque de Instrucciones\n"
                    + "Instrucciones: " + bloque.getInstrucciones().size();
        }

        if (nodo instanceof TipoDatoPigLatin tipo) {
            return "Tipo de Dato: " + tipo.getNombre()
                    + "\nPrimitivo: " + tipo.isPrimitivo();
        }
        // DECLARACIONES DE PIGLATIN
        if (nodo instanceof DeclaracionVariablePigLatin declaracion) {
            return "Declaracion de Variable\n"
                    + declaracion.getNombre();
        }

        if (nodo instanceof DeclaracionArregloPigLatin declaracion) {
            return "Declaracion de Arreglo\n"
                    + declaracion.getNombre()
                    + "\nDimensiones: " + declaracion.getDimensiones().size();
        }

        if (nodo instanceof DeclaracionObjetoPigLatin declaracion) {
            return "Declaracion de Objeto\n"
                    + declaracion.getNombre();
        }

        if (nodo instanceof DeclaracionPrimitivaPigLatin declaracion) {
            return "Declaracion Primitiva\n"
                    + declaracion.getNombre();
        }

        if (nodo instanceof DeclaracionArregloInicializadoPigLatin declaracion) {
            return "Declaracion de Arreglo Inicializado\n"
                    + declaracion.getNombre()
                    + "\nDimensiones: " + declaracion.getDimensiones().size()
                    + "\nValores: " + declaracion.getValores().size();
        }
        // ASIGNACIONES DE PIGLATIN
        if (nodo instanceof AsignacionPrimitivaPigLatin asignacion) {
            return "Asignacion Primitiva\n"
                    + asignacion.getNombre()
                    + "\nOperacion: " + asignacion.getTipoOperacion();
        }

        if (nodo instanceof AsignacionArregloPigLatin asignacion) {
            return "Asignacion de Arreglo\n"
                    + asignacion.getNombre()
                    + "\nTipo: " + asignacion.getTipoAsignacion();
        }

        if (nodo instanceof AsignacionObjetoPigLatin) {
            return "Asignacion de Objeto";
        }

        if (nodo instanceof AsignacionEstructuraPigLatin asignacion) {
            return "Asignacion de Estructura\n"
                    + asignacion.getNombre();
        }
        // DECLARACIONES DE PIGLATIN
        if (nodo instanceof DeclaracionVariablePigLatin declaracion) {
            return "Declaracion de Variable\n"
                    + declaracion.getTipoDato().getNombre();
        }

        if (nodo instanceof DeclaracionArregloPigLatin declaracion) {
            return "Declaracion de Arreglo\n"
                    + declaracion.getNombre()
                    + "\nDimensiones: " + declaracion.getDimensiones().size()
                    + "\nTipo: " + declaracion.getTipoDato().getNombre();
        }

        if (nodo instanceof DeclaracionObjetoPigLatin declaracion) {
            return "Declaracion de Objeto\n"
                    + declaracion.getNombre()
                    + "\nTipo: " + declaracion.getTipoDato().getNombre();
        }

        if (nodo instanceof DeclaracionPrimitivaPigLatin declaracion) {
            return "Declaracion Primitiva\n"
                    + declaracion.getNombre()
                    + "\nTipo: " + declaracion.getTipoDato().getNombre();
        }

        if (nodo instanceof DeclaracionArregloInicializadoPigLatin declaracion) {
            return "Declaracion de Arreglo Inicializado\n"
                    + declaracion.getNombre()
                    + "\nDimensiones: " + declaracion.getDimensiones().size()
                    + "\nValores: " + declaracion.getValores().size();
        }

// ASIGNACIONES DE PIGLATIN
        if (nodo instanceof AsignacionPrimitivaPigLatin asignacion) {
            return "Asignacion Primitiva\n"
                    + asignacion.getNombre()
                    + "\nOperacion: " + asignacion.getTipoOperacion();
        }

        if (nodo instanceof AsignacionArregloPigLatin asignacion) {
            return "Asignacion de Arreglo\n"
                    + asignacion.getNombre()
                    + "\nTipo: " + asignacion.getTipoAsignacion();
        }

        if (nodo instanceof AsignacionObjetoPigLatin) {
            return "Asignacion de Objeto";
        }

        if (nodo instanceof AsignacionEstructuraPigLatin asignacion) {
            return "Asignacion de Estructura\n"
                    + asignacion.getNombre()
                    + "\nTipo: " + asignacion.getTipoEstructura().getNombre();
        }

        // EXPRESIONES DE PIGLATIN
        if (nodo instanceof LiteralPigLatin literal) {
            return "Literal: " + literal.getValor()
                    + "\nTipo: " + literal.getTipo();
        }

        if (nodo instanceof VariablePigLatin variable) {
            return "Variable: " + variable.getNombre();
        }

        if (nodo instanceof OperacionBinariaPigLatin operacion) {
            return "Operacion Binaria\n"
                    + "Operador: " + operacion.getTipoOperacion();
        }

        if (nodo instanceof OperacionUnariaPigLatin operacion) {
            return "Operacion Unaria\n"
                    + "Operador: " + operacion.getTipoOperacion();
        }

        if (nodo instanceof ValoresEstructuraPigLatin valores) {
            return "Valores de Estructura\n"
                    + "Elementos: " + valores.getValores().size();
        }

        if (nodo instanceof LlamadaFuncionPigLatin llamada) {
            return "Llamada a Funcion\n"
                    + llamada.getNombre()
                    + "\nArgumentos: " + llamada.getArgumentos().size();
        }

        if (nodo instanceof InstanciaObjetoPigLatin instancia) {
            return "Instancia de Objeto\n"
                    + "Tipo: " + instancia.getTipoObjeto().getNombre()
                    + "\nArgumentos: " + instancia.getArgumentos().size();
        }

        if (nodo instanceof PosicionArregloPigLatin posicion) {
            return "Posicion de Arreglo\n"
                    + posicion.getNombre()
                    + "\nIndices: " + posicion.getIndices().size();
        }

        if (nodo instanceof CadenaAccesoPigLatin acceso) {
            return "Cadena de Acceso\n"
                    + "Base: " + acceso.getNombreBase()
                    + "\nAccesos: " + acceso.getAccesos().size();
        }

        if (nodo instanceof AccesoPropiedadPigLatin propiedad) {
            return "Acceso a Propiedad\n"
                    + propiedad.getNombre();
        }

        if (nodo instanceof AccesoMetodoPigLatin metodo) {
            return "Acceso a Metodo\n"
                    + metodo.getNombre()
                    + "\nArgumentos: " + metodo.getArgumentos().size();
        }

        if (nodo instanceof AccesoArregloPigLatin arreglo) {
            return "Acceso a Arreglo\n"
                    + "Indices: " + arreglo.getIndices().size();
        }

        // INSTRUCCIONES DE PIGLATIN
        if (nodo instanceof LeerTextoPigLatin) {
            return "Leer Texto";
        }

        if (nodo instanceof ImprimirTextoPigLatin imprimir) {
            return "Imprimir Texto\nElementos: " + imprimir.getElementos().size();
        }

        if (nodo instanceof InterrupcionPigLatin interrupcion) {
            return "Interrupcion\nTipo: " + interrupcion.getTipo();
        }

        if (nodo instanceof SentenciaLlamadaPigLatin) {
            return "Sentencia de Llamada";
        }

// CONDICIONALES DE PIGLATIN
        if (nodo instanceof SentenciaSiPigLatin sentencia) {
            return "Sentencia Si\nAlternativas: " + sentencia.getAlternativas().size()
                    + "\nTiene Aliter: " + (sentencia.getAlternativaFinal() != null);
        }

        if (nodo instanceof CondicionalPigLatin) {
            return "Si";
        }

        if (nodo instanceof CondicionalAliterSiPigLatin) {
            return "Aliter Si";
        }

        if (nodo instanceof CondicionalAliterPigLatin) {
            return "Aliter";
        }

// CICLOS DE PIGLATIN
        if (nodo instanceof CicloDumPigLatin) {
            return "Ciclo Dum";
        }

        if (nodo instanceof CicloFacereDumPigLatin) {
            return "Ciclo Facere Dum";
        }

        if (nodo instanceof CicloPerPigLatin) {
            return "Ciclo Per";
        }

        if (nodo instanceof Funcion funcion) {
            return "Funcion: " + funcion.getNombre() + "\nRetorno: " + funcion.getTipoRetorno();
        }
        if (nodo instanceof Bloque bloque) {
            return "Bloque\nInstrucciones: " + bloque.getInstrucciones().size();
        }
        if (nodo instanceof DeclararVariable variable) {
            return "DeclararVariable\n"
                    + variable.getTipo() + " "
                    + variable.getNombre();
        }
        if (nodo instanceof Asignacion) {
            return "Asignacion";
        }
        if (nodo instanceof OperacionAritmetica operacion) {
            return "OperacionAritmetica\n"
                    + operacion.getOperador();
        }
        if (nodo instanceof OperacionRelacional op) {
            return "OperacionRelacional\n" + op.getOperador();
        }
        if (nodo instanceof OperacionLogica op) {
            return "OperacionLogica\n" + op.getOperador();
        }
        if (nodo instanceof OperacionUnaria op) {
            return "OperacionUnaria\n" + op.getOperador();
        }
        if (nodo instanceof Condicional) {
            return "Condicional (SI)";
        }
        if (nodo instanceof RamaCondicional rama) {
            return "Condicional (" + rama.getTipo() + ")";
        }
        if (nodo instanceof Contrario) {
            return "Condicional (CONTRARIO)";
        }
        if (nodo instanceof Literal literal) {
            return "Literal: " + literal.getValor()
                    + "\nTipo: " + literal.getTipo();
        }
        if (nodo instanceof Variable variable) {
            return "Variable: " + variable.getNombre();
        }
        if (nodo instanceof Imprimir) {
            return "Imprimir";
        }
        if (nodo instanceof Retornar retornar) {
            return retornar.getExpresion() == null
                    ? "Retornar"
                    : "Retornar valor";
        }
        if (nodo instanceof Imprimir) {
            return "Imprimir";
        }
        if (nodo instanceof Parametro parametro) {
            return "Parametro\n"
                    + parametro.getCategoria() + ": "
                    + parametro.getTipo() + " "
                    + parametro.getNombre();
        }
        if (nodo instanceof Para) {
            return "Ciclo PARA";
        }
        if (nodo instanceof MientrasHacer) {
            return "Ciclo Mientras-Hacer";
        }
        if (nodo instanceof HacerMientras) {
            return "Ciclo Hacer-Mientras";
        }
        if (nodo instanceof AsignacionIncremental actualizacion) {
            return "Actualización: "
                    + actualizacion.getVariable()
                    + actualizacion.getOperador();
        }
        if (nodo instanceof Elegir) {
            return "Sentencia ELEGIR";
        }
        if (nodo instanceof Caso) {
            return "Caso";
        }
        if (nodo instanceof Siempre) {
            return "Siempre (por defecto)";
        }
        if (nodo instanceof Romper) {
            return "Romper";
        }
        if (nodo instanceof Estructura estructura) {
            return "Estructura: " + estructura.getNombre();
        }
        if (nodo instanceof AtributoPrimitivo atributo) {
            return "Atributo primitivo\n"
                    + atributo.getTipo() + " "
                    + atributo.getNombre();
        }
        if (nodo instanceof AtributoArreglo atributo) {
            return "Atributo arreglo\n"
                    + atributo.getTipo() + " "
                    + atributo.getNombre()
                    + "[" + atributo.getDimensiones().size() + " dimensiones]";
        }
        if (nodo instanceof AtributoEstructura atributo) {
            return "Atributo estructura\n"
                    + atributo.getTipoEstructura() + " "
                    + atributo.getNombre();
        } else if (nodo instanceof ProgramaZ) {
            return "Programa Zetariano";
        } else if (nodo instanceof ClaseZ clase) {
            return "Clase: " + clase.getNombre();
        } else if (nodo instanceof PaqueteZ paquete) {
            return "Paquete: " + paquete.getRuta();
        } else if (nodo instanceof ImportacionZ importacion) {
            return "Importación: " + importacion.getRuta();
        } else if (nodo instanceof DeclaracionVariableZ variable) {
            return "Variable: " + variable.getNombre();
        } else if (nodo instanceof DeclaracionArregloZ arreglo) {
            return "Arreglo: " + arreglo.getNombre()
                    + "\\nDimensiones: " + arreglo.getDimensiones();
        } else if (nodo instanceof DeclaracionObjetoZ objeto) {
            return "Objeto: " + objeto.getNombre();
        } else if (nodo instanceof TipoDatoZ tipo) {
            return "Tipo: " + tipo.getNombre();
        } else if (nodo instanceof ClaseZ clase) {
            String etiqueta = "Clase: " + clase.getNombre();
            if (clase.getClasePadre() != null) {
                etiqueta += "\\nExtiende: " + clase.getClasePadre();
            }
            return etiqueta;
        } else if (nodo instanceof AtributoClaseZ atributo) {
            String modificador = atributo.getModificadorAcceso();
            if (modificador == null) {
                modificador = "default";
            }
            return "Atributo\\nAcceso: " + modificador;
        } else if (nodo instanceof DeclaracionVariableZ variable) {
            return "Variable: " + variable.getNombre();
        } else if (nodo instanceof DeclaracionArregloZ arreglo) {
            return "Arreglo: " + arreglo.getNombre() + "\\nDimensiones: " + arreglo.getDimensiones();
        } else if (nodo instanceof DeclaracionObjetoZ objeto) {
            return "Objeto: " + objeto.getNombre();
        } else if (nodo instanceof ConstructorZ constructor) {
            String modificador = constructor.getModificadorAcceso();
            if (modificador == null) {
                modificador = "default";
            }
            return "Constructor: " + constructor.getNombre()
                    + "\nAcceso: " + modificador;
        } else if (nodo instanceof FuncionZ funcion) {
            String modificador = funcion.getModificadorAcceso();
            if (modificador == null) {
                modificador = "default";
            }
            String retorno = funcion.isVoid()
                    ? "void"
                    : funcion.getTipoRetorno().getNombre();
            String etiqueta = "Funcion: " + funcion.getNombre()
                    + "\nRetorno: " + retorno
                    + "\nAcceso: " + modificador;
            if (funcion.isSobrescribe()) {
                etiqueta += "\n@Override";
            }
            return etiqueta;
        } else if (nodo instanceof ParametroZ parametro) {
            return "Parametro: " + parametro.getNombre();
        } else if (nodo instanceof BloqueZ bloque) {
            return "Bloque Z\nInstrucciones: " + bloque.getInstrucciones().size();
        }
        // EXPRESIONES DE ZETARIANO
        if (nodo instanceof LiteralZ literal) {
            return "Literal: " + literal.getValor() + "\nTipo: " + literal.getTipo();
        }
        if (nodo instanceof IdentificadorZ identificador) {
            return "Identificador: " + identificador.getNombre();
        }
        if (nodo instanceof OperacionBinariaZ operacion) {
            return "Operacion Binaria\n" + "Operador: " + operacion.getOperador();
        }
        if (nodo instanceof OperacionUnariaZ operacion) {
            return "Operacion Unaria\n"
                    + "Operador: " + operacion.getOperador();
        }
        if (nodo instanceof TernarioZ ternario) {
            return "Expresion Ternaria";
        }
        if (nodo instanceof AccesoMiembroZ acceso) {
            return "Acceso a Miembro";
        }
        if (nodo instanceof AccesoPropiedadZ propiedad) {
            return "Propiedad: " + propiedad.getNombre();
        }
        if (nodo instanceof AccesoIndiceZ) {
            return "Acceso por Indice";
        }
        if (nodo instanceof LlamadaMetodoZ llamada) {
            return "Llamada a Metodo\n" + "Argumentos: " + llamada.getArgumentos().size();
        }
        if (nodo instanceof AsignacionZ asignacion) {
            return "Asignacion\nOperador: " + asignacion.getOperador();
        }
        if (nodo instanceof ArregloLiteralZ arreglo) {
            return "Valores de Arreglo\nElementos: "
                    + arreglo.getElementos().size();
        }
        if (nodo instanceof InstanciaArregloZ arreglo) {
            return "Instancia de Arreglo\nDimensiones: "
                    + arreglo.getDimensiones().size();
        }
        if (nodo instanceof InstanciaObjetoZ objeto) {
            return "Instancia de Objeto\nArgumentos: "
                    + objeto.getArgumentos().size();
        }
        if (nodo instanceof CondicionalZ) {
            return "Condicional IF";
        }
        if (nodo instanceof ElseIfZ) {
            return "ELSE IF";
        } else if (nodo instanceof SwitchZ) {
            return "Switch";
        } else if (nodo instanceof CasoZ) {
            return "Case";
        } else if (nodo instanceof DefaultZ) {
            return "Default";
        } else if (nodo instanceof RomperZ) {
            return "Break";
        } else if (nodo instanceof ContinuarZ) {
            return "Continue";
        } else if (nodo instanceof RetornoZ retorno) {
            if (retorno.getExpresion() != null) {
                return "Return";
            }
            return "Return";
        } else if (nodo instanceof ForZ) {
            return "Ciclo FOR";
        } else if (nodo instanceof WhileZ) {
            return "Ciclo WHILE";
        } else if (nodo instanceof DoWhileZ) {
            return "Ciclo DO WHILE";
        }
        return nodo.getClass().getSimpleName();
    }

    /**
     * Asigna colores según la categoría del nodo.
     */
    private String obtenerColor(ASTNodo nodo) {
        // FUNCIONES
        if (nodo instanceof Funcion) {
            return "#bfdbfe";
        }
        // BLOQUES
        if (nodo instanceof Bloque) {
            return "#ddd6fe";
        }
        // INSTRUCCIONES DEL LENGUAJE Y
        if (nodo instanceof Instruccion) {
            return "#bbf7d0";
        }
        // INSTRUCCIONES DE ZETARIANO
        if (nodo instanceof InstruccionZ) {
            return "#bbf7d0";
        }
        // EXPRESIONES DEL LENGUAJE Y
        if (nodo instanceof Expresion) {
            return "#fde68a";
        }
        // ELEMENTOS ESPECIFICOS DE ZETARIANO
        if (nodo instanceof AtributoClaseZ) {
            return "#bbf7d0";
        }
        if (nodo instanceof ConstructorZ || nodo instanceof FuncionZ) {
            return "#bfdbfe";
        }
        if (nodo instanceof ParametroZ) {
            return "#e5e7eb";
        }
        if (nodo instanceof BloqueZ) {
            return "#ddd6fe";
        }
// INSTRUCCIONES DE ZETARIANO
        if (nodo instanceof InstruccionZ) {
            return "#bbf7d0";
        }
// EXPRESIONES DE ZETARIANO
        if (nodo instanceof ExpresionZ) {
            return "#fde68a";
        }
// DECLARACIONES DE ZETARIANO
        if (nodo instanceof DeclaracionZ) {
            return "#bbf7d0";
        }
// ESTRUCTURAS DE ZETARIANO
        if (nodo instanceof EstructuraZ) {
            return "#bfdbfe";
        }
        // COMPONENTES DE ACCESO A MIEMBROS
        if (nodo instanceof AccesoZ) {
            return "#e5e7eb";
        }
        // COMPONENTES DE ACCESO A MIEMBROS
        if (nodo instanceof AsignacionZ) {
            return "#e5e7eb";
        }
        // ESTRUCTURAS DE PIGLATIN
        if (nodo instanceof ProgramaPigLatin
                || nodo instanceof DefVariablePigLatin
                || nodo instanceof BloquePrincipalPigLatin
                || nodo instanceof BloqueInstruccionesPigLatin) {
            return "#bfdbfe";
        }

// DECLARACIONES DE PIGLATIN
        if (nodo instanceof DeclaracionPigLatin) {
            return "#bbf7d0";
        }

// INSTRUCCIONES DE PIGLATIN
        if (nodo instanceof InstruccionPigLatin) {
            return "#bbf7d0";
        }

// EXPRESIONES DE PIGLATIN
        if (nodo instanceof ExpresionPigLatin) {
            return "#fde68a";
        }

// COMPONENTES AUXILIARES DE PIGLATIN
        if (nodo instanceof TipoDatoPigLatin
                || nodo instanceof ImportacionPigLatin) {
            return "#e5e7eb";
        }

        // COMPONENTES DE ACCESO DE PIGLATIN
        if (nodo instanceof AccesoDatosPigLatin) {
            return "#e5e7eb";
        }

        if (nodo instanceof SentenciaSiPigLatin
                || nodo instanceof CondicionalPigLatin
                || nodo instanceof CondicionalAliterSiPigLatin
                || nodo instanceof CondicionalAliterPigLatin
                || nodo instanceof CicloDumPigLatin
                || nodo instanceof CicloFacereDumPigLatin
                || nodo instanceof CicloPerPigLatin) {
            return "#c4b5fd";
        }

        // ESTRUCTURAS PRINCIPALES
        if (nodo instanceof ProgramaPigLatin
                || nodo instanceof DefVariablePigLatin
                || nodo instanceof BloquePrincipalPigLatin
                || nodo instanceof BloqueInstruccionesPigLatin) {
            return "#bfdbfe";
        }

// DECLARACIONES E INSTRUCCIONES
        if (nodo instanceof DeclaracionPigLatin
                || nodo instanceof InstruccionPigLatin) {
            return "#bbf7d0";
        }

// ESTRUCTURAS DE CONTROL
        if (nodo instanceof SentenciaSiPigLatin
                || nodo instanceof CondicionalPigLatin
                || nodo instanceof CondicionalAliterSiPigLatin
                || nodo instanceof CondicionalAliterPigLatin
                || nodo instanceof CicloDumPigLatin
                || nodo instanceof CicloFacereDumPigLatin
                || nodo instanceof CicloPerPigLatin) {
            return "#c4b5fd";
        }

// EXPRESIONES
        if (nodo instanceof ExpresionPigLatin) {
            return "#fde68a";
        }

// ACCESOS, TIPOS E IMPORTACIONES
        if (nodo instanceof AccesoDatosPigLatin
                || nodo instanceof TipoDatoPigLatin
                || nodo instanceof ImportacionPigLatin) {
            return "#e5e7eb";
        }

        return "#e5e7eb";

    }

    /**
     * Escapa caracteres especiales para que sean válidos en DOT.
     */
    private String escapar(String texto) {
        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    /**
     * Guarda el contenido DOT en un archivo.
     */
    public void guardarDot(ASTNodo raiz, Path ruta) throws IOException {
        String contenido = generar(raiz);
        Files.writeString(
                ruta,
                contenido,
                StandardCharsets.UTF_8
        );
    }
}
