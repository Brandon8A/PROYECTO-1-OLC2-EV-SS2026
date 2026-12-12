/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.funcion.Funcion;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.estructura.Estructura;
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
import com.mycompany.y.yBaseVisitor;
import com.mycompany.y.yParser;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.Token;

/**
 *
 * @author brandon
 */
public class ASTBuilderY extends yBaseVisitor<ASTNodo> {

    //Funciones que obtienen la linea y columna del token que esta en turno
    private int linea(Token token) {
        return token.getLine();
    }

    private int columna(Token token) {
        return token.getCharPositionInLine();
    }

    @Override
    public ASTNodo visitEstructura(yParser.EstructuraContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        List<ASTNodo> atributos = new ArrayList<>();

        for (var atributoCtx : ctx.atributo()) {
            ASTNodo atributo = visit(atributoCtx);

            if (atributo != null) {
                atributos.add(atributo);
            }
        }

        return new Estructura(
                linea(token),
                columna(token),
                nombre,
                atributos
        );
    }

    @Override
    public ASTNodo visitDefDatoPrimitivo(
            yParser.DefDatoPrimitivoContext ctx) {

        Token token = ctx.getStart();

        var tipoDatoId = ctx.tipoDatoId();

        String tipo = tipoDatoId.tipoDato().getText();
        String nombre = tipoDatoId.ID().getText();

        if (esTipoPrimitivo(tipoDatoId.tipoDato())) {

            return new AtributoPrimitivo(
                    linea(token),
                    columna(token),
                    tipo,
                    nombre
            );

        }

        return new AtributoEstructura(
                linea(token),
                columna(token),
                tipo,
                nombre
        );
    }

    private boolean esTipoPrimitivo(yParser.TipoDatoContext ctx) {

        int tipo = ctx.getStart().getType();

        return tipo == yParser.ENTERO
                || tipo == yParser.CADENA
                || tipo == yParser.FLOTANTE
                || tipo == yParser.CARACTER
                || tipo == yParser.BOOL;
    }

    @Override
    public ASTNodo visitDefDatoArreglo(
            yParser.DefDatoArregloContext ctx) {

        Token token = ctx.getStart();

        var tipoDatoId = ctx.tipoDatoId();

        String tipo = tipoDatoId.tipoDato().getText();
        String nombre = tipoDatoId.ID().getText();

        List<Expresion> dimensiones = new ArrayList<>();

        for (var expresionCtx : ctx.dimensionArreglo().expresion()) {

            Expresion expresion
                    = (Expresion) visit(expresionCtx);

            dimensiones.add(expresion);
        }

        return new AtributoArreglo(
                linea(token),
                columna(token),
                tipo,
                nombre,
                dimensiones
        );
    }

    @Override
    public ASTNodo visitDefDatoEstructura(
            yParser.DefDatoEstructuraContext ctx) {

        Token token = ctx.getStart();

        String tipo = ctx.tipoEstructura().getText();
        String nombre = ctx.ID().getText();

        return new AtributoEstructura(
                linea(token),
                columna(token),
                tipo,
                nombre
        );
    }

