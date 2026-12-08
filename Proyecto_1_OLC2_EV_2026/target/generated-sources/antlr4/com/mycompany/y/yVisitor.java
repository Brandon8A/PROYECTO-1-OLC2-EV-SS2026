// Generated from com/mycompany/y/y.g4 by ANTLR 4.13.2
package com.mycompany.y;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link yParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface yVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link yParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(yParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#defEstructuras}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefEstructuras(yParser.DefEstructurasContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#estructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEstructura(yParser.EstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#atributo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtributo(yParser.AtributoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#definirDatoPrimitivo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinirDatoPrimitivo(yParser.DefinirDatoPrimitivoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#definirDatoArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinirDatoArreglo(yParser.DefinirDatoArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#definirDatoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinirDatoEstructura(yParser.DefinirDatoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#defDatoPrimitivo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefDatoPrimitivo(yParser.DefDatoPrimitivoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#defDatoArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefDatoArreglo(yParser.DefDatoArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#defDatoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefDatoEstructura(yParser.DefDatoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoDatoId}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoDatoId(yParser.TipoDatoIdContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoDato(yParser.TipoDatoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoEstructura(yParser.TipoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#dimensionArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDimensionArreglo(yParser.DimensionArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#defFunciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefFunciones(yParser.DefFuncionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoFuncion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoFuncion(yParser.TipoFuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#funcionSinRetorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncionSinRetorno(yParser.FuncionSinRetornoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#definirFuncion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinirFuncion(yParser.DefinirFuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#parametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametro(yParser.ParametroContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoParametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoParametro(yParser.TipoParametroContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#parametroDatoPrimitivo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametroDatoPrimitivo(yParser.ParametroDatoPrimitivoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#parametroEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametroEstructura(yParser.ParametroEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#parametroArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametroArreglo(yParser.ParametroArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoArreglo(yParser.TipoArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#funcionConRetorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncionConRetorno(yParser.FuncionConRetornoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#tipoRetorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoRetorno(yParser.TipoRetornoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#instrucciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstrucciones(yParser.InstruccionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#instruccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion(yParser.InstruccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#contenidoInstruccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContenidoInstruccion(yParser.ContenidoInstruccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#crearVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrearVariable(yParser.CrearVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#asignarVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignarVariable(yParser.AsignarVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#crearAsignarVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrearAsignarVariable(yParser.CrearAsignarVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#declVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclVariable(yParser.DeclVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#asignVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignVariable(yParser.AsignVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#asignValIndiceArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignValIndiceArreglo(yParser.AsignValIndiceArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#indiceArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndiceArreglo(yParser.IndiceArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#asignValEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignValEstructura(yParser.AsignValEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#valoresEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValoresEstructura(yParser.ValoresEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#asignValAtributoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignValAtributoEstructura(yParser.AsignValAtributoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#crearAsignVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrearAsignVariable(yParser.CrearAsignVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#crearAsignDatoPrimitivo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrearAsignDatoPrimitivo(yParser.CrearAsignDatoPrimitivoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#crearAsignDatoArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrearAsignDatoArreglo(yParser.CrearAsignDatoArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#inicializacionArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializacionArreglo(yParser.InicializacionArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#retorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetorno(yParser.RetornoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#retornarFuncion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetornarFuncion(yParser.RetornarFuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#retornarValor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetornarValor(yParser.RetornarValorContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(yParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#sentenciaSi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSi(yParser.SentenciaSiContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#sentenciaSino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSino(yParser.SentenciaSinoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#sentenciaContrario}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaContrario(yParser.SentenciaContrarioContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#condicional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicional(yParser.CondicionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresion(yParser.ExpresionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#exprLogica}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLogica(yParser.ExprLogicaContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#exprRelacional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprRelacional(yParser.ExprRelacionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#exprAritmetica}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAritmetica(yParser.ExprAritmeticaContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#termino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTermino(yParser.TerminoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(yParser.FactorContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#valor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValor(yParser.ValorContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#valorPrimitivo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorPrimitivo(yParser.ValorPrimitivoContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#valorEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorEstructura(yParser.ValorEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#valorArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorArreglo(yParser.ValorArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#accesoIndiceArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccesoIndiceArreglo(yParser.AccesoIndiceArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#posicionArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPosicionArreglo(yParser.PosicionArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#accesoAtributoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccesoAtributoEstructura(yParser.AccesoAtributoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#atributoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtributoEstructura(yParser.AtributoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#llamadaFuncion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaFuncion(yParser.LlamadaFuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link yParser#listaArgumentos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaArgumentos(yParser.ListaArgumentosContext ctx);
}