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
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.AccesoMiembroZ;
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
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoPropiedadZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.LlamadaMetodoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.AsignacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionVariableZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ConstructorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.FuncionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ParametroZ;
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

        ClaseZ clase = null;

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

        // CLASE
        ASTNodo nodoClase = visit(ctx.defClase());

        if (nodoClase instanceof ClaseZ claseZ) {
            clase = claseZ;
        }

        return new ProgramaZ(
                linea(token),
                columna(token),
                paquetes,
                importaciones,
                clase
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
    public ASTNodo visitDefClase(
            ZetarianoParser.DefClaseContext ctx) {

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
    public ASTNodo visitAtributoClase(
            ZetarianoParser.AtributoClaseContext ctx) {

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
    public ASTNodo visitCrearVariable(
            ZetarianoParser.CrearVariableContext ctx) {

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
    public ASTNodo visitVariable(
            ZetarianoParser.VariableContext ctx) {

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
    public ASTNodo visitArreglo(
            ZetarianoParser.ArregloContext ctx) {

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
    public ASTNodo visitObjeto(
            ZetarianoParser.ObjetoContext ctx) {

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
    public ASTNodo visitTipoDato(
            ZetarianoParser.TipoDatoContext ctx) {

        if (ctx.tipoPrimitivo() != null) {
            return visit(ctx.tipoPrimitivo());
        }

        if (ctx.tipoObjeto() != null) {
            return visit(ctx.tipoObjeto());
        }

        return null;
    }

    @Override
    public ASTNodo visitTipoPrimitivo(
            ZetarianoParser.TipoPrimitivoContext ctx) {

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
    public ASTNodo visitTipoObjeto(
            ZetarianoParser.TipoObjetoContext ctx) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        return new TipoDatoZ(
                linea(token),
                columna(token),
                nombre,
                false
        );
    }

    private List<ParametroZ> construirParametros(
            ZetarianoParser.ParametroContext ctx) {

        List<ParametroZ> parametros = new ArrayList<>();

        if (ctx == null) {
            return parametros;
        }

        for (var variableCtx : ctx.variable()) {

            Token token = variableCtx.getStart();

            TipoDatoZ tipo = (TipoDatoZ) visit(variableCtx.tipoDato());

            String nombre = variableCtx.ID().getText();

            parametros.add(
                    new ParametroZ(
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
    public ASTNodo visitConstructor(
            ZetarianoParser.ConstructorContext ctx) {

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
    public ASTNodo visitFuncion(
            ZetarianoParser.FuncionContext ctx) {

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

    private FuncionZ construirFuncionSinRetorno(
            ZetarianoParser.FuncionSinRetornoContext ctx,
            String modificadorAcceso,
            boolean sobrescribe) {

        Token token = ctx.getStart();

        String nombre = ctx.ID().getText();

        List<ParametroZ> parametros
                = construirParametros(ctx.parametro());

        BloqueZ cuerpo = construirBloque(
                ctx.seccionInstrucciones()
        );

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

    private FuncionZ construirFuncionConRetorno(
            ZetarianoParser.FuncionConRetornoContext ctx,
            String modificadorAcceso,
            boolean sobrescribe) {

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

    private BloqueZ construirBloque(
            ZetarianoParser.SeccionInstruccionesContext ctx) {

        if (ctx == null) {
            return null;
        }

        return construirBloque(ctx.instrucciones(), ctx.getStart());
    }

    private BloqueZ construirBloque(
            List<ZetarianoParser.InstruccionesContext> instrucciones,
            Token token) {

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
    public ASTNodo visitInstrucciones(
            ZetarianoParser.InstruccionesContext ctx) {

        if (ctx.crearVariable() != null) {
            return visit(ctx.crearVariable());
        }

        if (ctx.sentencia() != null) {
            return visit(ctx.sentencia());
        }

        return null;
    }

    private List<ExpresionZ> construirArgumentos(
            ZetarianoParser.ArgumentoContext ctx) {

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

            ExpresionZ expresion
                    = (ExpresionZ) visit(ctx.factor());

            return new OperacionUnariaZ(
                    linea(token),
                    columna(token),
                    ctx.NEGACION().getText(),
                    expresion
            );
        }

        // NEGACIÓN ARITMÉTICA
        if (ctx.RESTA() != null) {

            ExpresionZ expresion
                    = (ExpresionZ) visit(ctx.factor());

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
    public ASTNodo visitValor(
            ZetarianoParser.ValorContext ctx) {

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
    public ASTNodo visitValorTernario(
            ZetarianoParser.ValorTernarioContext ctx) {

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
    public ASTNodo visitAsignarVariable(
            ZetarianoParser.AsignarVariableContext ctx) {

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
    public ASTNodo visitAsignarVariablePrimitiva(
            ZetarianoParser.AsignarVariablePrimitivaContext ctx) {

        if (ctx.idAsignacion() != null) {

            ExpresionZ destino = construirReferenciaAsignable(
                    ctx.idAsignacion().referenciaAsignable()
            );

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

    private AsignacionZ construirIncremento(
            ZetarianoParser.TipoIncrementoContext ctx) {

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

    private ExpresionZ construirReferenciaAsignable(
            ZetarianoParser.ReferenciaAsignableContext ctx) {

        Token token = ctx.getStart();

        boolean esThis = ctx.THIS() != null;

        List<String> nombres = new ArrayList<>();

        for (var id : ctx.ID()) {
            nombres.add(id.getText());
        }

        List<ExpresionZ> indices = new ArrayList<>();

        for (var expresion : ctx.expresion()) {
            indices.add((ExpresionZ) visit(expresion));
        }

        return construirReferencia(
                esThis,
                nombres,
                indices,
                token
        );
    }

    private ExpresionZ construirReferencia(
            boolean esThis,
            List<String> nombres,
            List<ExpresionZ> indices,
            Token token) {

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
    public ASTNodo visitAsignarVariableArreglo(
            ZetarianoParser.AsignarVariableArregloContext ctx) {

        Token token = ctx.getStart();

        // arreglo = {10, 20, 30};
        if (ctx.idAsignacion() != null
                && ctx.valorArreglo() != null) {

            ExpresionZ destino = construirReferenciaAsignable(
                    ctx.idAsignacion().referenciaAsignable()
            );

            ExpresionZ valor = construirValorArreglo(
                    ctx.valorArreglo()
            );

            return new AsignacionZ(
                    linea(token),
                    columna(token),
                    destino,
                    "=",
                    valor
            );
        }

        // arreglo = new int[10];
        if (ctx.idAsignacion() != null
                && ctx.instanciaArreglo() != null) {

            ExpresionZ destino = construirReferenciaAsignable(
                    ctx.idAsignacion().referenciaAsignable()
            );

            ExpresionZ valor = construirInstanciaArreglo(
                    ctx.instanciaArreglo()
            );

            return new AsignacionZ(
                    linea(token),
                    columna(token),
                    destino,
                    "=",
                    valor
            );
        }

        // arreglo[2] = 10;
        if (ctx.asignacionPosicionArreglo() != null) {

            var posicion = ctx.asignacionPosicionArreglo();

            boolean esThis = posicion.THIS() != null;

            List<String> nombres = new ArrayList<>();

            for (var id : posicion.ID()) {
                nombres.add(id.getText());
            }

            List<ExpresionZ> indices = new ArrayList<>();

            for (var expresion : posicion.tamanioArreglo().expresion()) {
                indices.add((ExpresionZ) visit(expresion));
            }

            ExpresionZ destino = construirReferencia(
                    esThis,
                    nombres,
                    indices,
                    posicion.getStart()
            );

            ExpresionZ valor = (ExpresionZ) visit(
                    posicion.expresion()
            );

            return new AsignacionZ(
                    linea(token),
                    columna(token),
                    destino,
                    "=",
                    valor
            );
        }

        return null;
    }

    private ExpresionZ construirValorArreglo(
            ZetarianoParser.ValorArregloContext ctx) {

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

    private ExpresionZ construirInstanciaArreglo(
            ZetarianoParser.InstanciaArregloContext ctx) {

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
    public ASTNodo visitAsignarVaribaleObjeto(
            ZetarianoParser.AsignarVaribaleObjetoContext ctx) {

        Token token = ctx.getStart();

        ExpresionZ destino = construirReferenciaAsignable(
                ctx.idAsignacion().referenciaAsignable()
        );

        ExpresionZ valor;

        if (ctx.instanciarObjeto() != null) {

            valor = construirInstanciaObjeto(
                    ctx.instanciarObjeto()
            );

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

    private ExpresionZ construirInstanciaObjeto(
            ZetarianoParser.InstanciarObjetoContext ctx) {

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
    public ASTNodo visitDeclAsignVariable(
            ZetarianoParser.DeclAsignVariableContext ctx) {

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
    public ASTNodo visitDeclAsignPrimitivo(
            ZetarianoParser.DeclAsignPrimitivoContext ctx) {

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
    public ASTNodo visitDeclAsignArreglo(
            ZetarianoParser.DeclAsignArregloContext ctx) {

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
    public ASTNodo visitDeclAsignObjeto(
            ZetarianoParser.DeclAsignObjetoContext ctx) {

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

}