    /**
     * Con esta funcion se buscar crear un Nodo de tipo DeclaracionVariable
     *
     * crearAsignDatoPrimitivo: defDatoPrimitivo ASIGNACION expresion;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitCrearAsignDatoPrimitivo(yParser.CrearAsignDatoPrimitivoContext ctx) {
        String tipo = ctx.defDatoPrimitivo().tipoDatoId().tipoDato().getText();
        String nombre = ctx.defDatoPrimitivo().tipoDatoId().ID().getText();
        Expresion valor = (Expresion) visit(ctx.expresion());

        Token tokenActual = ctx.getStart();

        return new DeclararVariable(linea(tokenActual), columna(tokenActual), tipo, nombre, valor);
    }

    /**
     * Esta funcion crea el nodo para las variables creadas sin ser
     * inicializadas
     *
     * crearVariable: declVariable;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitCrearVariable(yParser.CrearVariableContext ctx) {

        yParser.DeclVariableContext declaracion = ctx.declVariable();

        //Condicional para saber si la declaracion es de tipo primitivo
        if (declaracion.defDatoPrimitivo() != null) {
            var tipoDatoId = declaracion.defDatoPrimitivo().tipoDatoId();
            Token tokenActual = ctx.getStart();

            return new DeclararVariable(linea(tokenActual), columna(tokenActual), tipoDatoId.tipoDato().getText(), tipoDatoId.ID().getText(), null);
        }

        return visitChildren(ctx);

    }

    /**
     *
     * asignarVariable: asignVariable;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitAsignarVariable(yParser.AsignarVariableContext ctx) {

        return visit(ctx.asignVariable());
    }

    /**
     * Esta funcion esta pensada para la asignacion de un nuevo valor a
     * variables ya declaradas
     *
     * asignVariable: ID ASIGNACION expresion | asignValIndiceArreglo |
     * asignValEstructura | asignValAtributoEstructura ;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitAsignVariable(yParser.AsignVariableContext ctx) {
        Token tokenActual = ctx.getStart();

        //Creando informacion de la variable a la que se le esta asignando un nuevo valor
        Variable variable = new Variable(linea(tokenActual), columna(tokenActual), ctx.ID().getText());

        //Valor nuevo asignado a la variable
        Expresion valor = (Expresion) visit(ctx.expresion());

        return new Asignacion(linea(tokenActual), columna(tokenActual), variable, valor);
    }

    //*******************CONSTRUIR EXPRESIONES***********************
    /**
     * Esta funcion esta pensada para reconoces expresiones aritmeticas (sumas y
     * restas) o valores
     *
     * exprAritmetica: exprAritmetica (SUMA | RESTA) termino | termino ;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitExprAritmetica(yParser.ExprAritmeticaContext ctx) {

        //Condicional para saber si existe una expresion aritmetica (suma o resta)
        //Si no existe exprAritmetica, se obtiene solo el valor de termino
        if (ctx.exprAritmetica() == null && ctx.termino() != null) {
            return visit(ctx.termino());
        }

        //Crear exprAritmetica
        Expresion izquierda = (Expresion) visit(ctx.exprAritmetica());

        Expresion derecha = (Expresion) visit(ctx.termino());

        String operador = ctx.getChild(1).getText();

        Token tokenActual = ctx.getStart();

        return new OperacionAritmetica(linea(tokenActual), columna(tokenActual), izquierda, operador, derecha);
    }

    /**
     *
     * factor: NEGACION factor | RESTA factor | '(' expresion ')' | valor ;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitFactor(yParser.FactorContext ctx) {

        // Negación lógica o aritmética unaria.
        if (ctx.factor() != null) {

            Expresion operando = (Expresion) visit(ctx.factor());

            Token token = ctx.getStart();

            return new OperacionUnaria(
                    linea(token),
                    columna(token),
                    ctx.getChild(0).getText(),
                    operando
            );
        }

        // Expresión entre paréntesis.
        if (ctx.expresion() != null) {
            return visit(ctx.expresion());
        }

        // Valor primitivo, variable, estructura o arreglo.
        if (ctx.valor() != null) {
            return visit(ctx.valor());
        }

        return visitChildren(ctx);
    }

    /**
     * Esta funcion esta pensada para crear variables literales (datos
     * primitivos)
     *
     * valorPrimitivo: tipoPrimitivo;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitValorPrimitivo(yParser.ValorPrimitivoContext ctx) {
        Token token = ctx.getStart();

        String texto = ctx.getText();

        Object valor;
        String tipo;

        if (ctx.tipoPrimitivo().entero() != null) {
            valor = Integer.parseInt(texto);
            tipo = "entero";

        } else if (ctx.tipoPrimitivo().decimal() != null) {
            valor = Double.parseDouble(texto);
            tipo = "flotante";

        } else if (ctx.tipoPrimitivo().cadena() != null) {
            valor = texto.substring(1, texto.length() - 1);
            tipo = "cadena";

        } else if (ctx.tipoPrimitivo().caracter() != null) {
            valor = texto.substring(1, texto.length() - 1);
            tipo = "caracter";

        } else if (ctx.tipoPrimitivo().verdadero() != null) {
            valor = true;
            tipo = "bool";

        } else {
            valor = false;
            tipo = "bool";
        }

        return new Literal(linea(token), columna(token), valor, tipo);
    }

    //*******************BLOQUES INSTRUCCIONES************************
    /**
     *
     * instrucciones: (SALTO_LINEA* instruccion)* SALTO_LINEA*;
     *
     * @param ctx
     * @return
     */
    /*
    @Override
    public ASTNodo visitInstrucciones(yParser.InstruccionesContext ctx) {

        //Lista que almacenara todas las instrucciones
        List<Instruccion> instrucciones = new ArrayList<>();

        //Ciclo para recorrer todas las instrucciones y almacenarlas en la lista
        for (var instruccionCtx : ctx.instruccion()) {

            //OBtener instruccion
            ASTNodo nodo = visit(instruccionCtx);

            //Condicional para saber si el nodo obtenido es una instancia de Instruccion
            //Si es una instancia la almacena en la lista
            if (nodo instanceof Instruccion) {
                instrucciones.add((Instruccion) nodo);
            }
        }

        Token token = ctx.getStart();

        return new Bloque(
                linea(token),
                columna(token),
                instrucciones
        );
    }
     */
    @Override
    public ASTNodo visitInstrucciones(yParser.InstruccionesContext ctx) {

        List<Instruccion> instrucciones = new ArrayList<>();

        for (var instruccionCtx : ctx.instruccion()) {

            ASTNodo nodo = visit(instruccionCtx);

            System.out.println(
                    "Instrucción encontrada: "
                    + instruccionCtx.getText()
            );

            System.out.println(
                    "Nodo construido: "
                    + (nodo == null
                            ? "NULL"
                            : nodo.getClass().getSimpleName())
            );

            if (nodo instanceof Instruccion instruccion) {
                instrucciones.add(instruccion);
            } else {
                System.out.println("ADVERTENCIA: No se agregó al bloque.");
            }
        }

        Token token = ctx.getStart();

        return new Bloque(
                linea(token),
                columna(token),
                instrucciones
        );
    }

