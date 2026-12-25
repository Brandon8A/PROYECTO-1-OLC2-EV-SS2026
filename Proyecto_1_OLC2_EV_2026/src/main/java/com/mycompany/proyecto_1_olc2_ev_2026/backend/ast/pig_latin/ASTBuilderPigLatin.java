/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin;

import com.mycompany.pig_latin.PigLatinBaseVisitor;
import com.mycompany.pig_latin.PigLatinParser;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionArregloPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionEstructuraPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionObjetoPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.AsignacionPrimitivaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.TipoAsignacionArregloPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.asignacion.TipoOperacionPigLatin;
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
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.TipoOperacionBinariaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.expresion.TipoOperacionUnariaPigLatin;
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
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.TipoInterrupcionPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.CicloDumPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.CicloFacereDumPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.ciclo.CicloPerPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.CondicionalAliterPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.CondicionalAliterSiPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.CondicionalPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.instruccion.condicional.SentenciaSiPigLatin;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.Token;

/**
 *
 * @author brandon
 */
public class ASTBuilderPigLatin extends PigLatinBaseVisitor<ASTNodo> {

    // Obtener número de línea del token.
    private int linea(Token token) {
        return token.getLine();
    }

    // Obtener posición de columna del token.
    private int columna(Token token) {
        return token.getCharPositionInLine();
    }

    // Construcción del nodo raíz del programa.
    @Override
    public ASTNodo visitPrograma(PigLatinParser.ProgramaContext ctx) {

        Token token = ctx.getStart();

        // Lista de importaciones.
        List<ImportacionPigLatin> importaciones = new ArrayList<>();

        for (PigLatinParser.ImportacionesContext importacionCtx : ctx.importaciones()) {

            ASTNodo nodo = visit(importacionCtx);

            if (nodo instanceof ImportacionPigLatin importacion) {
                importaciones.add(importacion);
            }
        }

        // Declaraciones globales (pueden no existir).
        DefVariablePigLatin declaracionesGlobales = null;

        if (ctx.defVariable() != null) {

            ASTNodo nodo = visit(ctx.defVariable());

            if (nodo instanceof DefVariablePigLatin declaraciones) {
                declaracionesGlobales = declaraciones;
            }
        }

        // Bloque principal.
        BloquePrincipalPigLatin principal = null;

        ASTNodo nodoPrincipal = visit(ctx.defPrincipal());

        if (nodoPrincipal instanceof BloquePrincipalPigLatin bloque) {
            principal = bloque;
        }

        // Construcción del programa.
        return new ProgramaPigLatin(
                linea(token),
                columna(token),
                importaciones,
                declaracionesGlobales,
                principal
        );
    }

    @Override
    public ASTNodo visitImportaciones(PigLatinParser.ImportacionesContext ctx) {

        Token token = ctx.getStart();

        String ruta = "";

        // Obtener las carpetas de la ruta.
        for (PigLatinParser.RutaCarpetasContext carpetaCtx : ctx.path().rutaCarpetas()) {

            if (!ruta.isEmpty()) {
                ruta += ".";
            }

            ruta += carpetaCtx.getText();
        }

        // Obtener nombre del archivo.
        String nombreArchivo = ctx.path().nombreArchivo().ID().getText();

        // Obtener extensión (.y o .z).
        String extension = ctx.path().nombreArchivo()
                .extensionArchivo().getText();

        return new ImportacionPigLatin(
                linea(token),
                columna(token),
                ruta,
                nombreArchivo,
                extension
        );
    }

    @Override
    public ASTNodo visitDefVariable(PigLatinParser.DefVariableContext ctx) {

        Token token = ctx.getStart();

        List<ASTNodo> declaraciones = new ArrayList<>();

        for (PigLatinParser.ListaDeclaracionContext declaracionCtx
                : ctx.variables().listaDeclaracion()) {

            ASTNodo nodo = visit(declaracionCtx);

            if (nodo != null) {
                declaraciones.add(nodo);
            }
        }

        return new DefVariablePigLatin(
                linea(token),
                columna(token),
                declaraciones
        );
    }

    @Override
    public ASTNodo visitListaDeclaracion(PigLatinParser.ListaDeclaracionContext ctx) {

        if (ctx.declararVariable() != null) {
            return visit(ctx.declararVariable());
        }

        if (ctx.asignarVariable() != null) {
            return visit(ctx.asignarVariable());
        }

        if (ctx.declAsignVariable() != null) {
            return visit(ctx.declAsignVariable());
        }

        return null;
    }

    @Override
    public ASTNodo visitDeclararVariable(PigLatinParser.DeclararVariableContext ctx) {

        if (ctx.variable() != null) {
            return visit(ctx.variable());
        }

        if (ctx.arreglo() != null) {
            return visit(ctx.arreglo());
        }

        if (ctx.objeto() != null) {
            return visit(ctx.objeto());
        }

        return null;
    }

    @Override
    public ASTNodo visitVariable(PigLatinParser.VariableContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        TipoDatoPigLatin tipoDato = (TipoDatoPigLatin) visit(ctx.tipoDato());

        return new DeclaracionVariablePigLatin(
                linea(token),
                columna(token),
                nombre,
                tipoDato
        );
    }

