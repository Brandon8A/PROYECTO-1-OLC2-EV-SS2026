// Generated from com/mycompany/y/y.g4 by ANTLR 4.13.2
package com.mycompany.y;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link yParser}.
 */
public interface yListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link yParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(yParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(yParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#defEstructuras}.
	 * @param ctx the parse tree
	 */
	void enterDefEstructuras(yParser.DefEstructurasContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#defEstructuras}.
	 * @param ctx the parse tree
	 */
	void exitDefEstructuras(yParser.DefEstructurasContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#estructura}.
	 * @param ctx the parse tree
	 */
	void enterEstructura(yParser.EstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#estructura}.
	 * @param ctx the parse tree
	 */
	void exitEstructura(yParser.EstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#atributo}.
	 * @param ctx the parse tree
	 */
	void enterAtributo(yParser.AtributoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#atributo}.
	 * @param ctx the parse tree
	 */
	void exitAtributo(yParser.AtributoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#definirDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void enterDefinirDatoPrimitivo(yParser.DefinirDatoPrimitivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#definirDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void exitDefinirDatoPrimitivo(yParser.DefinirDatoPrimitivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#definirDatoArreglo}.
	 * @param ctx the parse tree
	 */
	void enterDefinirDatoArreglo(yParser.DefinirDatoArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#definirDatoArreglo}.
	 * @param ctx the parse tree
	 */
	void exitDefinirDatoArreglo(yParser.DefinirDatoArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#definirDatoEstructura}.
	 * @param ctx the parse tree
	 */
	void enterDefinirDatoEstructura(yParser.DefinirDatoEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#definirDatoEstructura}.
	 * @param ctx the parse tree
	 */
	void exitDefinirDatoEstructura(yParser.DefinirDatoEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#defDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void enterDefDatoPrimitivo(yParser.DefDatoPrimitivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#defDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void exitDefDatoPrimitivo(yParser.DefDatoPrimitivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#defDatoArreglo}.
	 * @param ctx the parse tree
	 */
	void enterDefDatoArreglo(yParser.DefDatoArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#defDatoArreglo}.
	 * @param ctx the parse tree
	 */
	void exitDefDatoArreglo(yParser.DefDatoArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#defDatoEstructura}.
	 * @param ctx the parse tree
	 */
	void enterDefDatoEstructura(yParser.DefDatoEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#defDatoEstructura}.
	 * @param ctx the parse tree
	 */
	void exitDefDatoEstructura(yParser.DefDatoEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoDatoId}.
	 * @param ctx the parse tree
	 */
	void enterTipoDatoId(yParser.TipoDatoIdContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoDatoId}.
	 * @param ctx the parse tree
	 */
	void exitTipoDatoId(yParser.TipoDatoIdContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoDato}.
	 * @param ctx the parse tree
	 */
	void enterTipoDato(yParser.TipoDatoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoDato}.
	 * @param ctx the parse tree
	 */
	void exitTipoDato(yParser.TipoDatoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoEstructura}.
	 * @param ctx the parse tree
	 */
	void enterTipoEstructura(yParser.TipoEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoEstructura}.
	 * @param ctx the parse tree
	 */
	void exitTipoEstructura(yParser.TipoEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#dimensionArreglo}.
	 * @param ctx the parse tree
	 */
	void enterDimensionArreglo(yParser.DimensionArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#dimensionArreglo}.
	 * @param ctx the parse tree
	 */
	void exitDimensionArreglo(yParser.DimensionArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#defFunciones}.
	 * @param ctx the parse tree
	 */
	void enterDefFunciones(yParser.DefFuncionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#defFunciones}.
	 * @param ctx the parse tree
	 */
	void exitDefFunciones(yParser.DefFuncionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoFuncion}.
	 * @param ctx the parse tree
	 */
	void enterTipoFuncion(yParser.TipoFuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoFuncion}.
	 * @param ctx the parse tree
	 */
	void exitTipoFuncion(yParser.TipoFuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#funcionSinRetorno}.
	 * @param ctx the parse tree
	 */
	void enterFuncionSinRetorno(yParser.FuncionSinRetornoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#funcionSinRetorno}.
	 * @param ctx the parse tree
	 */
	void exitFuncionSinRetorno(yParser.FuncionSinRetornoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#definirFuncion}.
	 * @param ctx the parse tree
	 */
	void enterDefinirFuncion(yParser.DefinirFuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#definirFuncion}.
	 * @param ctx the parse tree
	 */
	void exitDefinirFuncion(yParser.DefinirFuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#parametro}.
	 * @param ctx the parse tree
	 */
	void enterParametro(yParser.ParametroContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#parametro}.
	 * @param ctx the parse tree
	 */
	void exitParametro(yParser.ParametroContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoParametro}.
	 * @param ctx the parse tree
	 */
	void enterTipoParametro(yParser.TipoParametroContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoParametro}.
	 * @param ctx the parse tree
	 */
	void exitTipoParametro(yParser.TipoParametroContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#parametroDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void enterParametroDatoPrimitivo(yParser.ParametroDatoPrimitivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#parametroDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void exitParametroDatoPrimitivo(yParser.ParametroDatoPrimitivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#parametroEstructura}.
	 * @param ctx the parse tree
	 */
	void enterParametroEstructura(yParser.ParametroEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#parametroEstructura}.
	 * @param ctx the parse tree
	 */
	void exitParametroEstructura(yParser.ParametroEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#parametroArreglo}.
	 * @param ctx the parse tree
	 */
	void enterParametroArreglo(yParser.ParametroArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#parametroArreglo}.
	 * @param ctx the parse tree
	 */
	void exitParametroArreglo(yParser.ParametroArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoArreglo}.
	 * @param ctx the parse tree
	 */
	void enterTipoArreglo(yParser.TipoArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoArreglo}.
	 * @param ctx the parse tree
	 */
	void exitTipoArreglo(yParser.TipoArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#funcionConRetorno}.
	 * @param ctx the parse tree
	 */
	void enterFuncionConRetorno(yParser.FuncionConRetornoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#funcionConRetorno}.
	 * @param ctx the parse tree
	 */
	void exitFuncionConRetorno(yParser.FuncionConRetornoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoRetorno}.
	 * @param ctx the parse tree
	 */
	void enterTipoRetorno(yParser.TipoRetornoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoRetorno}.
	 * @param ctx the parse tree
	 */
	void exitTipoRetorno(yParser.TipoRetornoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#instrucciones}.
	 * @param ctx the parse tree
	 */
	void enterInstrucciones(yParser.InstruccionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#instrucciones}.
	 * @param ctx the parse tree
	 */
	void exitInstrucciones(yParser.InstruccionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void enterInstruccion(yParser.InstruccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void exitInstruccion(yParser.InstruccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#contenidoInstruccion}.
	 * @param ctx the parse tree
	 */
	void enterContenidoInstruccion(yParser.ContenidoInstruccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#contenidoInstruccion}.
	 * @param ctx the parse tree
	 */
	void exitContenidoInstruccion(yParser.ContenidoInstruccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#crearVariable}.
	 * @param ctx the parse tree
	 */
	void enterCrearVariable(yParser.CrearVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#crearVariable}.
	 * @param ctx the parse tree
	 */
	void exitCrearVariable(yParser.CrearVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignarVariable}.
	 * @param ctx the parse tree
	 */
	void enterAsignarVariable(yParser.AsignarVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignarVariable}.
	 * @param ctx the parse tree
	 */
	void exitAsignarVariable(yParser.AsignarVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#crearAsignarVariable}.
	 * @param ctx the parse tree
	 */
	void enterCrearAsignarVariable(yParser.CrearAsignarVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#crearAsignarVariable}.
	 * @param ctx the parse tree
	 */
	void exitCrearAsignarVariable(yParser.CrearAsignarVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#declVariable}.
	 * @param ctx the parse tree
	 */
	void enterDeclVariable(yParser.DeclVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#declVariable}.
	 * @param ctx the parse tree
	 */
	void exitDeclVariable(yParser.DeclVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignVariable}.
	 * @param ctx the parse tree
	 */
	void enterAsignVariable(yParser.AsignVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignVariable}.
	 * @param ctx the parse tree
	 */
	void exitAsignVariable(yParser.AsignVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignValIndiceArreglo}.
	 * @param ctx the parse tree
	 */
	void enterAsignValIndiceArreglo(yParser.AsignValIndiceArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignValIndiceArreglo}.
	 * @param ctx the parse tree
	 */
	void exitAsignValIndiceArreglo(yParser.AsignValIndiceArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#indiceArreglo}.
	 * @param ctx the parse tree
	 */
	void enterIndiceArreglo(yParser.IndiceArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#indiceArreglo}.
	 * @param ctx the parse tree
	 */
	void exitIndiceArreglo(yParser.IndiceArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignValEstructura}.
	 * @param ctx the parse tree
	 */
	void enterAsignValEstructura(yParser.AsignValEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignValEstructura}.
	 * @param ctx the parse tree
	 */
	void exitAsignValEstructura(yParser.AsignValEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#valoresEstructura}.
	 * @param ctx the parse tree
	 */
	void enterValoresEstructura(yParser.ValoresEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#valoresEstructura}.
	 * @param ctx the parse tree
	 */
	void exitValoresEstructura(yParser.ValoresEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignValAtributoEstructura}.
	 * @param ctx the parse tree
	 */
	void enterAsignValAtributoEstructura(yParser.AsignValAtributoEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignValAtributoEstructura}.
	 * @param ctx the parse tree
	 */
	void exitAsignValAtributoEstructura(yParser.AsignValAtributoEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#crearAsignVariable}.
	 * @param ctx the parse tree
	 */
	void enterCrearAsignVariable(yParser.CrearAsignVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#crearAsignVariable}.
	 * @param ctx the parse tree
	 */
	void exitCrearAsignVariable(yParser.CrearAsignVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#crearAsignDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void enterCrearAsignDatoPrimitivo(yParser.CrearAsignDatoPrimitivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#crearAsignDatoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void exitCrearAsignDatoPrimitivo(yParser.CrearAsignDatoPrimitivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#crearAsignDatoArreglo}.
	 * @param ctx the parse tree
	 */
	void enterCrearAsignDatoArreglo(yParser.CrearAsignDatoArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#crearAsignDatoArreglo}.
	 * @param ctx the parse tree
	 */
	void exitCrearAsignDatoArreglo(yParser.CrearAsignDatoArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#inicializacionArreglo}.
	 * @param ctx the parse tree
	 */
	void enterInicializacionArreglo(yParser.InicializacionArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#inicializacionArreglo}.
	 * @param ctx the parse tree
	 */
	void exitInicializacionArreglo(yParser.InicializacionArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#retorno}.
	 * @param ctx the parse tree
	 */
	void enterRetorno(yParser.RetornoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#retorno}.
	 * @param ctx the parse tree
	 */
	void exitRetorno(yParser.RetornoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#retornarFuncion}.
	 * @param ctx the parse tree
	 */
	void enterRetornarFuncion(yParser.RetornarFuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#retornarFuncion}.
	 * @param ctx the parse tree
	 */
	void exitRetornarFuncion(yParser.RetornarFuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#retornarValor}.
	 * @param ctx the parse tree
	 */
	void enterRetornarValor(yParser.RetornarValorContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#retornarValor}.
	 * @param ctx the parse tree
	 */
	void exitRetornarValor(yParser.RetornarValorContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void enterSentencia(yParser.SentenciaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void exitSentencia(yParser.SentenciaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaSi}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaSi(yParser.SentenciaSiContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaSi}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaSi(yParser.SentenciaSiContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaSino}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaSino(yParser.SentenciaSinoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaSino}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaSino(yParser.SentenciaSinoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaContrario}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaContrario(yParser.SentenciaContrarioContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaContrario}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaContrario(yParser.SentenciaContrarioContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#condicional}.
	 * @param ctx the parse tree
	 */
	void enterCondicional(yParser.CondicionalContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#condicional}.
	 * @param ctx the parse tree
	 */
	void exitCondicional(yParser.CondicionalContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaElegir}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaElegir(yParser.SentenciaElegirContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaElegir}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaElegir(yParser.SentenciaElegirContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#bloqueCaso}.
	 * @param ctx the parse tree
	 */
	void enterBloqueCaso(yParser.BloqueCasoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#bloqueCaso}.
	 * @param ctx the parse tree
	 */
	void exitBloqueCaso(yParser.BloqueCasoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#bloqueSiempre}.
	 * @param ctx the parse tree
	 */
	void enterBloqueSiempre(yParser.BloqueSiempreContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#bloqueSiempre}.
	 * @param ctx the parse tree
	 */
	void exitBloqueSiempre(yParser.BloqueSiempreContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaPara}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaPara(yParser.SentenciaParaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaPara}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaPara(yParser.SentenciaParaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#inicializacionPara}.
	 * @param ctx the parse tree
	 */
	void enterInicializacionPara(yParser.InicializacionParaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#inicializacionPara}.
	 * @param ctx the parse tree
	 */
	void exitInicializacionPara(yParser.InicializacionParaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#condicionPara}.
	 * @param ctx the parse tree
	 */
	void enterCondicionPara(yParser.CondicionParaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#condicionPara}.
	 * @param ctx the parse tree
	 */
	void exitCondicionPara(yParser.CondicionParaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#actualizacionPara}.
	 * @param ctx the parse tree
	 */
	void enterActualizacionPara(yParser.ActualizacionParaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#actualizacionPara}.
	 * @param ctx the parse tree
	 */
	void exitActualizacionPara(yParser.ActualizacionParaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignacionAbreviada}.
	 * @param ctx the parse tree
	 */
	void enterAsignacionAbreviada(yParser.AsignacionAbreviadaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignacionAbreviada}.
	 * @param ctx the parse tree
	 */
	void exitAsignacionAbreviada(yParser.AsignacionAbreviadaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignacionIncremento}.
	 * @param ctx the parse tree
	 */
	void enterAsignacionIncremento(yParser.AsignacionIncrementoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignacionIncremento}.
	 * @param ctx the parse tree
	 */
	void exitAsignacionIncremento(yParser.AsignacionIncrementoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#asignacionDecremento}.
	 * @param ctx the parse tree
	 */
	void enterAsignacionDecremento(yParser.AsignacionDecrementoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#asignacionDecremento}.
	 * @param ctx the parse tree
	 */
	void exitAsignacionDecremento(yParser.AsignacionDecrementoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaMientrasHacer}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaMientrasHacer(yParser.SentenciaMientrasHacerContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaMientrasHacer}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaMientrasHacer(yParser.SentenciaMientrasHacerContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#sentenciaHacerMientras}.
	 * @param ctx the parse tree
	 */
	void enterSentenciaHacerMientras(yParser.SentenciaHacerMientrasContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#sentenciaHacerMientras}.
	 * @param ctx the parse tree
	 */
	void exitSentenciaHacerMientras(yParser.SentenciaHacerMientrasContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#expresion}.
	 * @param ctx the parse tree
	 */
	void enterExpresion(yParser.ExpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#expresion}.
	 * @param ctx the parse tree
	 */
	void exitExpresion(yParser.ExpresionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#exprLogica}.
	 * @param ctx the parse tree
	 */
	void enterExprLogica(yParser.ExprLogicaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#exprLogica}.
	 * @param ctx the parse tree
	 */
	void exitExprLogica(yParser.ExprLogicaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#exprRelacional}.
	 * @param ctx the parse tree
	 */
	void enterExprRelacional(yParser.ExprRelacionalContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#exprRelacional}.
	 * @param ctx the parse tree
	 */
	void exitExprRelacional(yParser.ExprRelacionalContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#exprAritmetica}.
	 * @param ctx the parse tree
	 */
	void enterExprAritmetica(yParser.ExprAritmeticaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#exprAritmetica}.
	 * @param ctx the parse tree
	 */
	void exitExprAritmetica(yParser.ExprAritmeticaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#termino}.
	 * @param ctx the parse tree
	 */
	void enterTermino(yParser.TerminoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#termino}.
	 * @param ctx the parse tree
	 */
	void exitTermino(yParser.TerminoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(yParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(yParser.FactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#valor}.
	 * @param ctx the parse tree
	 */
	void enterValor(yParser.ValorContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#valor}.
	 * @param ctx the parse tree
	 */
	void exitValor(yParser.ValorContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#valorPrimitivo}.
	 * @param ctx the parse tree
	 */
	void enterValorPrimitivo(yParser.ValorPrimitivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#valorPrimitivo}.
	 * @param ctx the parse tree
	 */
	void exitValorPrimitivo(yParser.ValorPrimitivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#tipoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void enterTipoPrimitivo(yParser.TipoPrimitivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#tipoPrimitivo}.
	 * @param ctx the parse tree
	 */
	void exitTipoPrimitivo(yParser.TipoPrimitivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#entero}.
	 * @param ctx the parse tree
	 */
	void enterEntero(yParser.EnteroContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#entero}.
	 * @param ctx the parse tree
	 */
	void exitEntero(yParser.EnteroContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#cadena}.
	 * @param ctx the parse tree
	 */
	void enterCadena(yParser.CadenaContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#cadena}.
	 * @param ctx the parse tree
	 */
	void exitCadena(yParser.CadenaContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#decimal}.
	 * @param ctx the parse tree
	 */
	void enterDecimal(yParser.DecimalContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#decimal}.
	 * @param ctx the parse tree
	 */
	void exitDecimal(yParser.DecimalContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#caracter}.
	 * @param ctx the parse tree
	 */
	void enterCaracter(yParser.CaracterContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#caracter}.
	 * @param ctx the parse tree
	 */
	void exitCaracter(yParser.CaracterContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#verdadero}.
	 * @param ctx the parse tree
	 */
	void enterVerdadero(yParser.VerdaderoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#verdadero}.
	 * @param ctx the parse tree
	 */
	void exitVerdadero(yParser.VerdaderoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#falso}.
	 * @param ctx the parse tree
	 */
	void enterFalso(yParser.FalsoContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#falso}.
	 * @param ctx the parse tree
	 */
	void exitFalso(yParser.FalsoContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#valorVariable}.
	 * @param ctx the parse tree
	 */
	void enterValorVariable(yParser.ValorVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#valorVariable}.
	 * @param ctx the parse tree
	 */
	void exitValorVariable(yParser.ValorVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#valorEstructura}.
	 * @param ctx the parse tree
	 */
	void enterValorEstructura(yParser.ValorEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#valorEstructura}.
	 * @param ctx the parse tree
	 */
	void exitValorEstructura(yParser.ValorEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#valorArreglo}.
	 * @param ctx the parse tree
	 */
	void enterValorArreglo(yParser.ValorArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#valorArreglo}.
	 * @param ctx the parse tree
	 */
	void exitValorArreglo(yParser.ValorArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#accesoIndiceArreglo}.
	 * @param ctx the parse tree
	 */
	void enterAccesoIndiceArreglo(yParser.AccesoIndiceArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#accesoIndiceArreglo}.
	 * @param ctx the parse tree
	 */
	void exitAccesoIndiceArreglo(yParser.AccesoIndiceArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#posicionArreglo}.
	 * @param ctx the parse tree
	 */
	void enterPosicionArreglo(yParser.PosicionArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#posicionArreglo}.
	 * @param ctx the parse tree
	 */
	void exitPosicionArreglo(yParser.PosicionArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#accesoAtributoEstructura}.
	 * @param ctx the parse tree
	 */
	void enterAccesoAtributoEstructura(yParser.AccesoAtributoEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#accesoAtributoEstructura}.
	 * @param ctx the parse tree
	 */
	void exitAccesoAtributoEstructura(yParser.AccesoAtributoEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#atributoEstructura}.
	 * @param ctx the parse tree
	 */
	void enterAtributoEstructura(yParser.AtributoEstructuraContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#atributoEstructura}.
	 * @param ctx the parse tree
	 */
	void exitAtributoEstructura(yParser.AtributoEstructuraContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#llamadaFuncion}.
	 * @param ctx the parse tree
	 */
	void enterLlamadaFuncion(yParser.LlamadaFuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#llamadaFuncion}.
	 * @param ctx the parse tree
	 */
	void exitLlamadaFuncion(yParser.LlamadaFuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#listaArgumentos}.
	 * @param ctx the parse tree
	 */
	void enterListaArgumentos(yParser.ListaArgumentosContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#listaArgumentos}.
	 * @param ctx the parse tree
	 */
	void exitListaArgumentos(yParser.ListaArgumentosContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#funcionEspecial}.
	 * @param ctx the parse tree
	 */
	void enterFuncionEspecial(yParser.FuncionEspecialContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#funcionEspecial}.
	 * @param ctx the parse tree
	 */
	void exitFuncionEspecial(yParser.FuncionEspecialContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#funcionImprimir}.
	 * @param ctx the parse tree
	 */
	void enterFuncionImprimir(yParser.FuncionImprimirContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#funcionImprimir}.
	 * @param ctx the parse tree
	 */
	void exitFuncionImprimir(yParser.FuncionImprimirContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#funcionLeer}.
	 * @param ctx the parse tree
	 */
	void enterFuncionLeer(yParser.FuncionLeerContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#funcionLeer}.
	 * @param ctx the parse tree
	 */
	void exitFuncionLeer(yParser.FuncionLeerContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#romper}.
	 * @param ctx the parse tree
	 */
	void enterRomper(yParser.RomperContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#romper}.
	 * @param ctx the parse tree
	 */
	void exitRomper(yParser.RomperContext ctx);
	/**
	 * Enter a parse tree produced by {@link yParser#continuar}.
	 * @param ctx the parse tree
	 */
	void enterContinuar(yParser.ContinuarContext ctx);
	/**
	 * Exit a parse tree produced by {@link yParser#continuar}.
	 * @param ctx the parse tree
	 */
	void exitContinuar(yParser.ContinuarContext ctx);
}