    @Override
    public ASTNodo visitInstruccion(yParser.InstruccionContext ctx) {
        return visit(ctx.contenidoInstruccion());
    }

    //*************************FUNCIONES**********************
    private List<Parametro> construirParametros(
            yParser.DefinirFuncionContext ctx) {

        List<Parametro> parametros = new ArrayList<>();

        for (var parametroCtx : ctx.parametro()) {

            for (var tipoParametroCtx : parametroCtx.tipoParametro()) {

                Token token = tipoParametroCtx.getStart();

                String tipo = "";
                String nombre = "";
                String categoria = "";

                // Parámetro primitivo
                if (tipoParametroCtx.parametroDatoPrimitivo() != null) {

                    var dato = tipoParametroCtx
                            .parametroDatoPrimitivo()
                            .tipoDatoId();

                    tipo = dato.tipoDato().getText();
                    nombre = dato.ID().getText();
                    categoria = "primitivo";
                } // Parámetro de estructura
                else if (tipoParametroCtx.parametroEstructura() != null) {

                    var dato = tipoParametroCtx.parametroEstructura();

                    tipo = dato.tipoEstructura().getText();
                    nombre = dato.ID().getText();
                    categoria = "estructura";
                } // Parámetro de arreglo
                else if (tipoParametroCtx.parametroArreglo() != null) {

                    var dato = tipoParametroCtx.parametroArreglo();

                    tipo = dato.tipoArreglo().getText();
                    nombre = dato.ID().getText();
                    categoria = "arreglo";
                }

                parametros.add(
                        new Parametro(
                                linea(token),
                                columna(token),
                                tipo,
                                nombre,
                                categoria
                        )
                );
            }
        }

        return parametros;
    }