    @Override
    public ASTNodo visitTipoDato(PigLatinParser.TipoDatoContext ctx) {

        if (ctx.tipoPrimitivo() != null) {
            return visit(ctx.tipoPrimitivo());
        }

        if (ctx.tipoObjeto() != null) {
            return visit(ctx.tipoObjeto());
        }

        if (ctx.tipoEstructura() != null) {
            return visit(ctx.tipoEstructura());
        }

        return null;
    }

    @Override
    public ASTNodo visitTipoPrimitivo(PigLatinParser.TipoPrimitivoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.getText();

        return new TipoDatoPigLatin(
                linea(token),
                columna(token),
                nombre,
                true
        );
    }

    @Override
    public ASTNodo visitTipoObjeto(PigLatinParser.TipoObjetoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        return new TipoDatoPigLatin(
                linea(token),
                columna(token),
                nombre,
                false
        );
    }

    @Override
    public ASTNodo visitTipoEstructura(PigLatinParser.TipoEstructuraContext ctx) {
        Token token = ctx.getStart();
        String nombre = ctx.ID().getText();
        return new TipoDatoPigLatin(
                linea(token),
                columna(token),
                nombre,
                false
        );
    }

    @Override
    public ASTNodo visitArreglo(PigLatinParser.ArregloContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        List<ExpresionPigLatin> dimensiones = new ArrayList<>();

        for (PigLatinParser.ExpresionContext dimensionCtx
                : ctx.tamanioArreglo().expresion()) {

            ASTNodo nodo = visit(dimensionCtx);

            if (nodo instanceof ExpresionPigLatin expresion) {
                dimensiones.add(expresion);
            }
        }

        TipoDatoPigLatin tipoDato = (TipoDatoPigLatin) visit(ctx.tipoDato());

        return new DeclaracionArregloPigLatin(
                linea(token),
                columna(token),
                nombre,
                dimensiones,
                tipoDato
        );
    }

    @Override
    public ASTNodo visitObjeto(PigLatinParser.ObjetoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        TipoDatoPigLatin tipoDato = (TipoDatoPigLatin) visit(ctx.tipoObjeto());

        return new DeclaracionObjetoPigLatin(
                linea(token),
                columna(token),
                nombre,
                tipoDato,
                null
        );
    }

    @Override
    public ASTNodo visitAsignarVariable(PigLatinParser.AsignarVariableContext ctx) {

        if (ctx.asignarVariablePrimitiva() != null) {
            return visit(ctx.asignarVariablePrimitiva());
        }

        if (ctx.asignarVariableArreglo() != null) {
            return visit(ctx.asignarVariableArreglo());
        }

        if (ctx.asignarVariableObjeto() != null) {
            return visit(ctx.asignarVariableObjeto());
        }

        if (ctx.asignarVariableEstructura() != null) {
            return visit(ctx.asignarVariableEstructura());
        }

        return null;
    }

    @Override
    public ASTNodo visitAsignarVariablePrimitiva(PigLatinParser.AsignarVariablePrimitivaContext ctx) {

        Token token = ctx.getStart();

        // Asignación normal.
        if (ctx.idAsignacion() != null) {

            String nombre = ctx.idAsignacion().ID().getText();

            ExpresionPigLatin valor = (ExpresionPigLatin) visit(ctx.expresion());

            return new AsignacionPrimitivaPigLatin(
                    linea(token),
                    columna(token),
                    nombre,
                    valor,
                    TipoOperacionPigLatin.ASIGNACION
            );
        }

        // Incremento o decremento.
        if (ctx.tipoIncremento() != null) {

            return visit(ctx.tipoIncremento());
        }

        return null;
    }

    @Override
    public ASTNodo visitTipoIncremento(PigLatinParser.TipoIncrementoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        TipoOperacionPigLatin tipoOperacion;

        if (ctx.SUMA_ABREVIADA() != null) {
            tipoOperacion = TipoOperacionPigLatin.INCREMENTO;
        } else {
            tipoOperacion = TipoOperacionPigLatin.DECREMENTO;
        }

        return new AsignacionPrimitivaPigLatin(
                linea(token),
                columna(token),
                nombre,
                null,
                tipoOperacion
        );
    }

