/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.AtributoClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ImportacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.MiembroClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.PaqueteZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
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
import com.mycompany.zetariano.ZetarianoBaseVisitor;
import com.mycompany.zetariano.ZetarianoParser;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 *
 * @author brandon
 */
public class ASTBuilderZetariano extends ZetarianoBaseVisitor<ASTNodo> {

    private int linea(Token token) {
        return token.getLine();
    }

    private int columna(Token token) {
        return token.getCharPositionInLine();
    }

    @Override
    public ASTNodo visitPrograma(ZetarianoParser.ProgramaContext ctx) {

        Token token = ctx.getStart();

        List<PaqueteZ> paquetes = new ArrayList<>();
        List<ImportacionZ> importaciones = new ArrayList<>();
        List<ClaseZ> clases = new ArrayList<>();

        // PAQUETES
        for (var paqueteCtx : ctx.defPackage()) {

            ASTNodo nodo = visit(paqueteCtx);

            if (nodo instanceof PaqueteZ paquete) {
                paquetes.add(paquete);
            }
        }

        // IMPORTACIONES
        for (var importCtx : ctx.defImport()) {

            ASTNodo nodo = visit(importCtx);

            if (nodo instanceof ImportacionZ importacion) {
                importaciones.add(importacion);
            }
        }

        // CLASES
        for (var claseCtx : ctx.defClase()) {

            ASTNodo nodoClase = visit(claseCtx);

            if (nodoClase instanceof ClaseZ clase) {
                clases.add(clase);
            }
        }

        return new ProgramaZ(
                linea(token),
                columna(token),
                paquetes,
                importaciones,
                clases
        );
    }

    @Override
    public ASTNodo visitDefPackage(ZetarianoParser.DefPackageContext ctx) {

        Token token = ctx.getStart();

        String ruta = ctx.pathPackage().getText();

        return new PaqueteZ(
                linea(token),
                columna(token),
                ruta
        );
    }

    @Override
    public ASTNodo visitDefImport(ZetarianoParser.DefImportContext ctx) {

        Token token = ctx.getStart();

        String ruta = ctx.pathImport().getText();

        return new ImportacionZ(
                linea(token),
                columna(token),
                ruta
        );
    }

    @Override
    public ASTNodo visitDefClase(ZetarianoParser.DefClaseContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        String clasePadre = null;

        if (ctx.herencia() != null) {
            clasePadre = ctx.herencia().ID().getText();
        }

        List<MiembroClaseZ> miembros = new ArrayList<>();

        for (var miembroCtx : ctx.instruccionesClase().miembroClase()) {

            ASTNodo nodo = visit(miembroCtx);

            if (nodo instanceof MiembroClaseZ miembro) {
                miembros.add(miembro);
            }
        }

        return new ClaseZ(
                linea(token),
                columna(token),
                nombre,
                clasePadre,
                miembros
        );
    }

    @Override
    public ASTNodo visitAtributoClase(ZetarianoParser.AtributoClaseContext ctx) {

        Token token = ctx.getStart();

        // MODIFICADOR DE ACCESO
        String modificadorAcceso = null;

        if (ctx.modificadorAcceso() != null) {
            modificadorAcceso = ctx.modificadorAcceso().getText();
        }

        // DECLARACIÓN DEL ATRIBUTO
        ASTNodo declaracion = null;

        if (ctx.declararVariable() != null) {
            declaracion = visit(ctx.declararVariable());
        }

        /*
     * La declaración con asignación inicial se integrará
     * cuando implementemos los visitors de asignaciones.
         */
        if (declaracion == null) {
            return null;
        }

        return new AtributoClaseZ(
                linea(token),
                columna(token),
                modificadorAcceso,
                declaracion
        );
    }