    /**
     *
     * funcionSinRetorno: definirFuncion DOS_PUNTOS SALTO_LINEA+ INDENT
     * instrucciones DEDENT;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitFuncionSinRetorno(yParser.FuncionSinRetornoContext ctx) {

        var definir = ctx.definirFuncion();

        String nombre = ctx.definirFuncion().ID().getText();

        List<Parametro> parametros = construirParametros(definir);

        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());

        Token token = ctx.getStart();

        return new Funcion(
                nombre,
                "vacio",
                cuerpo,
                parametros,
                linea(token),
                columna(token)
        );
    }

    /**
     *
     * funcionConRetorno: definirFuncion FLECHA tipoRetorno DOS_PUNTOS
     * SALTO_LINEA+ INDENT instrucciones DEDENT;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitFuncionConRetorno(yParser.FuncionConRetornoContext ctx) {

        var definir = ctx.definirFuncion();

        //Nombre de la funcion
        String nombre = ctx.definirFuncion().ID().getText();

        //Tipo de retorno de la funcion
        String tipoRetorno = ctx.tipoRetorno().getText();

        List<Parametro> parametros = construirParametros(definir);

        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());

        Token token = ctx.getStart();

        return new Funcion(
                nombre,
                tipoRetorno,
                cuerpo,
                parametros,
                linea(token),
                columna(token)
        );
    }

    @Override
    public ASTNodo visitPrograma(yParser.ProgramaContext ctx) {

        List<ASTNodo> estructuras = new ArrayList<>();
        List<Funcion> funciones = new ArrayList<>();

        Token token = ctx.getStart();

        System.out.println(
                "¿Existe defEstructuras?: "
                + (ctx.defEstructuras() != null)
        );

        System.out.println(
                "¿Existe defFunciones?: "
                + (ctx.defFunciones() != null)
        );

        // Procesar las estructuras, si existen.
        if (ctx.defEstructuras() != null) {

            for (var estructuraCtx : ctx.defEstructuras().estructura()) {

                ASTNodo estructura = visit(estructuraCtx);

                if (estructura != null) {
                    estructuras.add(estructura);
                }
            }
        }

        // Procesar las funciones.
        if (ctx.defFunciones() != null) {

            for (var funcionCtx : ctx.defFunciones().tipoFuncion()) {

                ASTNodo funcion = visit(funcionCtx);

                if (funcion instanceof Funcion) {
                    funciones.add((Funcion) funcion);
                }
            }
        }

        return new Programa(
                linea(token),
                columna(token),
                estructuras,
                funciones
        );
    }

    @Override
    public ASTNodo visitExprLogica(yParser.ExprLogicaContext ctx) {

        // Caso base: expresión relacional.
        if (ctx.exprLogica().isEmpty()) {
            return visit(ctx.exprRelacional());
        }

        // Obtener las expresiones izquierda y derecha.
        Expresion izquierda = (Expresion) visit(ctx.exprLogica(0));
        Expresion derecha = (Expresion) visit(ctx.exprLogica(1));

        // Obtener el operador lógico.
        String operador = ctx.getChild(1).getText();

        Token token = ctx.getStart();

        return new OperacionLogica(
                linea(token),
                columna(token),
                izquierda,
                operador,
                derecha
        );
    }

    @Override
    public ASTNodo visitExprRelacional(yParser.ExprRelacionalContext ctx) {

        // Caso base: expresión aritmética.
        if (ctx.exprRelacional() == null) {
            return visit(ctx.exprAritmetica());
        }

        Expresion izquierda = (Expresion) visit(ctx.exprRelacional());
        Expresion derecha = (Expresion) visit(ctx.exprAritmetica());

        String operador = ctx.getChild(1).getText();

        Token token = ctx.getStart();

        return new OperacionRelacional(
                linea(token),
                columna(token),
                izquierda,
                operador,
                derecha
        );
    }

    /**
     *
     * condicional: '(' expresion ')';
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitCondicional(yParser.CondicionalContext ctx) {
        return visit(ctx.expresion());
    }

    @Override
    public ASTNodo visitSentenciaSino(yParser.SentenciaSinoContext ctx) {

        Expresion condicion = (Expresion) visit(ctx.condicional());

        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());

        Token token = ctx.getStart();

        return new RamaCondicional(
                linea(token),
                columna(token),
                condicion,
                cuerpo,
                "SiNo"
        );
    }

    @Override
    public ASTNodo visitSentenciaContrario(yParser.SentenciaContrarioContext ctx) {
        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());
        Token tokenActual = ctx.getStart();
        return new Contrario(linea(tokenActual), columna(tokenActual), cuerpo);
    }

    @Override
    public ASTNodo visitSentenciaSi(yParser.SentenciaSiContext ctx) {

        List<RamaCondicional> ramas = new ArrayList<>();

        Token token = ctx.getStart();

        //  Construir la condición principal (SI).
        Expresion condicionPrincipal
                = (Expresion) visit(ctx.condicional());

        //  Construir el bloque principal.
        Bloque cuerpoPrincipal
                = (Bloque) visit(ctx.instrucciones());

        ramas.add(
                new RamaCondicional(
                        linea(token),
                        columna(token),
                        condicionPrincipal,
                        cuerpoPrincipal,
                        "Si"
                )
        );

        //  Procesar todas las ramas SINO.
        for (var sinoCtx : ctx.sentenciaSino()) {

            RamaCondicional rama
                    = (RamaCondicional) visit(sinoCtx);

            ramas.add(rama);
        }

        // Procesar CONTRARIO, si existe.
        Contrario contrario = null;

        if (ctx.sentenciaContrario() != null) {

            contrario = (Contrario) visit(ctx.sentenciaContrario());
        }

        // Construir el nodo principal.
        return new Condicional(
                linea(token),
                columna(token),
                ramas,
                contrario
        );
    }

    @Override
    public ASTNodo visitValorVariable(yParser.ValorVariableContext ctx) {

        Token token = ctx.getStart();

        return new Variable(
                linea(token),
                columna(token),
                ctx.ID().getText()
        );
    }

    @Override
    public ASTNodo visitFuncionImprimir(yParser.FuncionImprimirContext ctx) {

        Expresion expresion = (Expresion) visit(ctx.expresion());

        Token token = ctx.getStart();

        return new Imprimir(
                linea(token),
                columna(token),
                expresion
        );
    }

    @Override
    public ASTNodo visitRetornarFuncion(
            yParser.RetornarFuncionContext ctx) {

        Token token = ctx.getStart();

        return new Retornar(
                linea(token),
                columna(token),
                null
        );
    }

    @Override
    public ASTNodo visitRetornarValor(
            yParser.RetornarValorContext ctx) {

        Token token = ctx.getStart();

        Expresion expresion = (Expresion) visit(ctx.expresion());

        return new Retornar(
                linea(token),
                columna(token),
                expresion
        );
    }

    //***********************CICLOS****************************
    @Override
    public ASTNodo visitSentenciaPara(yParser.SentenciaParaContext ctx) {

        Token tokenActual = ctx.getStart();

        // Obtener la inicialización
        ASTNodo inicializacion = visit(ctx.inicializacionPara());

        // Obtener la condición
        Expresion condicion = (Expresion) visit(ctx.condicionPara());

        // Obtener la actualización
        ASTNodo actualizacion = visit(ctx.actualizacionPara());

        // Obtener el bloque de instrucciones
        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());

        return new Para(
                linea(tokenActual),
                columna(tokenActual),
                inicializacion,
                condicion,
                actualizacion,
                cuerpo
        );
    }

    @Override
    public ASTNodo visitAsignacionAbreviada(
            yParser.AsignacionAbreviadaContext ctx) {

        Token token = ctx.getStart();

        String variable = ctx.ID().getText();
        String operador = ctx.getChild(1).getText();

        return new AsignacionIncremental(
                linea(token),
                columna(token),
                variable,
                operador
        );
    }

    /**
     * sentenciaMientrasHacer: MIENTRAS '(' expresion ')' HACER SALTO_LINEA+
     * INDENT instrucciones DEDENT;
     *
     * @param ctx
     * @return
     */
    @Override
    public ASTNodo visitSentenciaMientrasHacer(yParser.SentenciaMientrasHacerContext ctx) {
        Token tokeanActual = ctx.getStart();

        //Obtener condicion
        Expresion condicion = (Expresion) visit(ctx.expresion());

        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());