    @Override
    public ASTNodo visitAsignarVariableArreglo(PigLatinParser.AsignarVariableArregloContext ctx) {

        Token token = ctx.getStart();

        // Asignación completa del arreglo.
        if (ctx.idAsignacion() != null) {

            String nombre = ctx.idAsignacion().ID().getText();

            List<ExpresionPigLatin> valores = new ArrayList<>();

            for (PigLatinParser.ExpresionContext expresionCtx
                    : ctx.valoresLlaves().expresion()) {

                ASTNodo nodo = visit(expresionCtx);

                if (nodo instanceof ExpresionPigLatin expresion) {
                    valores.add(expresion);
                }
            }

            return new AsignacionArregloPigLatin(
                    linea(token),
                    columna(token),
                    nombre,
                    null,
                    valores,
                    null,
                    TipoAsignacionArregloPigLatin.ASIGNACION_COMPLETA
            );
        }

        // Asignación de una posición del arreglo.
        if (ctx.tamanioArreglo() != null) {

            String nombre = ctx.ID().getText();

            List<ExpresionPigLatin> dimensiones = new ArrayList<>();

            for (PigLatinParser.ExpresionContext dimensionCtx
                    : ctx.tamanioArreglo().expresion()) {

                ASTNodo nodo = visit(dimensionCtx);

                if (nodo instanceof ExpresionPigLatin expresion) {
                    dimensiones.add(expresion);
                }
            }

            ExpresionPigLatin valor
                    = (ExpresionPigLatin) visit(ctx.expresion());

            return new AsignacionArregloPigLatin(
                    linea(token),
                    columna(token),
                    nombre,
                    dimensiones,
                    null,
                    valor,
                    TipoAsignacionArregloPigLatin.ASIGNACION_POSICION
            );
        }

        return null;
    }

    @Override
    public ASTNodo visitAsignarVariableObjeto(PigLatinParser.AsignarVariableObjetoContext ctx) {
        Token token = ctx.getStart();
        // Asignación de una referencia de tipo objeto.
        if (ctx.idAsignacion() != null && ctx.tipoObjeto() != null) {
            String nombre = ctx.idAsignacion().ID().getText();
            String nombreTipo = ctx.tipoObjeto().ID().getText();
            VariablePigLatin referencia = new VariablePigLatin(
                    linea(token),
                    columna(token),
                    nombreTipo
            );
            CadenaAccesoPigLatin destino = new CadenaAccesoPigLatin(
                    linea(token),
                    columna(token),
                    nombre,
                    new ArrayList<>()
            );
            return new AsignacionObjetoPigLatin(
                    linea(token),
                    columna(token),
                    destino,
                    referencia
            );
        }

        // Asignación de una instancia de objeto.
        if (ctx.idAsignacion() != null && ctx.instanciaObjeto() != null) {
            String nombre = ctx.idAsignacion().ID().getText();
            ExpresionPigLatin instancia = (ExpresionPigLatin) visit(ctx.instanciaObjeto());
            CadenaAccesoPigLatin destino = new CadenaAccesoPigLatin(
                    linea(token),
                    columna(token),
                    nombre,
                    new ArrayList<>()
            );

            return new AsignacionObjetoPigLatin(
                    linea(token),
                    columna(token),
                    destino,
                    instancia
            );
        }

        // Asignación a un atributo de objeto.
        if (ctx.asignarAtributoObjeto() != null) {
            return visit(ctx.asignarAtributoObjeto());
        }
        return null;
    }

    @Override
    public ASTNodo visitAsignarAtributoObjeto(PigLatinParser.AsignarAtributoObjetoContext ctx) {
        Token token = ctx.getStart();
        CadenaAccesoPigLatin destino = (CadenaAccesoPigLatin) visit(ctx.accesoDatosVariables());
        ExpresionPigLatin valor = (ExpresionPigLatin) visit(ctx.expresion());
        return new AsignacionObjetoPigLatin(
                linea(token),
                columna(token),
                destino,
                valor
        );
    }

    @Override
    public ASTNodo visitAsignarVariableEstructura(PigLatinParser.AsignarVariableEstructuraContext ctx) {
        Token token = ctx.getStart();
        // Nombre de la variable.
        String nombre = ctx.ID().getText();
        // Tipo de estructura.
        TipoDatoPigLatin tipoEstructura = (TipoDatoPigLatin) visit(ctx.tipoEstructura());

        // Valores utilizados para inicializar la estructura.
        List<ExpresionPigLatin> valores = new ArrayList<>();

        for (PigLatinParser.ExpresionContext expresionCtx : ctx.valoresLlaves().expresion()) {
            ASTNodo nodo = visit(expresionCtx);
            if (nodo instanceof ExpresionPigLatin expresion) {
                valores.add(expresion);
            }
        }

        return new AsignacionEstructuraPigLatin(
                linea(token),
                columna(token),
                nombre,
                tipoEstructura,
                valores
        );
    }

    @Override
    public ASTNodo visitDeclAsignVariable(PigLatinParser.DeclAsignVariableContext ctx) {

        if (ctx.declAsignPrimitivo() != null) {
            return visit(ctx.declAsignPrimitivo());
        }

        if (ctx.declAsignArreglo() != null) {
            return visit(ctx.declAsignArreglo());
        }

        if (ctx.declAsignObjeto() != null) {
            return visit(ctx.declAsignObjeto());
        }

        return null;
    }

    @Override
    public ASTNodo visitDeclAsignPrimitivo(PigLatinParser.DeclAsignPrimitivoContext ctx) {
        Token token = ctx.getStart();
        // Nombre de la variable.
        String nombre = ctx.ID().getText();

        // Tipo de dato primitivo.
        TipoDatoPigLatin tipoDato = (TipoDatoPigLatin) visit(ctx.tipoPrimitivo());

        // Expresión de inicialización.
        ExpresionPigLatin valor = (ExpresionPigLatin) visit(ctx.expresion());
        return new DeclaracionPrimitivaPigLatin(
                linea(token),
                columna(token),
                nombre,
                tipoDato,
                valor
        );
    }