    @Override
    public ASTNodo visitCrearVariable(ZetarianoParser.CrearVariableContext ctx) {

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
    public ASTNodo visitDeclararVariable(ZetarianoParser.DeclararVariableContext ctx) {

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
    public ASTNodo visitVariable(ZetarianoParser.VariableContext ctx) {

        Token token = ctx.getStart();

        TipoDatoZ tipo = (TipoDatoZ) visit(ctx.tipoDato());

        String nombre = ctx.ID().getText();

        return new DeclaracionVariableZ(
                linea(token),
                columna(token),
                tipo,
                nombre
        );
    }

    @Override
    public ASTNodo visitArreglo(ZetarianoParser.ArregloContext ctx) {

        Token token = ctx.getStart();

        TipoDatoZ tipo = (TipoDatoZ) visit(ctx.tipoDato());

        String nombre = ctx.ID().getText();

        int dimensiones = ctx.dimensionArreglo().size();

        return new DeclaracionArregloZ(
                linea(token),
                columna(token),
                tipo,
                nombre,
                dimensiones
        );
    }

    @Override
    public ASTNodo visitObjeto(ZetarianoParser.ObjetoContext ctx) {

        Token token = ctx.getStart();

        TipoDatoZ tipo = (TipoDatoZ) visit(ctx.tipoObjeto());

        String nombre = ctx.ID().getText();

        return new DeclaracionObjetoZ(
                linea(token),
                columna(token),
                tipo,
                nombre
        );
    }

    @Override
    public ASTNodo visitTipoDato(ZetarianoParser.TipoDatoContext ctx) {

        if (ctx.tipoPrimitivo() != null) {
            return visit(ctx.tipoPrimitivo());
        }

        if (ctx.tipoObjeto() != null) {
            return visit(ctx.tipoObjeto());
        }

        return null;
    }

    @Override
    public ASTNodo visitTipoPrimitivo(ZetarianoParser.TipoPrimitivoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.getText();

        return new TipoDatoZ(
                linea(token),
                columna(token),
                nombre,
                true
        );
    }

    @Override
    public ASTNodo visitTipoObjeto(ZetarianoParser.TipoObjetoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        return new TipoDatoZ(
                linea(token),
                columna(token),
                nombre,
                false
        );
    }

    private List<ParametroZ> construirParametros(ZetarianoParser.ParametroContext ctx) {

        List<ParametroZ> parametros = new ArrayList<>();

        if (ctx == null) {
            return parametros;
        }

        for (var variableCtx : ctx.variable()) {

            Token token = variableCtx.getStart();

            TipoDatoZ tipo = (TipoDatoZ) visit(variableCtx.tipoDato());

            String nombre = variableCtx.ID().getText();

            parametros.add(new ParametroZ(
                    linea(token),
                    columna(token),
                    tipo,
                    nombre
            )
            );
        }

        return parametros;
    }

    @Override
    public ASTNodo visitConstructor(ZetarianoParser.ConstructorContext ctx) {

        Token token = ctx.getStart();

        String modificadorAcceso = null;

        if (ctx.modificadorAcceso() != null) {
            modificadorAcceso = ctx.modificadorAcceso().getText();
        }

        String nombre = ctx.tipoObjeto().ID().getText();

        List<ParametroZ> parametros
                = construirParametros(ctx.parametro());

        BloqueZ cuerpo = construirBloque(ctx.seccionInstrucciones());

        return new ConstructorZ(
                linea(token),
                columna(token),
                modificadorAcceso,
                nombre,
                parametros,
                cuerpo
        );
    }

    @Override
    public ASTNodo visitFuncion(ZetarianoParser.FuncionContext ctx) {

        String modificadorAcceso = null;

        boolean sobrescribe = ctx.modificadorSobrescritura() != null;

        if (ctx.modificadorAcceso() != null) {
            modificadorAcceso = ctx.modificadorAcceso().getText();
        }

        if (ctx.funcionSinRetorno() != null) {

            return construirFuncionSinRetorno(
                    ctx.funcionSinRetorno(),
                    modificadorAcceso,
                    sobrescribe
            );
        }

        if (ctx.funcionConRetorno() != null) {

            return construirFuncionConRetorno(
                    ctx.funcionConRetorno(),
                    modificadorAcceso,
                    sobrescribe
            );
        }

        return null;
    }

    private FuncionZ construirFuncionSinRetorno(ZetarianoParser.FuncionSinRetornoContext ctx, String modificadorAcceso, boolean sobrescribe) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        List<ParametroZ> parametros = construirParametros(ctx.parametro());

        BloqueZ cuerpo = construirBloque(ctx.seccionInstrucciones());

        return new FuncionZ(
                linea(token),
                columna(token),
                modificadorAcceso,
                sobrescribe,
                null,
                nombre,
                parametros,
                cuerpo,
                true
        );
    }

    private FuncionZ construirFuncionConRetorno(ZetarianoParser.FuncionConRetornoContext ctx, String modificadorAcceso, boolean sobrescribe) {

        Token token = ctx.getStart();

        TipoDatoZ tipoRetorno
                = (TipoDatoZ) visit(ctx.tipoDato());

        String nombre = ctx.ID().getText();

        List<ParametroZ> parametros
                = construirParametros(ctx.parametro());

        BloqueZ cuerpo = construirBloque(ctx.instrucciones(), token);

        return new FuncionZ(
                linea(token),
                columna(token),
                modificadorAcceso,
                sobrescribe,
                tipoRetorno,
                nombre,
                parametros,
                cuerpo,
                false
        );
    }

    private BloqueZ construirBloque(ZetarianoParser.SeccionInstruccionesContext ctx) {

        if (ctx == null) {
            return null;
        }

        return construirBloque(ctx.instrucciones(), ctx.getStart());
    }

    private BloqueZ construirBloque(List<ZetarianoParser.InstruccionesContext> instrucciones, Token token) {

        List<InstruccionZ> lista = new ArrayList<>();

        for (var instruccionCtx : instrucciones) {

            ASTNodo nodo = visit(instruccionCtx);

            if (nodo instanceof InstruccionZ instruccion) {
                lista.add(instruccion);
            }
        }

        return new BloqueZ(
                linea(token),
                columna(token),
                lista
        );
    }

    @Override
    public ASTNodo visitInstrucciones(ZetarianoParser.InstruccionesContext ctx) {

        if (ctx.crearVariable() != null) {
            return visit(ctx.crearVariable());
        }

        if (ctx.sentencia() != null) {
            return visit(ctx.sentencia());
        }

        return null;
    }

    private List<ExpresionZ> construirArgumentos(ZetarianoParser.ArgumentoContext ctx) {

        List<ExpresionZ> argumentos = new ArrayList<>();

        if (ctx == null) {
            return argumentos;
        }

        for (var expresionCtx : ctx.expresion()) {

            ASTNodo nodo = visit(expresionCtx);

            if (nodo instanceof ExpresionZ expresion) {
                argumentos.add(expresion);
            }
        }

        return argumentos;
    }

    @Override
    public ASTNodo visitAccesoMiembro(ZetarianoParser.AccesoMiembroContext ctx) {
        Token token = ctx.getStart();

        // EXPRESIÓN BASE: THIS O ID
        String nombreBase = ctx.getChild(0).getText();

        // ExpresionZ base = new IdentificadorZ(linea(token), columna(token), nombreBase);
        ExpresionZ base = new IdentificadorZ(linea(token), columna(token), nombreBase);

        List<AccesoZ> accesos = new ArrayList<>();

        // RECORRER LOS ACCESOS EN EL ORDEN ORIGINAL
        int i = 1;

        while (i < ctx.getChildCount()) {

            ParseTree hijo = ctx.getChild(i);

            String texto = hijo.getText();

            // ACCESO A PROPIEDAD: . ID
            if (texto.equals(".")) {
                TerminalNode identificador = (TerminalNode) ctx.getChild(i + 1);
                Token tokenID = identificador.getSymbol();
                accesos.add(new AccesoPropiedadZ(linea(tokenID), columna(tokenID), identificador.getText()));
                i += 2;

                // LLAMADA A MÉTODO: ( argumento? )
            } else if (texto.equals("(")) {

                Token tokenParentesis = ((TerminalNode) hijo).getSymbol();

                ZetarianoParser.ArgumentoContext argumentoCtx = null;

                if (i + 1 < ctx.getChildCount()
                        && ctx.getChild(i + 1) instanceof ZetarianoParser.ArgumentoContext argumento) {

                    argumentoCtx = argumento;
                }

                List<ExpresionZ> argumentos = construirArgumentos(argumentoCtx);

                accesos.add(new LlamadaMetodoZ(
                        linea(tokenParentesis),
                        columna(tokenParentesis),
                        argumentos
                ));

                // Saltar hasta después del paréntesis de cierre.
                i += argumentoCtx == null ? 2 : 3;

                // ACCESO A ÍNDICE: [ expresion ]
            } else if (texto.equals("[")) {

                Token tokenCorchete = ((TerminalNode) hijo).getSymbol();

                ZetarianoParser.ExpresionContext expresionCtx = (ZetarianoParser.ExpresionContext) ctx.getChild(i + 1);

                ExpresionZ indice = (ExpresionZ) visit(expresionCtx);

                accesos.add(new AccesoIndiceZ(
                        linea(tokenCorchete),
                        columna(tokenCorchete),
                        indice
                ));
                i += 3;
            } else {
                // Protección ante un elemento inesperado.
                i++;
            }
        }

        return new AccesoMiembroZ(
                linea(token),
                columna(token),
                base,
                accesos
        );
    }

    @Override
    public ASTNodo visitValorDatoObjeto(ZetarianoParser.ValorDatoObjetoContext ctx) {
        return visit(ctx.accesoMiembro());
    }

    private ExpresionZ construirOperacionBinaria(ParserRuleContext ctx) {

        Token token = ctx.getStart();

        ASTNodo nodoIzquierdo = visit(ctx.getChild(0));
        String operador = ctx.getChild(1).getText();
        ASTNodo nodoDerecho = visit(ctx.getChild(2));

        if (!(nodoIzquierdo instanceof ExpresionZ izquierda)
                || !(nodoDerecho instanceof ExpresionZ derecha)) {
            return null;
        }

        return new OperacionBinariaZ(
                linea(token),
                columna(token),
                izquierda,
                operador,
                derecha
        );
    }

    @Override
    public ASTNodo visitExpresion(ZetarianoParser.ExpresionContext ctx) {

        return visit(ctx.exprLogica());
    }

    @Override
    public ASTNodo visitExprLogica(ZetarianoParser.ExprLogicaContext ctx) {

        if (ctx.getChildCount() == 3) {
            return construirOperacionBinaria(ctx);
        }

        return visit(ctx.exprRelacional());
    }

    @Override
    public ASTNodo visitExprRelacional(ZetarianoParser.ExprRelacionalContext ctx) {

        if (ctx.getChildCount() == 3) {
            return construirOperacionBinaria(ctx);
        }

        return visit(ctx.exprAritmetica());
    }

    @Override
    public ASTNodo visitExprAritmetica(ZetarianoParser.ExprAritmeticaContext ctx) {

        if (ctx.getChildCount() == 3) {
            return construirOperacionBinaria(ctx);
        }

        return visit(ctx.termino());
    }

    @Override
    public ASTNodo visitTermino(ZetarianoParser.TerminoContext ctx) {

        if (ctx.getChildCount() == 3) {
            return construirOperacionBinaria(ctx);
        }

        return visit(ctx.factor());
    }

    @Override
    public ASTNodo visitFactor(ZetarianoParser.FactorContext ctx) {

        Token token = ctx.getStart();

        // NEGACIÓN LÓGICA
        if (ctx.NEGACION() != null) {

            ExpresionZ expresion = (ExpresionZ) visit(ctx.factor());

            return new OperacionUnariaZ(
                    linea(token),
                    columna(token),
                    ctx.NEGACION().getText(),
                    expresion
            );
        }

        // NEGACIÓN ARITMÉTICA
        if (ctx.RESTA() != null) {

            ExpresionZ expresion = (ExpresionZ) visit(ctx.factor());

            return new OperacionUnariaZ(
                    linea(token),
                    columna(token),
                    ctx.RESTA().getText(),
                    expresion
            );
        }

        // EXPRESIÓN ENTRE PARÉNTESIS
        if (ctx.expresion() != null) {
            return visit(ctx.expresion());
        }

        // VALOR
        if (ctx.valor() != null) {
            return visit(ctx.valor());
        }

        return null;
    }

    @Override
    public ASTNodo visitValor(ZetarianoParser.ValorContext ctx) {

        if (ctx.valorPrimitivo() != null) {
            return visit(ctx.valorPrimitivo());
        }

        if (ctx.valorDatoObjeto() != null) {
            return visit(ctx.valorDatoObjeto());
        }

        if (ctx.valorTernario() != null) {
            return visit(ctx.valorTernario());
        }

        return null;
    }

    private String quitarDelimitadores(String valor) {

        if (valor != null && valor.length() >= 2) {
            return valor.substring(1, valor.length() - 1);
        }

        return valor;
    }

    @Override
    public ASTNodo visitValorPrimitivo(ZetarianoParser.ValorPrimitivoContext ctx) {

        Token token = ctx.getStart();

        Object valor;
        String tipo;

        if (ctx.ENTERO() != null) {

            valor = Integer.valueOf(ctx.ENTERO().getText());
            tipo = "entero";

        } else if (ctx.DECIMAL() != null) {

            valor = Double.valueOf(ctx.DECIMAL().getText());
            tipo = "decimal";

        } else if (ctx.CADENA() != null) {

            valor = quitarDelimitadores(ctx.CADENA().getText());
            tipo = "cadena";

        } else if (ctx.CARACTER() != null) {

            valor = quitarDelimitadores(ctx.CARACTER().getText());
            tipo = "caracter";

        } else if (ctx.TRUE() != null) {

            valor = true;
            tipo = "booleano";

        } else if (ctx.FALSE() != null) {

            valor = false;
            tipo = "booleano";

        } else if (ctx.NULL() != null) {

            valor = null;
            tipo = "null";

        } else {
            return null;
        }

        return new LiteralZ(
                linea(token),
                columna(token),
                valor,
                tipo
        );
    }

    @Override
    public ASTNodo visitValorTernario(ZetarianoParser.ValorTernarioContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ condicion = (ExpresionZ) visit(
                ctx.condicional().expresion()
        );

        ExpresionZ verdadero = (ExpresionZ) visit(
                ctx.datoTernario().expresion(0)
        );

        ExpresionZ falso = (ExpresionZ) visit(
                ctx.datoTernario().expresion(1)
        );

        return new TernarioZ(
                linea(token),
                columna(token),
                condicion,
                verdadero,
                falso
        );
    }

    @Override
    public ASTNodo visitAsignarVariable(ZetarianoParser.AsignarVariableContext ctx) {

        if (ctx.asignarVariablePrimitiva() != null) {
            return visit(ctx.asignarVariablePrimitiva());
        }

        if (ctx.asignarVariableArreglo() != null) {
            return visit(ctx.asignarVariableArreglo());
        }

        if (ctx.asignarVaribaleObjeto() != null) {
            return visit(ctx.asignarVaribaleObjeto());
        }

        return null;
    }

    @Override
    public ASTNodo visitAsignarVariablePrimitiva(ZetarianoParser.AsignarVariablePrimitivaContext ctx) {

        if (ctx.idAsignacion() != null) {

            ExpresionZ destino = construirReferenciaAsignable(ctx.idAsignacion().referenciaAsignable());

            ExpresionZ valor = (ExpresionZ) visit(ctx.expresion());

            Token token = ctx.getStart();

            return new AsignacionZ(
                    linea(token),
                    columna(token),
                    destino,
                    "=",
                    valor
            );
        }

        if (ctx.tipoIncremento() != null) {
            return construirIncremento(ctx.tipoIncremento());
        }

        return null;
    }

    private AsignacionZ construirIncremento(ZetarianoParser.TipoIncrementoContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ destino = new IdentificadorZ(
                linea(token),
                columna(token),
                ctx.ID().getText()
        );

        String operador;

        if (ctx.INCREMENTO() != null) {
            operador = "++";
        } else if (ctx.DECREMENTO() != null) {
            operador = "--";
        } else if (ctx.ASIGNACION_SUMA() != null) {
            operador = "+=";
        } else if (ctx.ASIGNACION_RESTA() != null) {
            operador = "-=";
        } else if (ctx.ASIGNACION_MULT() != null) {
            operador = "*=";
        } else {
            return null;
        }

        ExpresionZ valor = ctx.expresion() != null
                ? (ExpresionZ) visit(ctx.expresion())
                : null;

        return new AsignacionZ(
                linea(token),
                columna(token),
                destino,
                operador,
                valor
        );
    }

    private ExpresionZ construirReferenciaAsignable(ZetarianoParser.ReferenciaAsignableContext ctx) {

        Token token = ctx.getStart();

        // Identificar la raíz de la referencia.
        ExpresionZ base;

        if (ctx.THIS() != null) {

            base = new IdentificadorZ(
                    linea(token),
                    columna(token),
                    "this"
            );

        } else {

            base = new IdentificadorZ(
                    linea(token),
                    columna(token),
                    ctx.ID().getText()
            );
        }

        // Construir los accesos respetando el orden de aparición.
        List<AccesoZ> accesos = new ArrayList<>();

        for (var acceso : ctx.accesoAsignable()) {

            Token tokenAcceso = acceso.getStart();

            // Acceso a propiedad: .nombre
            if (acceso.ID() != null) {

                accesos.add(new AccesoPropiedadZ(
                        linea(tokenAcceso),
                        columna(tokenAcceso),
                        acceso.ID().getText()
                ));

            } // Acceso a índice: [expresion]
            else if (acceso.expresion() != null) {

                ExpresionZ indice = (ExpresionZ) visit(
                        acceso.expresion()
                );

                accesos.add(new AccesoIndiceZ(
                        linea(tokenAcceso),
                        columna(tokenAcceso),
                        indice
                ));
            }
        }

        // Si no existen accesos, solamente devolvemos el identificador.
        if (accesos.isEmpty()) {
            return base;
        }

        return new AccesoMiembroZ(
                linea(token),
                columna(token),
                base,
                accesos
        );
    }

    private ExpresionZ construirReferencia(boolean esThis, List<String> nombres, List<ExpresionZ> indices, Token token) {
        String nombreBase;

        int inicioPropiedades;

        if (esThis) {
            nombreBase = "this";
            inicioPropiedades = 0;
        } else {
            if (nombres.isEmpty()) {
                return null;
            }

            nombreBase = nombres.get(0);
            inicioPropiedades = 1;
        }

        ExpresionZ base = new IdentificadorZ(
                linea(token),
                columna(token),
                nombreBase
        );

        List<AccesoZ> accesos = new ArrayList<>();

        for (int i = inicioPropiedades; i < nombres.size(); i++) {

            accesos.add(new AccesoPropiedadZ(
                    linea(token),
                    columna(token),
                    nombres.get(i)
            ));
        }

        for (ExpresionZ indice : indices) {

            accesos.add(new AccesoIndiceZ(
                    indice.getLinea(),
                    indice.getColumna(),
                    indice
            ));
        }

        if (accesos.isEmpty()) {
            return base;
        }

        return new AccesoMiembroZ(
                linea(token),
                columna(token),
                base,
                accesos
        );
    }

    @Override
    public ASTNodo visitAsignarVariableArreglo(ZetarianoParser.AsignarVariableArregloContext ctx) {
        Token token = ctx.getStart();
        ExpresionZ destino = construirReferenciaAsignable(ctx.idAsignacion().referenciaAsignable());
        ExpresionZ valor;
        if (ctx.valorArreglo() != null) {
            valor = construirValorArreglo(ctx.valorArreglo());
        } else if (ctx.instanciaArreglo() != null) {
            valor = construirInstanciaArreglo(ctx.instanciaArreglo());
        } else {
            return null;
        }
        return new AsignacionZ(
                linea(token),
                columna(token),
                destino,
                "=",
                valor
        );
    }

    private ExpresionZ construirValorArreglo(ZetarianoParser.ValorArregloContext ctx) {

        List<ExpresionZ> elementos = new ArrayList<>();

        for (var expresion : ctx.expresion()) {
            elementos.add((ExpresionZ) visit(expresion));
        }

        Token token = ctx.getStart();

        return new ArregloLiteralZ(
                linea(token),
                columna(token),
                elementos
        );
    }

    private ExpresionZ construirInstanciaArreglo(ZetarianoParser.InstanciaArregloContext ctx) {

        Token token = ctx.getStart();

        TipoDatoZ tipo = (TipoDatoZ) visit(ctx.tipoDato());

        List<ExpresionZ> dimensiones = new ArrayList<>();

        for (var expresion : ctx.tamanioArreglo().expresion()) {
            dimensiones.add((ExpresionZ) visit(expresion));
        }

        return new InstanciaArregloZ(
                linea(token),
                columna(token),
                tipo,
                dimensiones
        );
    }

    @Override
    public ASTNodo visitAsignarVaribaleObjeto(ZetarianoParser.AsignarVaribaleObjetoContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ destino = construirReferenciaAsignable(
                ctx.idAsignacion().referenciaAsignable()
        );

        ExpresionZ valor;

        if (ctx.instanciarObjeto() != null) {

            valor = construirInstanciaObjeto(ctx.instanciarObjeto());

        } else {

            valor = new IdentificadorZ(
                    linea(token),
                    columna(token),
                    ctx.ID().getText()
            );
        }

        return new AsignacionZ(
                linea(token),
                columna(token),
                destino,
                "=",
                valor
        );
    }

    private ExpresionZ construirInstanciaObjeto(ZetarianoParser.InstanciarObjetoContext ctx) {

        Token token = ctx.getStart();

        TipoDatoZ tipo = (TipoDatoZ) visit(ctx.tipoObjeto());

        List<ExpresionZ> argumentos = new ArrayList<>();

        if (ctx.argumento() != null) {
            argumentos = construirArgumentos(ctx.argumento());
        }

        return new InstanciaObjetoZ(
                linea(token),
                columna(token),
                tipo,
                argumentos
        );
    }

    @Override
    public ASTNodo visitDeclAsignVariable(ZetarianoParser.DeclAsignVariableContext ctx) {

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
    public ASTNodo visitDeclAsignPrimitivo(ZetarianoParser.DeclAsignPrimitivoContext ctx) {

        Token token = ctx.getStart();

        var variable = ctx.variable();

        TipoDatoZ tipo = (TipoDatoZ) visit(variable.tipoDato());

        String nombre = variable.ID().getText();

        ExpresionZ inicializador = (ExpresionZ) visit(
                ctx.expresion()
        );

        return new DeclaracionVariableZ(
                linea(token),
                columna(token),
                tipo,
                nombre,
                inicializador
        );
    }

    @Override
    public ASTNodo visitDeclAsignArreglo(ZetarianoParser.DeclAsignArregloContext ctx) {

        Token token = ctx.getStart();

        var arreglo = ctx.arreglo();

        TipoDatoZ tipo = (TipoDatoZ) visit(arreglo.tipoDato());

        String nombre = arreglo.ID().getText();

        int dimensiones = arreglo.dimensionArreglo().size();

        ExpresionZ inicializador;

        if (ctx.valorArreglo() != null) {

            inicializador = construirValorArreglo(
                    ctx.valorArreglo()
            );

        } else {

            TipoDatoZ tipoInstancia = (TipoDatoZ) visit(
                    ctx.tipoDato()
            );

            List<ExpresionZ> dimensionesIniciales = new ArrayList<>();

            for (var expresion : ctx.tamanioArreglo().expresion()) {
                dimensionesIniciales.add((ExpresionZ) visit(expresion));
            }

            inicializador = new InstanciaArregloZ(
                    linea(token),
                    columna(token),
                    tipoInstancia,
                    dimensionesIniciales
            );
        }

        return new DeclaracionArregloZ(
                linea(token),
                columna(token),
                tipo,
                nombre,
                dimensiones,
                inicializador
        );
    }

    @Override
    public ASTNodo visitDeclAsignObjeto(ZetarianoParser.DeclAsignObjetoContext ctx) {

        Token token = ctx.getStart();

        var objeto = ctx.objeto();

        TipoDatoZ tipo = (TipoDatoZ) visit(objeto.tipoObjeto());

        String nombre = objeto.ID().getText();

        ExpresionZ inicializador = construirInstanciaObjeto(
                ctx.instanciarObjeto()
        );

        return new DeclaracionObjetoZ(
                linea(token),
                columna(token),
                tipo,
                nombre,
                inicializador
        );
    }

    @Override
    public ASTNodo visitSentenciaIf(ZetarianoParser.SentenciaIfContext ctx) {

        Token token = ctx.getStart();

        // Condición y bloque del IF
        ZetarianoParser.CondicionalIfContext ifCtx
                = ctx.condicionalIf();

        ExpresionZ condicionIf
                = (ExpresionZ) visit(ifCtx.condicional());

        BloqueZ bloqueIf = construirBloqueCondicional(
                ifCtx.seccionInstrucciones(),
                ifCtx.instrucciones(),
                ifCtx.getStart()
        );

        // Ramas ELSE IF
        List<ElseIfZ> ramasElseIf = new ArrayList<>();

        for (var elseIfCtx : ctx.condicionalElseIf()) {

            ExpresionZ condicionElseIf
                    = (ExpresionZ) visit(elseIfCtx.condicional());

            BloqueZ bloqueElseIf = construirBloqueCondicional(
                    elseIfCtx.seccionInstrucciones(),
                    elseIfCtx.instrucciones(),
                    elseIfCtx.getStart()
            );

            ramasElseIf.add(new ElseIfZ(
                    linea(elseIfCtx.getStart()),
                    columna(elseIfCtx.getStart()),
                    condicionElseIf,
                    bloqueElseIf
            ));
        }

        // Bloque ELSE (opcional)
        BloqueZ bloqueElse = null;

        if (ctx.condicionalElse() != null) {

            var elseCtx = ctx.condicionalElse();

            bloqueElse = construirBloqueCondicional(
                    elseCtx.seccionInstrucciones(),
                    elseCtx.instrucciones(),
                    elseCtx.getStart()
            );
        }

        return new CondicionalZ(
                linea(token),
                columna(token),
                condicionIf,
                bloqueIf,
                ramasElseIf,
                bloqueElse
        );
    }

    private BloqueZ construirBloqueCondicional(ZetarianoParser.SeccionInstruccionesContext seccion, ZetarianoParser.InstruccionesContext instruccion, Token token) {

        // Cuando existe una sección de instrucciones
        if (seccion != null) {
            return construirBloque(seccion);
        }

        // Cuando solamente existe una instrucción
        List<InstruccionZ> lista = new ArrayList<>();

        if (instruccion != null) {

            ASTNodo nodo = visit(instruccion);

            if (nodo instanceof InstruccionZ instruccionZ) {
                lista.add(instruccionZ);
            }
        }

        return new BloqueZ(
                linea(token),
                columna(token),
                lista
        );
    }

    @Override
    public ASTNodo visitCondicional(ZetarianoParser.CondicionalContext ctx) {
        return visit(ctx.expresion());
    }

    @Override
    public ASTNodo visitSentenciaSwitch(ZetarianoParser.SentenciaSwitchContext ctx) {

        Token token = ctx.getStart();

        // Variable evaluada por SWITCH
        Token tokenID = ctx.ID().getSymbol();

        IdentificadorZ variable = new IdentificadorZ(
                linea(tokenID),
                columna(tokenID),
                ctx.ID().getText()
        );

        // Construir los CASE
        List<CasoZ> casos = new ArrayList<>();

        var instruccionesSwitch = ctx.instruccionesSwitch();

        for (var casoCtx : instruccionesSwitch.caso()) {

            CasoZ caso = (CasoZ) visit(casoCtx);

            if (caso != null) {
                casos.add(caso);
            }
        }

        // Construir DEFAULT si existe
        DefaultZ defecto = null;

        if (instruccionesSwitch.default_() != null) {
            defecto = (DefaultZ) visit(instruccionesSwitch.default_());
        }

        return new SwitchZ(
                linea(token),
                columna(token),
                variable,
                casos,
                defecto
        );
    }

    @Override
    public ASTNodo visitCaso(ZetarianoParser.CasoContext ctx) {

        Token token = ctx.getStart();

        // Valor del CASE
        ExpresionZ valor = (ExpresionZ) visit(ctx.valorPrimitivo());

        // Construir instrucciones y detectar BREAK
        List<InstruccionZ> instrucciones = new ArrayList<>();

        RomperZ romper = null;

        for (var instruccionCtx : ctx.instrucciones()) {

            ASTNodo nodo = visit(instruccionCtx);

            if (nodo instanceof RomperZ romperZ) {

                romper = romperZ;

            } else if (nodo instanceof InstruccionZ instruccionZ) {

                instrucciones.add(instruccionZ);
            }
        }

        // Construir bloque sin incluir BREAK
        BloqueZ bloque = new BloqueZ(
                linea(token),
                columna(token),
                instrucciones
        );

        return new CasoZ(
                linea(token),
                columna(token),
                valor,
                bloque,
                romper
        );
    }

    @Override
    public ASTNodo visitDefault(ZetarianoParser.DefaultContext ctx) {

        Token token = ctx.getStart();

        // Instrucciones del DEFAULT
        BloqueZ bloque = construirBloque(
                ctx.instrucciones(),
                token
        );

        // BREAK es obligatorio en la gramática
        Token tokenBreak = ctx.BREAK().getSymbol();

        RomperZ romper = new RomperZ(
                linea(tokenBreak),
                columna(tokenBreak)
        );

        return new DefaultZ(
                linea(token),
                columna(token),
                bloque,
                romper
        );
    }

    @Override
    public ASTNodo visitSentenciaInterrupcion(ZetarianoParser.SentenciaInterrupcionContext ctx) {

        Token token = ctx.getStart();

        if (ctx.CONTINUE() != null) {
            return new ContinuarZ(linea(token), columna(token));
        }

        if (ctx.BREAK() != null) {
            return new RomperZ(linea(token), columna(token));
        }

        if (ctx.RETURN() != null) {

            ExpresionZ expresion = null;

            if (ctx.expresion() != null) {
                expresion = (ExpresionZ) visit(ctx.expresion());
            }

            return new RetornoZ(
                    linea(token),
                    columna(token),
                    expresion
            );
        }

        return null;
    }

    @Override
    public ASTNodo visitSentenciaCiclo(ZetarianoParser.SentenciaCicloContext ctx) {

        if (ctx.cicloFor() != null) {
            return visit(ctx.cicloFor());
        }

        if (ctx.cicloWhile() != null) {
            return visit(ctx.cicloWhile());
        }

        if (ctx.cicloDoWhile() != null) {
            return visit(ctx.cicloDoWhile());
        }

        return null;
    }

    @Override
    public ASTNodo visitCicloFor(ZetarianoParser.CicloForContext ctx) {

        Token token = ctx.getStart();

        var condicionFor = ctx.condicionalFor();

        InstruccionZ inicializacion = null;

        if (condicionFor.asignarVariablePrimitiva() != null) {

            inicializacion = (InstruccionZ) visit(
                    condicionFor.asignarVariablePrimitiva()
            );

        } else if (condicionFor.declAsignPrimitivo() != null) {

            inicializacion = (InstruccionZ) visit(
                    condicionFor.declAsignPrimitivo()
            );
        }

        ExpresionZ condicion = null;

        if (condicionFor.expresion() != null) {

            condicion = (ExpresionZ) visit(
                    condicionFor.expresion()
            );
        }

        InstruccionZ incremento = null;

        if (condicionFor.tipoIncremento() != null) {

            incremento = construirIncremento(
                    condicionFor.tipoIncremento()
            );
        }

        BloqueZ cuerpo = construirBloque(
                ctx.seccionInstrucciones()
        );

        return new ForZ(
                linea(token),
                columna(token),
                inicializacion,
                condicion,
                incremento,
                cuerpo
        );
    }

    @Override
    public ASTNodo visitCicloWhile(ZetarianoParser.CicloWhileContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ condicion = (ExpresionZ) visit(
                ctx.condicionalWhile().condicional().expresion()
        );

        BloqueZ cuerpo = construirBloque(
                ctx.seccionInstrucciones()
        );

        return new WhileZ(
                linea(token),
                columna(token),
                condicion,
                cuerpo
        );
    }

    @Override
    public ASTNodo visitCicloDoWhile(ZetarianoParser.CicloDoWhileContext ctx) {

        Token token = ctx.getStart();

        BloqueZ cuerpo = construirBloque(
                ctx.instruccionesDoWhile().seccionInstrucciones()
        );

        ExpresionZ condicion = (ExpresionZ) visit(
                ctx.condicionalWhile().condicional().expresion()
        );

        return new DoWhileZ(
                linea(token),
                columna(token),
                cuerpo,
                condicion
        );
    }

    @Override
    public ASTNodo visitImprimirConSaltoLinea(ZetarianoParser.ImprimirConSaltoLineaContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ expresion = (ExpresionZ) visit(ctx.expresion());

        return new ImprimirZ(
                linea(token),
                columna(token),
                expresion,
                true
        );
    }

    @Override
    public ASTNodo visitImprimiSinSaltoLinea(ZetarianoParser.ImprimiSinSaltoLineaContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ expresion = (ExpresionZ) visit(ctx.expresion());

        return new ImprimirZ(
                linea(token),
                columna(token),
                expresion,
                false
        );
    }

    @Override
    public ASTNodo visitSentencia(ZetarianoParser.SentenciaContext ctx) {

        if (ctx.sentenciaFuncionEspecial() != null) {
            return visit(ctx.sentenciaFuncionEspecial());
        }

        if (ctx.sentenciaInstruccion() != null) {
            return visit(ctx.sentenciaInstruccion());
        }

        if (ctx.sentenciaInterrupcion() != null) {
            return visit(ctx.sentenciaInterrupcion());
        }

        return null;
    }

    @Override
    public ASTNodo visitSentenciaFuncionEspecial(ZetarianoParser.SentenciaFuncionEspecialContext ctx) {

        if (ctx.imprimirConSaltoLinea() != null) {
            return visit(ctx.imprimirConSaltoLinea());
        }

        if (ctx.imprimiSinSaltoLinea() != null) {
            return visit(ctx.imprimiSinSaltoLinea());
        }

        if (ctx.leerEntrada() != null) {
            return visit(ctx.leerEntrada());
        }

        return null;
    }

    @Override
    public ASTNodo visitSentenciaLlamadaMiembro(ZetarianoParser.SentenciaLlamadaMiembroContext ctx) {
        Token token = ctx.getStart();
        AccesoMiembroZ acceso = (AccesoMiembroZ) visit(ctx.accesoMiembro());
        return new SentenciaLlamadaMiembroZ(
                linea(token),
                columna(token),
                acceso
        );
    }

    @Override
    public ASTNodo visitSentenciaInstruccion(ZetarianoParser.SentenciaInstruccionContext ctx) {
        if (ctx.sentenciaIf() != null) {
            return visit(ctx.sentenciaIf());
        }

        if (ctx.sentenciaSwitch() != null) {
            return visit(ctx.sentenciaSwitch());
        }

        if (ctx.sentenciaCiclo() != null) {
            return visit(ctx.sentenciaCiclo());
        }

        if (ctx.sentenciaLlamadaMiembro() != null) {
            return visit(ctx.sentenciaLlamadaMiembro());
        }

        return null;
    }

    

}