        return new MientrasHacer(
                linea(tokeanActual),
                columna(tokeanActual),
                condicion,
                cuerpo);
    }

    @Override
    public ASTNodo visitSentenciaHacerMientras(yParser.SentenciaHacerMientrasContext ctx) {
        Token tokenaActual = ctx.getStart();
        Bloque cuerpo = (Bloque) visit(ctx.instrucciones());
        Expresion condicion = (Expresion) visit(ctx.expresion());

        return new HacerMientras(
                linea(tokenaActual),
                columna(tokenaActual),
                condicion,
                cuerpo);
    }

    @Override
    public ASTNodo visitSentenciaElegir(
            yParser.SentenciaElegirContext ctx) {

        Token token = ctx.getStart();

        // Expresión que se evalúa en elegir
        Expresion expresion
                = (Expresion) visit(ctx.expresion());

        // Recopilar todos los casos
        List<Caso> casos = new ArrayList<>();

        for (var casoCtx : ctx.bloqueCaso()) {
            Caso caso = (Caso) visit(casoCtx);
            casos.add(caso);
        }

        // Obtener el bloque siempre, si existe
        Siempre siempre = null;

        if (ctx.bloqueSiempre() != null) {
            siempre = (Siempre) visit(ctx.bloqueSiempre());
        }

        return new Elegir(
                linea(token),
                columna(token),
                expresion,
                casos,
                siempre
        );
    }

    @Override
    public ASTNodo visitBloqueCaso(
            yParser.BloqueCasoContext ctx) {

        Token token = ctx.getStart();

        Expresion expresion
                = (Expresion) visit(ctx.expresion());

        Bloque cuerpo
                = (Bloque) visit(ctx.instrucciones());

        return new Caso(
                linea(token),
                columna(token),
                expresion,
                cuerpo
        );
    }

    @Override
    public ASTNodo visitBloqueSiempre(
            yParser.BloqueSiempreContext ctx) {

        Token token = ctx.getStart();

        Bloque cuerpo
                = (Bloque) visit(ctx.instrucciones());

        return new Siempre(
                linea(token),
                columna(token),
                cuerpo
        );
    }

    @Override
    public ASTNodo visitRomper(yParser.RomperContext ctx) {

        Token token = ctx.getStart();

        return new Romper(
                linea(token),
                columna(token)
        );
    }

}