    @Override
    public ASTNodo visitDeclAsignArreglo(PigLatinParser.DeclAsignArregloContext ctx) {

        Token token = ctx.getStart();

        // Nombre del arreglo.
        String nombre = ctx.ID().getText();

        // Obtener las dimensiones.
        List<ExpresionPigLatin> dimensiones = new ArrayList<>();

        for (PigLatinParser.ExpresionContext dimensionCtx
                : ctx.tamanioArreglo().expresion()) {

            ASTNodo nodo = visit(dimensionCtx);

            if (nodo instanceof ExpresionPigLatin expresion) {
                dimensiones.add(expresion);
            }
        }

        // Tipo de dato de los elementos.
        TipoDatoPigLatin tipoDato = (TipoDatoPigLatin) visit(ctx.tipoDato());

        // Obtener los valores iniciales.
        List<ExpresionPigLatin> valores = new ArrayList<>();

        for (PigLatinParser.ExpresionContext expresionCtx : ctx.valoresLlaves().expresion()) {

            ASTNodo nodo = visit(expresionCtx);

            if (nodo instanceof ExpresionPigLatin expresion) {
                valores.add(expresion);
            }
        }

        return new DeclaracionArregloInicializadoPigLatin(
                linea(token),
                columna(token),
                nombre,
                dimensiones,
                tipoDato,
                valores
        );
    }

    @Override
    public ASTNodo visitDeclAsignObjeto(PigLatinParser.DeclAsignObjetoContext ctx) {
        Token token = ctx.getStart();
        // Nombre de la variable.
        String nombre = ctx.ID().getText();

        // Construir la instancia del objeto.
        InstanciaObjetoPigLatin instancia
                = (InstanciaObjetoPigLatin) visit(ctx.instanciaObjeto());

        // Obtener el tipo del objeto desde la instancia.
        TipoDatoPigLatin tipoDato = instancia.getTipoObjeto();

        return new DeclaracionObjetoPigLatin(
                linea(token),
                columna(token),
                nombre,
                tipoDato,
                instancia
        );
    }

    @Override
    public ASTNodo visitInstanciaObjeto(PigLatinParser.InstanciaObjetoContext ctx) {

        Token token = ctx.getStart();

        // Obtener el tipo del objeto.
        TipoDatoPigLatin tipoObjeto
                = (TipoDatoPigLatin) visit(ctx.tipoObjeto());

        // Construir los argumentos.
        List<ExpresionPigLatin> argumentos = new ArrayList<>();

        if (ctx.argumento() != null) {

            for (PigLatinParser.ExpresionContext expresionCtx
                    : ctx.argumento().expresion()) {

                ASTNodo nodo = visit(expresionCtx);

                if (nodo instanceof ExpresionPigLatin expresion) {
                    argumentos.add(expresion);
                }
            }
        }

        return new InstanciaObjetoPigLatin(
                linea(token),
                columna(token),
                tipoObjeto,
                argumentos
        );
    }

    @Override
    public ASTNodo visitExpresion(PigLatinParser.ExpresionContext ctx) {
        return visit(ctx.exprLogica());
    }

    @Override
    public ASTNodo visitExprLogica(PigLatinParser.ExprLogicaContext ctx) {

        if (ctx.getChildCount() == 3) {

            ASTNodo izquierda = visit(ctx.getChild(0));
            String operador = ctx.getChild(1).getText();
            ASTNodo derecha = visit(ctx.getChild(2));

            TipoOperacionBinariaPigLatin tipoOperacion
                    = operador.equals("&&")
                    ? TipoOperacionBinariaPigLatin.AND
                    : TipoOperacionBinariaPigLatin.OR;

            return new OperacionBinariaPigLatin(
                    linea(ctx.getStart()),
                    columna(ctx.getStart()),
                    (ExpresionPigLatin) izquierda,
                    (ExpresionPigLatin) derecha,
                    tipoOperacion
            );
        }

        return visit(ctx.exprRelacional());
    }

    @Override
    public ASTNodo visitExprRelacional(PigLatinParser.ExprRelacionalContext ctx) {

        if (ctx.getChildCount() == 3) {

            ASTNodo izquierda = visit(ctx.getChild(0));
            String operador = ctx.getChild(1).getText();
            ASTNodo derecha = visit(ctx.getChild(2));

            TipoOperacionBinariaPigLatin tipoOperacion = switch (operador) {
                case "==" ->
                    TipoOperacionBinariaPigLatin.IGUALDAD;
                case "!=" ->
                    TipoOperacionBinariaPigLatin.DESIGUALDAD;
                case ">" ->
                    TipoOperacionBinariaPigLatin.MAYOR_QUE;
                case "<" ->
                    TipoOperacionBinariaPigLatin.MENOR_QUE;
                case ">=" ->
                    TipoOperacionBinariaPigLatin.MAYOR_IGUAL_QUE;
                case "<=" ->
                    TipoOperacionBinariaPigLatin.MENOR_IGUAL_QUE;
                default ->
                    throw new IllegalStateException(
                            "Operador relacional no reconocido: " + operador
                    );
            };

            return new OperacionBinariaPigLatin(
                    linea(ctx.getStart()),
                    columna(ctx.getStart()),
                    (ExpresionPigLatin) izquierda,
                    (ExpresionPigLatin) derecha,
                    tipoOperacion
            );
        }

        return visit(ctx.exprAritmetica());
    }

