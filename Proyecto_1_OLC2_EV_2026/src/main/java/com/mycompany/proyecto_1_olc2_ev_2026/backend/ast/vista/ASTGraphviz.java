/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.vista;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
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

        if (nodo instanceof Funcion funcion) {
            return "Funcion: " + funcion.getNombre()
                    + "\nRetorno: " + funcion.getTipoRetorno();
        }

        if (nodo instanceof Bloque bloque) {
            return "Bloque\nInstrucciones: "
                    + bloque.getInstrucciones().size();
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
        }

        return nodo.getClass().getSimpleName();
    }

    /**
     * Asigna colores según la categoría del nodo.
     */
    private String obtenerColor(ASTNodo nodo) {

        if (nodo instanceof Funcion) {
            return "#bfdbfe";
        }

        if (nodo instanceof Bloque) {
            return "#ddd6fe";
        }

        if (nodo instanceof Instruccion) {
            return "#bbf7d0";
        }

        if (nodo instanceof Expresion) {
            return "#fde68a";
        }

        if (nodo instanceof Estructura) {
            return "#bfdbfe";
        }

        if (nodo instanceof AtributoPrimitivo || nodo instanceof AtributoArreglo || nodo instanceof AtributoEstructura) {
            return "#bbf7d0";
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