    @Override
    public ASTNodo visitExprAritmetica(PigLatinParser.ExprAritmeticaContext ctx) {

        if (ctx.getChildCount() == 3) {

            ASTNodo izquierda = visit(ctx.getChild(0));
            String operador = ctx.getChild(1).getText();
            ASTNodo derecha = visit(ctx.getChild(2));

            TipoOperacionBinariaPigLatin tipoOperacion
                    = operador.equals("+")
                    ? TipoOperacionBinariaPigLatin.SUMA
                    : TipoOperacionBinariaPigLatin.RESTA;

            return new OperacionBinariaPigLatin(
                    linea(ctx.getStart()),
                    columna(ctx.getStart()),
                    (ExpresionPigLatin) izquierda,
                    (ExpresionPigLatin) derecha,
                    tipoOperacion
            );
        }

        return visit(ctx.termino());
    }

    @Override
    public ASTNodo visitTermino(PigLatinParser.TerminoContext ctx) {

        if (ctx.getChildCount() == 3) {

            ASTNodo izquierda = visit(ctx.getChild(0));
            String operador = ctx.getChild(1).getText();
            ASTNodo derecha = visit(ctx.getChild(2));

            TipoOperacionBinariaPigLatin tipoOperacion
                    = operador.equals("*")
                    ? TipoOperacionBinariaPigLatin.MULTIPLICACION
                    : TipoOperacionBinariaPigLatin.DIVISION;

            return new OperacionBinariaPigLatin(
                    linea(ctx.getStart()),
                    columna(ctx.getStart()),
                    (ExpresionPigLatin) izquierda,
                    (ExpresionPigLatin) derecha,
                    tipoOperacion
            );
        }

        return visit(ctx.factor());
    }

    @Override
    public ASTNodo visitFactor(PigLatinParser.FactorContext ctx) {

        Token token = ctx.getStart();

        // Negación lógica o resta unaria
        if (ctx.NEGACION() != null || ctx.RESTA() != null) {

            ASTNodo nodo = visit(ctx.factor());

            TipoOperacionUnariaPigLatin tipoOperacion
                    = ctx.NEGACION() != null
                    ? TipoOperacionUnariaPigLatin.NEGACION
                    : TipoOperacionUnariaPigLatin.RESTA;

            return new OperacionUnariaPigLatin(
                    linea(token),
                    columna(token),
                    (ExpresionPigLatin) nodo,
                    tipoOperacion
            );
        }

        // Expresión entre paréntesis
        if (ctx.expresion() != null) {
            return visit(ctx.expresion());
        }

        // Valor
        return visit(ctx.valor());
    }

    @Override
    public ASTNodo visitValor(PigLatinParser.ValorContext ctx) {

        if (ctx.valorPrimitivo() != null) {
            return visit(ctx.valorPrimitivo());
        }

        return visit(ctx.valorNoPrimitivo());
    }

    @Override
    public ASTNodo visitValorPrimitivo(PigLatinParser.ValorPrimitivoContext ctx) {

        Token token = ctx.getStart();
        String texto = token.getText();

        Object valor;
        String tipo;

        if (ctx.ENTERO() != null) {
            valor = Integer.parseInt(texto);
            tipo = "numerus";

        } else if (ctx.DECIMAL() != null) {
            valor = Double.parseDouble(texto);
            tipo = "decimalis";

        } else if (ctx.CADENA() != null) {
            valor = texto.substring(1, texto.length() - 1);
            tipo = "textum";

        } else if (ctx.CARACTER() != null) {
            valor = texto.substring(1, texto.length() - 1);
            tipo = "littera";

        } else if (ctx.VERUM() != null) {
            valor = true;
            tipo = "bool";

        } else {
            valor = false;
            tipo = "bool";
        }

        return new LiteralPigLatin(
                linea(token),
                columna(token),
                valor,
                tipo
        );
    }

    @Override
    public ASTNodo visitValorNoPrimitivo(PigLatinParser.ValorNoPrimitivoContext ctx) {

        if (ctx.valorVariable() != null) {
            return visit(ctx.valorVariable());
        }

        if (ctx.valorPosicionArreglo() != null) {
            return visit(ctx.valorPosicionArreglo());
        }

        if (ctx.valorEstructura() != null) {
            return visit(ctx.valorEstructura());
        }

        if (ctx.valorObjeto() != null) {
            return visit(ctx.valorObjeto());
        }

        return visit(ctx.accesoDatosVariables());
    }

    @Override
    public ASTNodo visitValorVariable(PigLatinParser.ValorVariableContext ctx) {
        Token token = ctx.ID().getSymbol();
        return new VariablePigLatin(
                linea(token),
                columna(token),
                token.getText()
        );
    }

    @Override
    public ASTNodo visitValorPosicionArreglo(PigLatinParser.ValorPosicionArregloContext ctx) {
        Token token = ctx.ID().getSymbol();
        List<ExpresionPigLatin> indices = new ArrayList<>();
        for (PigLatinParser.ExpresionContext expresionCtx : ctx.tamanioArreglo().expresion()) {
            ExpresionPigLatin indice = (ExpresionPigLatin) visit(expresionCtx);
            indices.add(indice);
        }
        return new PosicionArregloPigLatin(
                linea(token),
                columna(token),
                token.getText(),
                indices
        );
    }

    @Override
    public ASTNodo visitValorEstructura(PigLatinParser.ValorEstructuraContext ctx) {

        Token token = ctx.getStart();

        List<ExpresionPigLatin> valores = new ArrayList<>();

        for (PigLatinParser.ExpresionContext expresionCtx
                : ctx.valoresLlaves().expresion()) {

            ASTNodo nodo = visit(expresionCtx);

            if (nodo instanceof ExpresionPigLatin expresion) {
                valores.add(expresion);
            }
        }

        return new ValoresEstructuraPigLatin(
                linea(token),
                columna(token),
                valores
        );
    }

    @Override
    public ASTNodo visitValorObjeto(PigLatinParser.ValorObjetoContext ctx) {
        return visit(ctx.instanciaObjeto());
    }

    @Override
    public ASTNodo visitAccesoMiembro(PigLatinParser.AccesoMiembroContext ctx) {
        Token token = ctx.getStart();
        // Acceso a propiedad: .nombre
        if (ctx.ID() != null && ctx.argumento() == null) {
            return new AccesoPropiedadPigLatin(
                    linea(token),
                    columna(token),
                    ctx.ID().getText()
            );
        }

        // Llamada a método: .nombre(...)
        if (ctx.ID() != null && ctx.argumento() != null) {
            List<ExpresionPigLatin> argumentos = new ArrayList<>();
            for (PigLatinParser.ExpresionContext expresionCtx : ctx.argumento().expresion()) {
                ASTNodo nodo = visit(expresionCtx);
                if (nodo instanceof ExpresionPigLatin expresion) {
                    argumentos.add(expresion);
                }
            }
            return new AccesoMetodoPigLatin(
                    linea(token),
                    columna(token),
                    ctx.ID().getText(),
                    argumentos
            );
        }

        // Acceso a arreglo: [indice]
        List<ExpresionPigLatin> indices = new ArrayList<>();
        for (PigLatinParser.ExpresionContext expresionCtx : ctx.tamanioArreglo().expresion()) {
            ASTNodo nodo = visit(expresionCtx);
            if (nodo instanceof ExpresionPigLatin expresion) {
                indices.add(expresion);
            }
        }
        return new AccesoArregloPigLatin(
                linea(token),
                columna(token),
                indices
        );
    }

    @Override
    public ASTNodo visitAccesoDatosVariables(PigLatinParser.AccesoDatosVariablesContext ctx) {

        Token token = ctx.ID().getSymbol();

        List<AccesoDatosPigLatin> accesos = new ArrayList<>();

        for (PigLatinParser.AccesoMiembroContext accesoCtx
                : ctx.accesoMiembro()) {

            ASTNodo nodo = visit(accesoCtx);

            if (nodo instanceof AccesoDatosPigLatin acceso) {
                accesos.add(acceso);
            }
        }

        return new CadenaAccesoPigLatin(
                linea(token),
                columna(token),
                ctx.ID().getText(),
                accesos
        );
    }

    @Override
    public ASTNodo visitDefPrincipal(PigLatinParser.DefPrincipalContext ctx) {
        Token token = ctx.getStart();
        BloqueInstruccionesPigLatin bloque = (BloqueInstruccionesPigLatin) visit(ctx.instruccion());
        return new BloquePrincipalPigLatin(linea(token), columna(token), bloque.getInstrucciones());
    }

    @Override
    public ASTNodo visitInstruccion(PigLatinParser.InstruccionContext ctx) {

        Token token = ctx.getStart();

        List<InstruccionPigLatin> instrucciones = new ArrayList<>();

        for (PigLatinParser.SentenciaContext sentenciaCtx : ctx.sentencia()) {

            ASTNodo nodo = visit(sentenciaCtx);

            if (nodo instanceof InstruccionPigLatin instruccion) {
                instrucciones.add(instruccion);
            }
        }

        return new BloqueInstruccionesPigLatin(
                linea(token),
                columna(token),
                instrucciones
        );
    }

    @Override
    public ASTNodo visitSentencia(PigLatinParser.SentenciaContext ctx) {

        if (ctx.sentenciaFuncionEspecial() != null) {
            return visit(ctx.sentenciaFuncionEspecial());
        }

        return visit(ctx.sentenciaInstruccion());
    }

    @Override
    public ASTNodo visitSentenciaInstruccion(PigLatinParser.SentenciaInstruccionContext ctx) {

        if (ctx.sentenciaSi() != null) {
            return visit(ctx.sentenciaSi());
        }

        if (ctx.sentenciaVariable() != null) {
            return visit(ctx.sentenciaVariable());
        }

        if (ctx.sentenciaCiclo() != null) {
            return visit(ctx.sentenciaCiclo());
        }

        if (ctx.sentenciaLlamarFuncion() != null) {
            return visit(ctx.sentenciaLlamarFuncion());
        }

        return visit(ctx.sentenciaInterrupcion());
    }

    @Override
    public ASTNodo visitSentenciaVariable(PigLatinParser.SentenciaVariableContext ctx) {

        return visit(ctx.asignarVariable());
    }

    @Override
    public ASTNodo visitSentenciaFuncionEspecial(PigLatinParser.SentenciaFuncionEspecialContext ctx) {

        if (ctx.funcionLeerTextoConsola() != null) {
            return visit(ctx.funcionLeerTextoConsola());
        }

        return visit(ctx.funcionImprimirTexto());
    }

    @Override
    public ASTNodo visitFuncionLeerTextoConsola(PigLatinParser.FuncionLeerTextoConsolaContext ctx) {

        Token token = ctx.getStart();

        String nombreVariable = null;

        if (ctx.leerGuardar() != null) {
            nombreVariable = ctx.leerGuardar().ID().getText();
        }

        return new LeerTextoPigLatin(
                linea(token),
                columna(token),
                nombreVariable
        );
    }

    @Override
    public ASTNodo visitFuncion(PigLatinParser.FuncionContext ctx) {

        if (ctx.accesoDatosVariables() != null) {
            return visit(ctx.accesoDatosVariables());
        }

        Token token = ctx.ID().getSymbol();

        List<ExpresionPigLatin> argumentos = new ArrayList<>();

        if (ctx.argumento() != null) {

            for (PigLatinParser.ExpresionContext expresionCtx
                    : ctx.argumento().expresion()) {

                ASTNodo nodo = visit(expresionCtx);

                if (nodo instanceof ExpresionPigLatin expresion) {
                    argumentos.add(expresion);
                }
            }
        }

        return new LlamadaFuncionPigLatin(
                linea(token),
                columna(token),
                ctx.ID().getText(),
                argumentos
        );
    }

    @Override
    public ASTNodo visitFuncionImprimirTexto(PigLatinParser.FuncionImprimirTextoContext ctx) {

        Token token = ctx.getStart();

        List<ExpresionPigLatin> elementos = new ArrayList<>();

        for (org.antlr.v4.runtime.tree.ParseTree hijo : ctx.children) {

            if (hijo instanceof org.antlr.v4.runtime.tree.TerminalNode terminal) {

                Token actual = terminal.getSymbol();

                if (actual.getType() == PigLatinParser.CADENA) {

                    String texto = actual.getText();

                    elementos.add(new LiteralPigLatin(
                            linea(actual),
                            columna(actual),
                            texto.substring(1, texto.length() - 1),
                            "textum"
                    ));

                } else if (actual.getType() == PigLatinParser.ID) {

                    elementos.add(new VariablePigLatin(
                            linea(actual),
                            columna(actual),
                            actual.getText()
                    ));
                }

            } else if (hijo instanceof PigLatinParser.FuncionContext funcionCtx) {

                ASTNodo nodo = visit(funcionCtx);

                if (nodo instanceof ExpresionPigLatin expresion) {
                    elementos.add(expresion);
                }
            }
        }

        return new ImprimirTextoPigLatin(
                linea(token),
                columna(token),
                elementos
        );
    }

    @Override
    public ASTNodo visitSentenciaSi(PigLatinParser.SentenciaSiContext ctx) {

        Token token = ctx.getStart();

        CondicionalPigLatin condicional
                = (CondicionalPigLatin) visit(ctx.condicionalSi());

        List<CondicionalAliterSiPigLatin> alternativas = new ArrayList<>();

        for (PigLatinParser.CondicionalAliterSiContext alternativaCtx
                : ctx.condicionalAliterSi()) {

            alternativas.add(
                    (CondicionalAliterSiPigLatin) visit(alternativaCtx)
            );
        }

        CondicionalAliterPigLatin alternativaFinal = null;

        if (ctx.condicionalAliter() != null) {
            alternativaFinal
                    = (CondicionalAliterPigLatin) visit(ctx.condicionalAliter());
        }

        return new SentenciaSiPigLatin(
                linea(token),
                columna(token),
                condicional,
                alternativas,
                alternativaFinal
        );
    }

    @Override
    public ASTNodo visitCondicionalSi(PigLatinParser.CondicionalSiContext ctx) {

        Token token = ctx.getStart();

        CondicionalPigLatin condicion
                = (CondicionalPigLatin) visit(ctx.condicional());

        BloqueInstruccionesPigLatin bloque
                = (BloqueInstruccionesPigLatin) visit(ctx.seccionInstruccion());

        return new CondicionalPigLatin(
                linea(token),
                columna(token),
                condicion.getCondicion(),
                bloque
        );
    }

    @Override
    public ASTNodo visitCondicional(PigLatinParser.CondicionalContext ctx) {

        Token token = ctx.getStart();

        ExpresionPigLatin condicion
                = (ExpresionPigLatin) visit(ctx.expresion());

        // Se utiliza un bloque vacío porque este nodo intermedio
        // solamente representa la condición.
        return new CondicionalPigLatin(
                linea(token),
                columna(token),
                condicion,
                null
        );
    }

    @Override
    public ASTNodo visitCondicionalAliterSi(PigLatinParser.CondicionalAliterSiContext ctx) {

        Token token = ctx.getStart();

        ExpresionPigLatin condicion
                = (ExpresionPigLatin) visit(ctx.condicional().expresion());

        BloqueInstruccionesPigLatin bloque
                = (BloqueInstruccionesPigLatin) visit(ctx.seccionInstruccion());

        return new CondicionalAliterSiPigLatin(
                linea(token),
                columna(token),
                condicion,
                bloque
        );
    }

    @Override
    public ASTNodo visitCondicionalAliter(PigLatinParser.CondicionalAliterContext ctx) {

        Token token = ctx.getStart();

        BloqueInstruccionesPigLatin bloque
                = (BloqueInstruccionesPigLatin) visit(ctx.seccionInstruccion());

        return new CondicionalAliterPigLatin(
                linea(token),
                columna(token),
                bloque
        );
    }

    @Override
    public ASTNodo visitSeccionInstruccion(PigLatinParser.SeccionInstruccionContext ctx) {

        return visit(ctx.instruccion());
    }

    @Override
    public ASTNodo visitSentenciaCiclo(PigLatinParser.SentenciaCicloContext ctx) {

        if (ctx.cicloDum() != null) {
            return visit(ctx.cicloDum());
        }

        if (ctx.cicloFacereDum() != null) {
            return visit(ctx.cicloFacereDum());
        }

        return visit(ctx.cicloPer());
    }

    @Override
    public ASTNodo visitCondicionalDum(PigLatinParser.CondicionalDumContext ctx) {

        return visit(ctx.expresion());
    }

    @Override
    public ASTNodo visitCicloDum(PigLatinParser.CicloDumContext ctx) {

        Token token = ctx.getStart();

        ExpresionPigLatin condicion = (ExpresionPigLatin) visit(ctx.condicionalDum());

        BloqueInstruccionesPigLatin bloque = (BloqueInstruccionesPigLatin) visit(ctx.seccionInstruccion());

        return new CicloDumPigLatin(
                linea(token),
                columna(token),
                condicion,
                bloque
        );
    }

    @Override
    public ASTNodo visitCicloFacereDum(PigLatinParser.CicloFacereDumContext ctx) {

        Token token = ctx.getStart();

        BloqueInstruccionesPigLatin bloque = (BloqueInstruccionesPigLatin) visit(ctx.seccionInstruccion());

        ExpresionPigLatin condicion = (ExpresionPigLatin) visit(ctx.condicionalDum());

        return new CicloFacereDumPigLatin(
                linea(token),
                columna(token),
                bloque,
                condicion
        );
    }

    @Override
    public ASTNodo visitCicloPer(PigLatinParser.CicloPerContext ctx) {

        Token token = ctx.getStart();

        PigLatinParser.CondicionalPerContext cabecera = ctx.condicionalPer();

        // Inicialización
        ASTNodo inicializacion;

        if (cabecera.asignarVariablePrimitiva() != null) {

            inicializacion = visit(cabecera.asignarVariablePrimitiva());

        } else {

            inicializacion = visit(cabecera.declAsignPrimitivo());
        }

        // Condición
        ExpresionPigLatin condicion = (ExpresionPigLatin) visit(cabecera.expresion());

        // Incremento
        AsignacionPrimitivaPigLatin incremento = (AsignacionPrimitivaPigLatin) visit(cabecera.tipoIncremento());

        // Bloque
        BloqueInstruccionesPigLatin bloque = (BloqueInstruccionesPigLatin) visit(ctx.seccionInstruccion());

        return new CicloPerPigLatin(
                linea(token),
                columna(token),
                inicializacion,
                condicion,
                incremento,
                bloque
        );
    }

    @Override
    public ASTNodo visitSentenciaInterrupcion(PigLatinParser.SentenciaInterrupcionContext ctx) {

        Token token = ctx.getStart();

        TipoInterrupcionPigLatin tipo;

        if (ctx.PERGE() != null) {
            tipo = TipoInterrupcionPigLatin.CONTINUE;
        } else {
            tipo = TipoInterrupcionPigLatin.BREAK;
        }

        return new InterrupcionPigLatin(
                linea(token),
                columna(token),
                tipo
        );
    }

    @Override
    public ASTNodo visitSentenciaLlamarFuncion(PigLatinParser.SentenciaLlamarFuncionContext ctx) {
        Token token = ctx.getStart();
        ExpresionPigLatin llamada = (ExpresionPigLatin) visit(ctx.funcion());

        return new SentenciaLlamadaPigLatin(
                linea(token),
                columna(token),
                llamada
        );
    }

}
