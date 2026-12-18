// Generated from com/mycompany/pig_latin/PigLatin.g4 by ANTLR 4.13.2
package com.mycompany.pig_latin;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PigLatinParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, FINIS_PRINCIPAL=13, NUMERUS=14, TEXTUM=15, 
		DECIMALIS=16, LITTERA=17, ESTO=18, SERIES=19, VERUM=20, FALSUS=21, SI=22, 
		FINIS=23, ALITER=24, DUM=25, FACERE=26, PER=27, VARIABILES=28, MAIOR=29, 
		NEGACION=30, BOOL=31, PERGE=32, INTERRUMPE=33, NOVUS=34, IMPORT=35, SUMA=36, 
		RESTA=37, MULTIPLICACION=38, DIVISION=39, LEER_TEXTO=40, IMPRIMIR_TEXTO=41, 
		IGUALDAD=42, DESIGUALDAD=43, MENOR_QUE=44, MAYOR_QUE=45, MAYOR_IGUAL_QUE=46, 
		MENOR_IGUAL_QUE=47, ASIGNACION=48, AND=49, OR=50, SUMA_ABREVIADA=51, RESTA_ABREVIADA=52, 
		ID=53, DECIMAL=54, ENTERO=55, CARACTER=56, CADENA=57, ESPACIO=58, COMENTARIO_LINEA=59, 
		COMENTARIO_MULTILINEA=60;
	public static final int
		RULE_programa = 0, RULE_importaciones = 1, RULE_path = 2, RULE_rutaCarpetas = 3, 
		RULE_nombreArchivo = 4, RULE_extensionArchivo = 5, RULE_defVariable = 6, 
		RULE_variables = 7, RULE_listaDeclaracion = 8, RULE_declararVariable = 9, 
		RULE_variable = 10, RULE_arreglo = 11, RULE_objeto = 12, RULE_tipoDato = 13, 
		RULE_tipoPrimitivo = 14, RULE_tipoObjeto = 15, RULE_tipoEstructura = 16, 
		RULE_asignarVariable = 17, RULE_asignarVariablePrimitiva = 18, RULE_asignarVariableArreglo = 19, 
		RULE_valoresLlaves = 20, RULE_asignarVariableObjeto = 21, RULE_instanciaObjeto = 22, 
		RULE_argumento = 23, RULE_instanciaObjetoArg = 24, RULE_asignarAtributoObjeto = 25, 
		RULE_asignarVariableEstructura = 26, RULE_declAsignVariable = 27, RULE_declAsignPrimitivo = 28, 
		RULE_declAsignArreglo = 29, RULE_tamanioArreglo = 30, RULE_declAsignObjeto = 31, 
		RULE_idAsignacion = 32, RULE_expresion = 33, RULE_exprLogica = 34, RULE_exprRelacional = 35, 
		RULE_exprAritmetica = 36, RULE_termino = 37, RULE_factor = 38, RULE_valor = 39, 
		RULE_valorPrimitivo = 40, RULE_valorNoPrimitivo = 41, RULE_valorVariable = 42, 
		RULE_valorPosicionArreglo = 43, RULE_valorEstructura = 44, RULE_valorObjeto = 45, 
		RULE_accesoDatosVariables = 46, RULE_accesoMiembro = 47, RULE_tipoIncremento = 48, 
		RULE_defPrincipal = 49, RULE_instruccion = 50, RULE_sentencia = 51, RULE_sentenciaFuncionEspecial = 52, 
		RULE_funcionLeerTextoConsola = 53, RULE_leerSinGuardar = 54, RULE_leerGuardar = 55, 
		RULE_funcionImprimirTexto = 56, RULE_sentenciaInstruccion = 57, RULE_sentenciaSi = 58, 
		RULE_condicionalSi = 59, RULE_condicional = 60, RULE_condicionalAliterSi = 61, 
		RULE_condicionalAliter = 62, RULE_seccionInstruccion = 63, RULE_sentenciaVariable = 64, 
		RULE_sentenciaCiclo = 65, RULE_cicloDum = 66, RULE_condicionalDum = 67, 
		RULE_cicloFacereDum = 68, RULE_cicloPer = 69, RULE_condicionalPer = 70, 
		RULE_sentenciaLlamarFuncion = 71, RULE_funcion = 72;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "importaciones", "path", "rutaCarpetas", "nombreArchivo", 
			"extensionArchivo", "defVariable", "variables", "listaDeclaracion", "declararVariable", 
			"variable", "arreglo", "objeto", "tipoDato", "tipoPrimitivo", "tipoObjeto", 
			"tipoEstructura", "asignarVariable", "asignarVariablePrimitiva", "asignarVariableArreglo", 
			"valoresLlaves", "asignarVariableObjeto", "instanciaObjeto", "argumento", 
			"instanciaObjetoArg", "asignarAtributoObjeto", "asignarVariableEstructura", 
			"declAsignVariable", "declAsignPrimitivo", "declAsignArreglo", "tamanioArreglo", 
			"declAsignObjeto", "idAsignacion", "expresion", "exprLogica", "exprRelacional", 
			"exprAritmetica", "termino", "factor", "valor", "valorPrimitivo", "valorNoPrimitivo", 
			"valorVariable", "valorPosicionArreglo", "valorEstructura", "valorObjeto", 
			"accesoDatosVariables", "accesoMiembro", "tipoIncremento", "defPrincipal", 
			"instruccion", "sentencia", "sentenciaFuncionEspecial", "funcionLeerTextoConsola", 
			"leerSinGuardar", "leerGuardar", "funcionImprimirTexto", "sentenciaInstruccion", 
			"sentenciaSi", "condicionalSi", "condicional", "condicionalAliterSi", 
			"condicionalAliter", "seccionInstruccion", "sentenciaVariable", "sentenciaCiclo", 
			"cicloDum", "condicionalDum", "cicloFacereDum", "cicloPer", "condicionalPer", 
			"sentenciaLlamarFuncion", "funcion"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "'.'", "'.z'", "'.y'", "':'", "'{'", "','", "'}'", "'('", 
			"')'", "'['", "']'", "'FINIS'", "'numerus'", "'textum'", "'decimalis'", 
			"'littera'", "'esto'", "'series'", "'verum'", "'falsus'", "'si'", "'finis'", 
			"'aliter'", "'dum'", "'facere'", "'per'", "'VARIABILES'", "'MAIOR'", 
			"'non'", "'bool'", "'perge'", "'interrumpe'", "'novus'", "'import'", 
			"'+'", "'-'", "'*'", "'/'", "'<<'", "'>>'", "'=='", "'!='", "'<'", "'>'", 
			"'>='", "'<='", "'='", "'&&'", "'||'", "'++'", "'--'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, "FINIS_PRINCIPAL", "NUMERUS", "TEXTUM", "DECIMALIS", "LITTERA", 
			"ESTO", "SERIES", "VERUM", "FALSUS", "SI", "FINIS", "ALITER", "DUM", 
			"FACERE", "PER", "VARIABILES", "MAIOR", "NEGACION", "BOOL", "PERGE", 
			"INTERRUMPE", "NOVUS", "IMPORT", "SUMA", "RESTA", "MULTIPLICACION", "DIVISION", 
			"LEER_TEXTO", "IMPRIMIR_TEXTO", "IGUALDAD", "DESIGUALDAD", "MENOR_QUE", 
			"MAYOR_QUE", "MAYOR_IGUAL_QUE", "MENOR_IGUAL_QUE", "ASIGNACION", "AND", 
			"OR", "SUMA_ABREVIADA", "RESTA_ABREVIADA", "ID", "DECIMAL", "ENTERO", 
			"CARACTER", "CADENA", "ESPACIO", "COMENTARIO_LINEA", "COMENTARIO_MULTILINEA"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "PigLatin.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PigLatinParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public DefPrincipalContext defPrincipal() {
			return getRuleContext(DefPrincipalContext.class,0);
		}
		public TerminalNode FINIS_PRINCIPAL() { return getToken(PigLatinParser.FINIS_PRINCIPAL, 0); }
		public TerminalNode EOF() { return getToken(PigLatinParser.EOF, 0); }
		public List<ImportacionesContext> importaciones() {
			return getRuleContexts(ImportacionesContext.class);
		}
		public ImportacionesContext importaciones(int i) {
			return getRuleContext(ImportacionesContext.class,i);
		}
		public DefVariableContext defVariable() {
			return getRuleContext(DefVariableContext.class,0);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IMPORT) {
				{
				{
				setState(146);
				importaciones();
				}
				}
				setState(151);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(153);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VARIABILES) {
				{
				setState(152);
				defVariable();
				}
			}

			setState(155);
			defPrincipal();
			setState(156);
			match(FINIS_PRINCIPAL);
			setState(157);
			match(T__0);
			setState(158);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportacionesContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(PigLatinParser.IMPORT, 0); }
		public PathContext path() {
			return getRuleContext(PathContext.class,0);
		}
		public ImportacionesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importaciones; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterImportaciones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitImportaciones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitImportaciones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportacionesContext importaciones() throws RecognitionException {
		ImportacionesContext _localctx = new ImportacionesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_importaciones);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			match(IMPORT);
			setState(161);
			path();
			setState(162);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PathContext extends ParserRuleContext {
		public NombreArchivoContext nombreArchivo() {
			return getRuleContext(NombreArchivoContext.class,0);
		}
		public List<RutaCarpetasContext> rutaCarpetas() {
			return getRuleContexts(RutaCarpetasContext.class);
		}
		public RutaCarpetasContext rutaCarpetas(int i) {
			return getRuleContext(RutaCarpetasContext.class,i);
		}
		public PathContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_path; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterPath(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitPath(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitPath(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PathContext path() throws RecognitionException {
		PathContext _localctx = new PathContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_path);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(164);
					rutaCarpetas();
					setState(165);
					match(T__1);
					}
					} 
				}
				setState(171);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			}
			setState(172);
			nombreArchivo();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RutaCarpetasContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public RutaCarpetasContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rutaCarpetas; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterRutaCarpetas(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitRutaCarpetas(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitRutaCarpetas(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RutaCarpetasContext rutaCarpetas() throws RecognitionException {
		RutaCarpetasContext _localctx = new RutaCarpetasContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_rutaCarpetas);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(174);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NombreArchivoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ExtensionArchivoContext extensionArchivo() {
			return getRuleContext(ExtensionArchivoContext.class,0);
		}
		public NombreArchivoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nombreArchivo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterNombreArchivo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitNombreArchivo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitNombreArchivo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NombreArchivoContext nombreArchivo() throws RecognitionException {
		NombreArchivoContext _localctx = new NombreArchivoContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_nombreArchivo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(176);
			match(ID);
			setState(177);
			extensionArchivo();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExtensionArchivoContext extends ParserRuleContext {
		public ExtensionArchivoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_extensionArchivo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterExtensionArchivo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitExtensionArchivo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExtensionArchivo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExtensionArchivoContext extensionArchivo() throws RecognitionException {
		ExtensionArchivoContext _localctx = new ExtensionArchivoContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_extensionArchivo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(179);
			_la = _input.LA(1);
			if ( !(_la==T__2 || _la==T__3) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefVariableContext extends ParserRuleContext {
		public TerminalNode VARIABILES() { return getToken(PigLatinParser.VARIABILES, 0); }
		public TerminalNode MAYOR_QUE() { return getToken(PigLatinParser.MAYOR_QUE, 0); }
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public DefVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDefVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDefVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDefVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefVariableContext defVariable() throws RecognitionException {
		DefVariableContext _localctx = new DefVariableContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_defVariable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			match(VARIABILES);
			setState(182);
			match(MAYOR_QUE);
			setState(183);
			variables();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariablesContext extends ParserRuleContext {
		public List<ListaDeclaracionContext> listaDeclaracion() {
			return getRuleContexts(ListaDeclaracionContext.class);
		}
		public ListaDeclaracionContext listaDeclaracion(int i) {
			return getRuleContext(ListaDeclaracionContext.class,i);
		}
		public VariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariablesContext variables() throws RecognitionException {
		VariablesContext _localctx = new VariablesContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_variables);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(188);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9007199255527424L) != 0)) {
				{
				{
				setState(185);
				listaDeclaracion();
				}
				}
				setState(190);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaDeclaracionContext extends ParserRuleContext {
		public DeclararVariableContext declararVariable() {
			return getRuleContext(DeclararVariableContext.class,0);
		}
		public AsignarVariableContext asignarVariable() {
			return getRuleContext(AsignarVariableContext.class,0);
		}
		public DeclAsignVariableContext declAsignVariable() {
			return getRuleContext(DeclAsignVariableContext.class,0);
		}
		public ListaDeclaracionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaDeclaracion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterListaDeclaracion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitListaDeclaracion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitListaDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaDeclaracionContext listaDeclaracion() throws RecognitionException {
		ListaDeclaracionContext _localctx = new ListaDeclaracionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_listaDeclaracion);
		try {
			setState(194);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(191);
				declararVariable();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(192);
				asignarVariable();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(193);
				declAsignVariable();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclararVariableContext extends ParserRuleContext {
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public ArregloContext arreglo() {
			return getRuleContext(ArregloContext.class,0);
		}
		public ObjetoContext objeto() {
			return getRuleContext(ObjetoContext.class,0);
		}
		public DeclararVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declararVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDeclararVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDeclararVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclararVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclararVariableContext declararVariable() throws RecognitionException {
		DeclararVariableContext _localctx = new DeclararVariableContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_declararVariable);
		try {
			setState(205);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(196);
				variable();
				setState(197);
				match(T__0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(199);
				arreglo();
				setState(200);
				match(T__0);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(202);
				objeto();
				setState(203);
				match(T__0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public VariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableContext variable() throws RecognitionException {
		VariableContext _localctx = new VariableContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_variable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(207);
			match(ESTO);
			setState(208);
			match(ID);
			setState(209);
			match(T__4);
			setState(210);
			tipoDato();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArregloContext extends ParserRuleContext {
		public TerminalNode SERIES() { return getToken(PigLatinParser.SERIES, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TamanioArregloContext tamanioArreglo() {
			return getRuleContext(TamanioArregloContext.class,0);
		}
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public ArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arreglo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterArreglo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitArreglo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArregloContext arreglo() throws RecognitionException {
		ArregloContext _localctx = new ArregloContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_arreglo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(212);
			match(SERIES);
			setState(213);
			match(ID);
			setState(214);
			tamanioArreglo();
			setState(215);
			match(T__4);
			setState(216);
			tipoDato();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjetoContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoObjetoContext tipoObjeto() {
			return getRuleContext(TipoObjetoContext.class,0);
		}
		public ObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjetoContext objeto() throws RecognitionException {
		ObjetoContext _localctx = new ObjetoContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_objeto);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			match(ESTO);
			setState(219);
			match(ID);
			setState(220);
			match(T__4);
			setState(221);
			tipoObjeto();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoDatoContext extends ParserRuleContext {
		public TipoPrimitivoContext tipoPrimitivo() {
			return getRuleContext(TipoPrimitivoContext.class,0);
		}
		public TipoObjetoContext tipoObjeto() {
			return getRuleContext(TipoObjetoContext.class,0);
		}
		public TipoEstructuraContext tipoEstructura() {
			return getRuleContext(TipoEstructuraContext.class,0);
		}
		public TipoDatoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoDato; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTipoDato(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTipoDato(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoDato(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoDatoContext tipoDato() throws RecognitionException {
		TipoDatoContext _localctx = new TipoDatoContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_tipoDato);
		try {
			setState(226);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(223);
				tipoPrimitivo();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(224);
				tipoObjeto();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(225);
				tipoEstructura();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoPrimitivoContext extends ParserRuleContext {
		public TerminalNode NUMERUS() { return getToken(PigLatinParser.NUMERUS, 0); }
		public TerminalNode TEXTUM() { return getToken(PigLatinParser.TEXTUM, 0); }
		public TerminalNode DECIMALIS() { return getToken(PigLatinParser.DECIMALIS, 0); }
		public TerminalNode LITTERA() { return getToken(PigLatinParser.LITTERA, 0); }
		public TerminalNode BOOL() { return getToken(PigLatinParser.BOOL, 0); }
		public TipoPrimitivoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoPrimitivo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTipoPrimitivo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTipoPrimitivo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoPrimitivo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoPrimitivoContext tipoPrimitivo() throws RecognitionException {
		TipoPrimitivoContext _localctx = new TipoPrimitivoContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_tipoPrimitivo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(228);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2147729408L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoObjetoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTipoObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTipoObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoObjetoContext tipoObjeto() throws RecognitionException {
		TipoObjetoContext _localctx = new TipoObjetoContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_tipoObjeto);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoEstructuraContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoEstructuraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoEstructura; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTipoEstructura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTipoEstructura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoEstructura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoEstructuraContext tipoEstructura() throws RecognitionException {
		TipoEstructuraContext _localctx = new TipoEstructuraContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_tipoEstructura);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(232);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignarVariableContext extends ParserRuleContext {
		public AsignarVariablePrimitivaContext asignarVariablePrimitiva() {
			return getRuleContext(AsignarVariablePrimitivaContext.class,0);
		}
		public AsignarVariableArregloContext asignarVariableArreglo() {
			return getRuleContext(AsignarVariableArregloContext.class,0);
		}
		public AsignarVariableObjetoContext asignarVariableObjeto() {
			return getRuleContext(AsignarVariableObjetoContext.class,0);
		}
		public AsignarVariableEstructuraContext asignarVariableEstructura() {
			return getRuleContext(AsignarVariableEstructuraContext.class,0);
		}
		public AsignarVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignarVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAsignarVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAsignarVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAsignarVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignarVariableContext asignarVariable() throws RecognitionException {
		AsignarVariableContext _localctx = new AsignarVariableContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_asignarVariable);
		try {
			setState(246);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(234);
				asignarVariablePrimitiva();
				setState(235);
				match(T__0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(237);
				asignarVariableArreglo();
				setState(238);
				match(T__0);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(240);
				asignarVariableObjeto();
				setState(241);
				match(T__0);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(243);
				asignarVariableEstructura();
				setState(244);
				match(T__0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignarVariablePrimitivaContext extends ParserRuleContext {
		public IdAsignacionContext idAsignacion() {
			return getRuleContext(IdAsignacionContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TipoIncrementoContext tipoIncremento() {
			return getRuleContext(TipoIncrementoContext.class,0);
		}
		public AsignarVariablePrimitivaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignarVariablePrimitiva; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAsignarVariablePrimitiva(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAsignarVariablePrimitiva(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAsignarVariablePrimitiva(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignarVariablePrimitivaContext asignarVariablePrimitiva() throws RecognitionException {
		AsignarVariablePrimitivaContext _localctx = new AsignarVariablePrimitivaContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_asignarVariablePrimitiva);
		try {
			setState(252);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(248);
				idAsignacion();
				setState(249);
				expresion();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(251);
				tipoIncremento();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignarVariableArregloContext extends ParserRuleContext {
		public IdAsignacionContext idAsignacion() {
			return getRuleContext(IdAsignacionContext.class,0);
		}
		public ValoresLlavesContext valoresLlaves() {
			return getRuleContext(ValoresLlavesContext.class,0);
		}
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TamanioArregloContext tamanioArreglo() {
			return getRuleContext(TamanioArregloContext.class,0);
		}
		public TerminalNode ASIGNACION() { return getToken(PigLatinParser.ASIGNACION, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public AsignarVariableArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignarVariableArreglo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAsignarVariableArreglo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAsignarVariableArreglo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAsignarVariableArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignarVariableArregloContext asignarVariableArreglo() throws RecognitionException {
		AsignarVariableArregloContext _localctx = new AsignarVariableArregloContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_asignarVariableArreglo);
		try {
			setState(262);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(254);
				idAsignacion();
				setState(255);
				valoresLlaves();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(257);
				match(ID);
				setState(258);
				tamanioArreglo();
				setState(259);
				match(ASIGNACION);
				setState(260);
				expresion();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValoresLlavesContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public ValoresLlavesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valoresLlaves; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValoresLlaves(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValoresLlaves(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValoresLlaves(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValoresLlavesContext valoresLlaves() throws RecognitionException {
		ValoresLlavesContext _localctx = new ValoresLlavesContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_valoresLlaves);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(264);
			match(T__5);
			setState(265);
			expresion();
			setState(270);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__6) {
				{
				{
				setState(266);
				match(T__6);
				setState(267);
				expresion();
				}
				}
				setState(272);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(273);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignarVariableObjetoContext extends ParserRuleContext {
		public IdAsignacionContext idAsignacion() {
			return getRuleContext(IdAsignacionContext.class,0);
		}
		public TipoObjetoContext tipoObjeto() {
			return getRuleContext(TipoObjetoContext.class,0);
		}
		public InstanciaObjetoContext instanciaObjeto() {
			return getRuleContext(InstanciaObjetoContext.class,0);
		}
		public AsignarAtributoObjetoContext asignarAtributoObjeto() {
			return getRuleContext(AsignarAtributoObjetoContext.class,0);
		}
		public AsignarVariableObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignarVariableObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAsignarVariableObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAsignarVariableObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAsignarVariableObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignarVariableObjetoContext asignarVariableObjeto() throws RecognitionException {
		AsignarVariableObjetoContext _localctx = new AsignarVariableObjetoContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_asignarVariableObjeto);
		try {
			setState(282);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(275);
				idAsignacion();
				setState(276);
				tipoObjeto();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(278);
				idAsignacion();
				setState(279);
				instanciaObjeto();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(281);
				asignarAtributoObjeto();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstanciaObjetoContext extends ParserRuleContext {
		public TerminalNode NOVUS() { return getToken(PigLatinParser.NOVUS, 0); }
		public List<TipoObjetoContext> tipoObjeto() {
			return getRuleContexts(TipoObjetoContext.class);
		}
		public TipoObjetoContext tipoObjeto(int i) {
			return getRuleContext(TipoObjetoContext.class,i);
		}
		public ArgumentoContext argumento() {
			return getRuleContext(ArgumentoContext.class,0);
		}
		public InstanciaObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instanciaObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterInstanciaObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitInstanciaObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitInstanciaObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstanciaObjetoContext instanciaObjeto() throws RecognitionException {
		InstanciaObjetoContext _localctx = new InstanciaObjetoContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_instanciaObjeto);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(284);
			match(NOVUS);
			setState(285);
			tipoObjeto();
			setState(286);
			match(T__8);
			setState(288);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 279223332592681536L) != 0)) {
				{
				setState(287);
				argumento();
				}
			}

			setState(290);
			match(T__9);
			setState(291);
			match(T__4);
			setState(292);
			tipoObjeto();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentoContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<InstanciaObjetoArgContext> instanciaObjetoArg() {
			return getRuleContexts(InstanciaObjetoArgContext.class);
		}
		public InstanciaObjetoArgContext instanciaObjetoArg(int i) {
			return getRuleContext(InstanciaObjetoArgContext.class,i);
		}
		public ArgumentoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumento; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterArgumento(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitArgumento(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitArgumento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentoContext argumento() throws RecognitionException {
		ArgumentoContext _localctx = new ArgumentoContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_argumento);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(296);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				{
				setState(294);
				expresion();
				}
				break;
			case 2:
				{
				setState(295);
				instanciaObjetoArg();
				}
				break;
			}
			setState(305);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__6) {
				{
				{
				setState(298);
				match(T__6);
				setState(301);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
				case 1:
					{
					setState(299);
					expresion();
					}
					break;
				case 2:
					{
					setState(300);
					instanciaObjetoArg();
					}
					break;
				}
				}
				}
				setState(307);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstanciaObjetoArgContext extends ParserRuleContext {
		public TerminalNode NOVUS() { return getToken(PigLatinParser.NOVUS, 0); }
		public TipoObjetoContext tipoObjeto() {
			return getRuleContext(TipoObjetoContext.class,0);
		}
		public ArgumentoContext argumento() {
			return getRuleContext(ArgumentoContext.class,0);
		}
		public InstanciaObjetoArgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instanciaObjetoArg; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterInstanciaObjetoArg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitInstanciaObjetoArg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitInstanciaObjetoArg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstanciaObjetoArgContext instanciaObjetoArg() throws RecognitionException {
		InstanciaObjetoArgContext _localctx = new InstanciaObjetoArgContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_instanciaObjetoArg);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(308);
			match(NOVUS);
			setState(309);
			tipoObjeto();
			setState(310);
			match(T__8);
			setState(312);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 279223332592681536L) != 0)) {
				{
				setState(311);
				argumento();
				}
			}

			setState(314);
			match(T__9);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignarAtributoObjetoContext extends ParserRuleContext {
		public AccesoDatosVariablesContext accesoDatosVariables() {
			return getRuleContext(AccesoDatosVariablesContext.class,0);
		}
		public TerminalNode ASIGNACION() { return getToken(PigLatinParser.ASIGNACION, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public AsignarAtributoObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignarAtributoObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAsignarAtributoObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAsignarAtributoObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAsignarAtributoObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignarAtributoObjetoContext asignarAtributoObjeto() throws RecognitionException {
		AsignarAtributoObjetoContext _localctx = new AsignarAtributoObjetoContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_asignarAtributoObjeto);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(316);
			accesoDatosVariables();
			setState(317);
			match(ASIGNACION);
			setState(318);
			expresion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignarVariableEstructuraContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoEstructuraContext tipoEstructura() {
			return getRuleContext(TipoEstructuraContext.class,0);
		}
		public ValoresLlavesContext valoresLlaves() {
			return getRuleContext(ValoresLlavesContext.class,0);
		}
		public AsignarVariableEstructuraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignarVariableEstructura; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAsignarVariableEstructura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAsignarVariableEstructura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAsignarVariableEstructura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignarVariableEstructuraContext asignarVariableEstructura() throws RecognitionException {
		AsignarVariableEstructuraContext _localctx = new AsignarVariableEstructuraContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_asignarVariableEstructura);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(320);
			match(ESTO);
			setState(321);
			match(ID);
			setState(322);
			match(T__4);
			setState(323);
			tipoEstructura();
			setState(324);
			valoresLlaves();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclAsignVariableContext extends ParserRuleContext {
		public DeclAsignPrimitivoContext declAsignPrimitivo() {
			return getRuleContext(DeclAsignPrimitivoContext.class,0);
		}
		public DeclAsignArregloContext declAsignArreglo() {
			return getRuleContext(DeclAsignArregloContext.class,0);
		}
		public DeclAsignObjetoContext declAsignObjeto() {
			return getRuleContext(DeclAsignObjetoContext.class,0);
		}
		public DeclAsignVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declAsignVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDeclAsignVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDeclAsignVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclAsignVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclAsignVariableContext declAsignVariable() throws RecognitionException {
		DeclAsignVariableContext _localctx = new DeclAsignVariableContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_declAsignVariable);
		try {
			setState(335);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(326);
				declAsignPrimitivo();
				setState(327);
				match(T__0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(329);
				declAsignArreglo();
				setState(330);
				match(T__0);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(332);
				declAsignObjeto();
				setState(333);
				match(T__0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclAsignPrimitivoContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoPrimitivoContext tipoPrimitivo() {
			return getRuleContext(TipoPrimitivoContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public DeclAsignPrimitivoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declAsignPrimitivo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDeclAsignPrimitivo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDeclAsignPrimitivo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclAsignPrimitivo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclAsignPrimitivoContext declAsignPrimitivo() throws RecognitionException {
		DeclAsignPrimitivoContext _localctx = new DeclAsignPrimitivoContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_declAsignPrimitivo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(337);
			match(ESTO);
			setState(338);
			match(ID);
			setState(339);
			match(T__4);
			setState(340);
			tipoPrimitivo();
			setState(341);
			expresion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclAsignArregloContext extends ParserRuleContext {
		public TerminalNode SERIES() { return getToken(PigLatinParser.SERIES, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TamanioArregloContext tamanioArreglo() {
			return getRuleContext(TamanioArregloContext.class,0);
		}
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public ValoresLlavesContext valoresLlaves() {
			return getRuleContext(ValoresLlavesContext.class,0);
		}
		public DeclAsignArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declAsignArreglo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDeclAsignArreglo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDeclAsignArreglo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclAsignArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclAsignArregloContext declAsignArreglo() throws RecognitionException {
		DeclAsignArregloContext _localctx = new DeclAsignArregloContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_declAsignArreglo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(343);
			match(SERIES);
			setState(344);
			match(ID);
			setState(345);
			tamanioArreglo();
			setState(346);
			match(T__4);
			setState(347);
			tipoDato();
			setState(348);
			valoresLlaves();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TamanioArregloContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TamanioArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tamanioArreglo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTamanioArreglo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTamanioArreglo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTamanioArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TamanioArregloContext tamanioArreglo() throws RecognitionException {
		TamanioArregloContext _localctx = new TamanioArregloContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_tamanioArreglo);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(350);
			match(T__10);
			setState(351);
			expresion();
			setState(352);
			match(T__11);
			setState(359);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(353);
					match(T__10);
					setState(354);
					expresion();
					setState(355);
					match(T__11);
					}
					} 
				}
				setState(361);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclAsignObjetoContext extends ParserRuleContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public InstanciaObjetoContext instanciaObjeto() {
			return getRuleContext(InstanciaObjetoContext.class,0);
		}
		public DeclAsignObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declAsignObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDeclAsignObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDeclAsignObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclAsignObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclAsignObjetoContext declAsignObjeto() throws RecognitionException {
		DeclAsignObjetoContext _localctx = new DeclAsignObjetoContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_declAsignObjeto);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(362);
			match(ESTO);
			setState(363);
			match(ID);
			setState(364);
			match(T__4);
			setState(365);
			instanciaObjeto();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdAsignacionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode ASIGNACION() { return getToken(PigLatinParser.ASIGNACION, 0); }
		public IdAsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_idAsignacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterIdAsignacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitIdAsignacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitIdAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdAsignacionContext idAsignacion() throws RecognitionException {
		IdAsignacionContext _localctx = new IdAsignacionContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_idAsignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
			match(ID);
			setState(368);
			match(ASIGNACION);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpresionContext extends ParserRuleContext {
		public ExprLogicaContext exprLogica() {
			return getRuleContext(ExprLogicaContext.class,0);
		}
		public ExpresionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expresion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterExpresion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitExpresion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExpresion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpresionContext expresion() throws RecognitionException {
		ExpresionContext _localctx = new ExpresionContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_expresion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(370);
			exprLogica(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprLogicaContext extends ParserRuleContext {
		public ExprRelacionalContext exprRelacional() {
			return getRuleContext(ExprRelacionalContext.class,0);
		}
		public List<ExprLogicaContext> exprLogica() {
			return getRuleContexts(ExprLogicaContext.class);
		}
		public ExprLogicaContext exprLogica(int i) {
			return getRuleContext(ExprLogicaContext.class,i);
		}
		public TerminalNode AND() { return getToken(PigLatinParser.AND, 0); }
		public TerminalNode OR() { return getToken(PigLatinParser.OR, 0); }
		public ExprLogicaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprLogica; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterExprLogica(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitExprLogica(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprLogica(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprLogicaContext exprLogica() throws RecognitionException {
		return exprLogica(0);
	}

	private ExprLogicaContext exprLogica(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprLogicaContext _localctx = new ExprLogicaContext(_ctx, _parentState);
		ExprLogicaContext _prevctx = _localctx;
		int _startState = 68;
		enterRecursionRule(_localctx, 68, RULE_exprLogica, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(373);
			exprRelacional(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(383);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(381);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
					case 1:
						{
						_localctx = new ExprLogicaContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprLogica);
						setState(375);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(376);
						match(AND);
						setState(377);
						exprLogica(4);
						}
						break;
					case 2:
						{
						_localctx = new ExprLogicaContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprLogica);
						setState(378);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(379);
						match(OR);
						setState(380);
						exprLogica(3);
						}
						break;
					}
					} 
				}
				setState(385);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprRelacionalContext extends ParserRuleContext {
		public ExprAritmeticaContext exprAritmetica() {
			return getRuleContext(ExprAritmeticaContext.class,0);
		}
		public ExprRelacionalContext exprRelacional() {
			return getRuleContext(ExprRelacionalContext.class,0);
		}
		public TerminalNode IGUALDAD() { return getToken(PigLatinParser.IGUALDAD, 0); }
		public TerminalNode DESIGUALDAD() { return getToken(PigLatinParser.DESIGUALDAD, 0); }
		public TerminalNode MAYOR_QUE() { return getToken(PigLatinParser.MAYOR_QUE, 0); }
		public TerminalNode MENOR_QUE() { return getToken(PigLatinParser.MENOR_QUE, 0); }
		public TerminalNode MAYOR_IGUAL_QUE() { return getToken(PigLatinParser.MAYOR_IGUAL_QUE, 0); }
		public TerminalNode MENOR_IGUAL_QUE() { return getToken(PigLatinParser.MENOR_IGUAL_QUE, 0); }
		public ExprRelacionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprRelacional; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterExprRelacional(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitExprRelacional(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprRelacional(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprRelacionalContext exprRelacional() throws RecognitionException {
		return exprRelacional(0);
	}

	private ExprRelacionalContext exprRelacional(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprRelacionalContext _localctx = new ExprRelacionalContext(_ctx, _parentState);
		ExprRelacionalContext _prevctx = _localctx;
		int _startState = 70;
		enterRecursionRule(_localctx, 70, RULE_exprRelacional, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(387);
			exprAritmetica(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(409);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(407);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
					case 1:
						{
						_localctx = new ExprRelacionalContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprRelacional);
						setState(389);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(390);
						match(IGUALDAD);
						setState(391);
						exprAritmetica(0);
						}
						break;
					case 2:
						{
						_localctx = new ExprRelacionalContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprRelacional);
						setState(392);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(393);
						match(DESIGUALDAD);
						setState(394);
						exprAritmetica(0);
						}
						break;
					case 3:
						{
						_localctx = new ExprRelacionalContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprRelacional);
						setState(395);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(396);
						match(MAYOR_QUE);
						setState(397);
						exprAritmetica(0);
						}
						break;
					case 4:
						{
						_localctx = new ExprRelacionalContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprRelacional);
						setState(398);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(399);
						match(MENOR_QUE);
						setState(400);
						exprAritmetica(0);
						}
						break;
					case 5:
						{
						_localctx = new ExprRelacionalContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprRelacional);
						setState(401);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(402);
						match(MAYOR_IGUAL_QUE);
						setState(403);
						exprAritmetica(0);
						}
						break;
					case 6:
						{
						_localctx = new ExprRelacionalContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exprRelacional);
						setState(404);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(405);
						match(MENOR_IGUAL_QUE);
						setState(406);
						exprAritmetica(0);
						}
						break;
					}
					} 
				}
				setState(411);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprAritmeticaContext extends ParserRuleContext {
		public TerminoContext termino() {
			return getRuleContext(TerminoContext.class,0);
		}
		public ExprAritmeticaContext exprAritmetica() {
			return getRuleContext(ExprAritmeticaContext.class,0);
		}
		public TerminalNode SUMA() { return getToken(PigLatinParser.SUMA, 0); }
		public TerminalNode RESTA() { return getToken(PigLatinParser.RESTA, 0); }
		public ExprAritmeticaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprAritmetica; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterExprAritmetica(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitExprAritmetica(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprAritmetica(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprAritmeticaContext exprAritmetica() throws RecognitionException {
		return exprAritmetica(0);
	}

	private ExprAritmeticaContext exprAritmetica(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprAritmeticaContext _localctx = new ExprAritmeticaContext(_ctx, _parentState);
		ExprAritmeticaContext _prevctx = _localctx;
		int _startState = 72;
		enterRecursionRule(_localctx, 72, RULE_exprAritmetica, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(413);
			termino(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(420);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ExprAritmeticaContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_exprAritmetica);
					setState(415);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(416);
					_la = _input.LA(1);
					if ( !(_la==SUMA || _la==RESTA) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(417);
					termino(0);
					}
					} 
				}
				setState(422);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TerminoContext extends ParserRuleContext {
		public FactorContext factor() {
			return getRuleContext(FactorContext.class,0);
		}
		public TerminoContext termino() {
			return getRuleContext(TerminoContext.class,0);
		}
		public TerminalNode MULTIPLICACION() { return getToken(PigLatinParser.MULTIPLICACION, 0); }
		public TerminalNode DIVISION() { return getToken(PigLatinParser.DIVISION, 0); }
		public TerminoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_termino; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTermino(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTermino(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTermino(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TerminoContext termino() throws RecognitionException {
		return termino(0);
	}

	private TerminoContext termino(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		TerminoContext _localctx = new TerminoContext(_ctx, _parentState);
		TerminoContext _prevctx = _localctx;
		int _startState = 74;
		enterRecursionRule(_localctx, 74, RULE_termino, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(424);
			factor();
			}
			_ctx.stop = _input.LT(-1);
			setState(431);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new TerminoContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_termino);
					setState(426);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(427);
					_la = _input.LA(1);
					if ( !(_la==MULTIPLICACION || _la==DIVISION) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(428);
					factor();
					}
					} 
				}
				setState(433);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FactorContext extends ParserRuleContext {
		public TerminalNode NEGACION() { return getToken(PigLatinParser.NEGACION, 0); }
		public FactorContext factor() {
			return getRuleContext(FactorContext.class,0);
		}
		public TerminalNode RESTA() { return getToken(PigLatinParser.RESTA, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ValorContext valor() {
			return getRuleContext(ValorContext.class,0);
		}
		public FactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_factor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterFactor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitFactor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitFactor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FactorContext factor() throws RecognitionException {
		FactorContext _localctx = new FactorContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_factor);
		try {
			setState(443);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NEGACION:
				enterOuterAlt(_localctx, 1);
				{
				setState(434);
				match(NEGACION);
				setState(435);
				factor();
				}
				break;
			case RESTA:
				enterOuterAlt(_localctx, 2);
				{
				setState(436);
				match(RESTA);
				setState(437);
				factor();
				}
				break;
			case T__8:
				enterOuterAlt(_localctx, 3);
				{
				setState(438);
				match(T__8);
				setState(439);
				expresion();
				setState(440);
				match(T__9);
				}
				break;
			case T__5:
			case VERUM:
			case FALSUS:
			case NOVUS:
			case ID:
			case DECIMAL:
			case ENTERO:
			case CARACTER:
			case CADENA:
				enterOuterAlt(_localctx, 4);
				{
				setState(442);
				valor();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorContext extends ParserRuleContext {
		public ValorPrimitivoContext valorPrimitivo() {
			return getRuleContext(ValorPrimitivoContext.class,0);
		}
		public ValorNoPrimitivoContext valorNoPrimitivo() {
			return getRuleContext(ValorNoPrimitivoContext.class,0);
		}
		public ValorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorContext valor() throws RecognitionException {
		ValorContext _localctx = new ValorContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_valor);
		try {
			setState(447);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VERUM:
			case FALSUS:
			case DECIMAL:
			case ENTERO:
			case CARACTER:
			case CADENA:
				enterOuterAlt(_localctx, 1);
				{
				setState(445);
				valorPrimitivo();
				}
				break;
			case T__5:
			case NOVUS:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(446);
				valorNoPrimitivo();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorPrimitivoContext extends ParserRuleContext {
		public TerminalNode ENTERO() { return getToken(PigLatinParser.ENTERO, 0); }
		public TerminalNode CADENA() { return getToken(PigLatinParser.CADENA, 0); }
		public TerminalNode DECIMAL() { return getToken(PigLatinParser.DECIMAL, 0); }
		public TerminalNode CARACTER() { return getToken(PigLatinParser.CARACTER, 0); }
		public TerminalNode VERUM() { return getToken(PigLatinParser.VERUM, 0); }
		public TerminalNode FALSUS() { return getToken(PigLatinParser.FALSUS, 0); }
		public ValorPrimitivoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorPrimitivo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValorPrimitivo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValorPrimitivo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorPrimitivo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorPrimitivoContext valorPrimitivo() throws RecognitionException {
		ValorPrimitivoContext _localctx = new ValorPrimitivoContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_valorPrimitivo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(449);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 270215977645375488L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorNoPrimitivoContext extends ParserRuleContext {
		public ValorVariableContext valorVariable() {
			return getRuleContext(ValorVariableContext.class,0);
		}
		public ValorPosicionArregloContext valorPosicionArreglo() {
			return getRuleContext(ValorPosicionArregloContext.class,0);
		}
		public ValorEstructuraContext valorEstructura() {
			return getRuleContext(ValorEstructuraContext.class,0);
		}
		public ValorObjetoContext valorObjeto() {
			return getRuleContext(ValorObjetoContext.class,0);
		}
		public AccesoDatosVariablesContext accesoDatosVariables() {
			return getRuleContext(AccesoDatosVariablesContext.class,0);
		}
		public ValorNoPrimitivoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorNoPrimitivo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValorNoPrimitivo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValorNoPrimitivo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorNoPrimitivo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorNoPrimitivoContext valorNoPrimitivo() throws RecognitionException {
		ValorNoPrimitivoContext _localctx = new ValorNoPrimitivoContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_valorNoPrimitivo);
		try {
			setState(456);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(451);
				valorVariable();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(452);
				valorPosicionArreglo();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(453);
				valorEstructura();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(454);
				valorObjeto();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(455);
				accesoDatosVariables();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorVariableContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ValorVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValorVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValorVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorVariableContext valorVariable() throws RecognitionException {
		ValorVariableContext _localctx = new ValorVariableContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_valorVariable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(458);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorPosicionArregloContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ValorPosicionArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorPosicionArreglo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValorPosicionArreglo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValorPosicionArreglo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorPosicionArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorPosicionArregloContext valorPosicionArreglo() throws RecognitionException {
		ValorPosicionArregloContext _localctx = new ValorPosicionArregloContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_valorPosicionArreglo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(460);
			match(ID);
			setState(461);
			match(T__10);
			setState(462);
			expresion();
			setState(463);
			match(T__11);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorEstructuraContext extends ParserRuleContext {
		public ValoresLlavesContext valoresLlaves() {
			return getRuleContext(ValoresLlavesContext.class,0);
		}
		public ValorEstructuraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorEstructura; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValorEstructura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValorEstructura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorEstructura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorEstructuraContext valorEstructura() throws RecognitionException {
		ValorEstructuraContext _localctx = new ValorEstructuraContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_valorEstructura);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(465);
			valoresLlaves();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorObjetoContext extends ParserRuleContext {
		public InstanciaObjetoContext instanciaObjeto() {
			return getRuleContext(InstanciaObjetoContext.class,0);
		}
		public ValorObjetoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorObjeto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterValorObjeto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitValorObjeto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorObjeto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorObjetoContext valorObjeto() throws RecognitionException {
		ValorObjetoContext _localctx = new ValorObjetoContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_valorObjeto);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(467);
			instanciaObjeto();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccesoDatosVariablesContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public List<AccesoMiembroContext> accesoMiembro() {
			return getRuleContexts(AccesoMiembroContext.class);
		}
		public AccesoMiembroContext accesoMiembro(int i) {
			return getRuleContext(AccesoMiembroContext.class,i);
		}
		public AccesoDatosVariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accesoDatosVariables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAccesoDatosVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAccesoDatosVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAccesoDatosVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccesoDatosVariablesContext accesoDatosVariables() throws RecognitionException {
		AccesoDatosVariablesContext _localctx = new AccesoDatosVariablesContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_accesoDatosVariables);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(469);
			match(ID);
			setState(471); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(470);
					accesoMiembro();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(473); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccesoMiembroContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ArgumentoContext argumento() {
			return getRuleContext(ArgumentoContext.class,0);
		}
		public TamanioArregloContext tamanioArreglo() {
			return getRuleContext(TamanioArregloContext.class,0);
		}
		public AccesoMiembroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accesoMiembro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterAccesoMiembro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitAccesoMiembro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitAccesoMiembro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccesoMiembroContext accesoMiembro() throws RecognitionException {
		AccesoMiembroContext _localctx = new AccesoMiembroContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_accesoMiembro);
		int _la;
		try {
			setState(485);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,30,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(475);
				match(T__1);
				setState(476);
				match(ID);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(477);
				match(T__1);
				setState(478);
				match(ID);
				setState(479);
				match(T__8);
				setState(481);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 279223332592681536L) != 0)) {
					{
					setState(480);
					argumento();
					}
				}

				setState(483);
				match(T__9);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(484);
				tamanioArreglo();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoIncrementoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode SUMA_ABREVIADA() { return getToken(PigLatinParser.SUMA_ABREVIADA, 0); }
		public TerminalNode RESTA_ABREVIADA() { return getToken(PigLatinParser.RESTA_ABREVIADA, 0); }
		public TipoIncrementoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoIncremento; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterTipoIncremento(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitTipoIncremento(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoIncremento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoIncrementoContext tipoIncremento() throws RecognitionException {
		TipoIncrementoContext _localctx = new TipoIncrementoContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_tipoIncremento);
		try {
			setState(491);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(487);
				match(ID);
				setState(488);
				match(SUMA_ABREVIADA);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(489);
				match(ID);
				setState(490);
				match(RESTA_ABREVIADA);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefPrincipalContext extends ParserRuleContext {
		public TerminalNode MAIOR() { return getToken(PigLatinParser.MAIOR, 0); }
		public TerminalNode MAYOR_QUE() { return getToken(PigLatinParser.MAYOR_QUE, 0); }
		public InstruccionContext instruccion() {
			return getRuleContext(InstruccionContext.class,0);
		}
		public DefPrincipalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defPrincipal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterDefPrincipal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitDefPrincipal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDefPrincipal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefPrincipalContext defPrincipal() throws RecognitionException {
		DefPrincipalContext _localctx = new DefPrincipalContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_defPrincipal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(493);
			match(MAIOR);
			setState(494);
			match(MAYOR_QUE);
			setState(495);
			instruccion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstruccionContext extends ParserRuleContext {
		public List<SentenciaContext> sentencia() {
			return getRuleContexts(SentenciaContext.class);
		}
		public SentenciaContext sentencia(int i) {
			return getRuleContext(SentenciaContext.class,i);
		}
		public InstruccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruccion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterInstruccion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitInstruccion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitInstruccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstruccionContext instruccion() throws RecognitionException {
		InstruccionContext _localctx = new InstruccionContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_instruccion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(500);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9010498028961792L) != 0)) {
				{
				{
				setState(497);
				sentencia();
				}
				}
				setState(502);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaContext extends ParserRuleContext {
		public SentenciaFuncionEspecialContext sentenciaFuncionEspecial() {
			return getRuleContext(SentenciaFuncionEspecialContext.class,0);
		}
		public SentenciaInstruccionContext sentenciaInstruccion() {
			return getRuleContext(SentenciaInstruccionContext.class,0);
		}
		public SentenciaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentencia; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentencia(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentencia(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentencia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaContext sentencia() throws RecognitionException {
		SentenciaContext _localctx = new SentenciaContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_sentencia);
		try {
			setState(505);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(503);
				sentenciaFuncionEspecial();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(504);
				sentenciaInstruccion();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaFuncionEspecialContext extends ParserRuleContext {
		public FuncionLeerTextoConsolaContext funcionLeerTextoConsola() {
			return getRuleContext(FuncionLeerTextoConsolaContext.class,0);
		}
		public FuncionImprimirTextoContext funcionImprimirTexto() {
			return getRuleContext(FuncionImprimirTextoContext.class,0);
		}
		public SentenciaFuncionEspecialContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaFuncionEspecial; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentenciaFuncionEspecial(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentenciaFuncionEspecial(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaFuncionEspecial(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaFuncionEspecialContext sentenciaFuncionEspecial() throws RecognitionException {
		SentenciaFuncionEspecialContext _localctx = new SentenciaFuncionEspecialContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_sentenciaFuncionEspecial);
		try {
			setState(513);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LEER_TEXTO:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(507);
				funcionLeerTextoConsola();
				setState(508);
				match(T__0);
				}
				break;
			case IMPRIMIR_TEXTO:
				enterOuterAlt(_localctx, 2);
				{
				setState(510);
				funcionImprimirTexto();
				setState(511);
				match(T__0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncionLeerTextoConsolaContext extends ParserRuleContext {
		public LeerSinGuardarContext leerSinGuardar() {
			return getRuleContext(LeerSinGuardarContext.class,0);
		}
		public LeerGuardarContext leerGuardar() {
			return getRuleContext(LeerGuardarContext.class,0);
		}
		public FuncionLeerTextoConsolaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcionLeerTextoConsola; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterFuncionLeerTextoConsola(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitFuncionLeerTextoConsola(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitFuncionLeerTextoConsola(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncionLeerTextoConsolaContext funcionLeerTextoConsola() throws RecognitionException {
		FuncionLeerTextoConsolaContext _localctx = new FuncionLeerTextoConsolaContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_funcionLeerTextoConsola);
		try {
			setState(517);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LEER_TEXTO:
				enterOuterAlt(_localctx, 1);
				{
				setState(515);
				leerSinGuardar();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(516);
				leerGuardar();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LeerSinGuardarContext extends ParserRuleContext {
		public TerminalNode LEER_TEXTO() { return getToken(PigLatinParser.LEER_TEXTO, 0); }
		public LeerSinGuardarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_leerSinGuardar; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterLeerSinGuardar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitLeerSinGuardar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLeerSinGuardar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LeerSinGuardarContext leerSinGuardar() throws RecognitionException {
		LeerSinGuardarContext _localctx = new LeerSinGuardarContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_leerSinGuardar);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(519);
			match(LEER_TEXTO);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LeerGuardarContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode LEER_TEXTO() { return getToken(PigLatinParser.LEER_TEXTO, 0); }
		public LeerGuardarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_leerGuardar; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterLeerGuardar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitLeerGuardar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLeerGuardar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LeerGuardarContext leerGuardar() throws RecognitionException {
		LeerGuardarContext _localctx = new LeerGuardarContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_leerGuardar);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(521);
			match(ID);
			setState(522);
			match(LEER_TEXTO);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncionImprimirTextoContext extends ParserRuleContext {
		public List<TerminalNode> IMPRIMIR_TEXTO() { return getTokens(PigLatinParser.IMPRIMIR_TEXTO); }
		public TerminalNode IMPRIMIR_TEXTO(int i) {
			return getToken(PigLatinParser.IMPRIMIR_TEXTO, i);
		}
		public List<TerminalNode> CADENA() { return getTokens(PigLatinParser.CADENA); }
		public TerminalNode CADENA(int i) {
			return getToken(PigLatinParser.CADENA, i);
		}
		public List<TerminalNode> ID() { return getTokens(PigLatinParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PigLatinParser.ID, i);
		}
		public List<FuncionContext> funcion() {
			return getRuleContexts(FuncionContext.class);
		}
		public FuncionContext funcion(int i) {
			return getRuleContext(FuncionContext.class,i);
		}
		public FuncionImprimirTextoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcionImprimirTexto; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterFuncionImprimirTexto(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitFuncionImprimirTexto(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitFuncionImprimirTexto(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncionImprimirTextoContext funcionImprimirTexto() throws RecognitionException {
		FuncionImprimirTextoContext _localctx = new FuncionImprimirTextoContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_funcionImprimirTexto);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(530); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(524);
				match(IMPRIMIR_TEXTO);
				setState(528);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,36,_ctx) ) {
				case 1:
					{
					setState(525);
					match(CADENA);
					}
					break;
				case 2:
					{
					setState(526);
					match(ID);
					}
					break;
				case 3:
					{
					setState(527);
					funcion();
					}
					break;
				}
				}
				}
				setState(532); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==IMPRIMIR_TEXTO );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaInstruccionContext extends ParserRuleContext {
		public SentenciaSiContext sentenciaSi() {
			return getRuleContext(SentenciaSiContext.class,0);
		}
		public SentenciaVariableContext sentenciaVariable() {
			return getRuleContext(SentenciaVariableContext.class,0);
		}
		public SentenciaCicloContext sentenciaCiclo() {
			return getRuleContext(SentenciaCicloContext.class,0);
		}
		public SentenciaLlamarFuncionContext sentenciaLlamarFuncion() {
			return getRuleContext(SentenciaLlamarFuncionContext.class,0);
		}
		public SentenciaInstruccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaInstruccion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentenciaInstruccion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentenciaInstruccion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaInstruccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaInstruccionContext sentenciaInstruccion() throws RecognitionException {
		SentenciaInstruccionContext _localctx = new SentenciaInstruccionContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_sentenciaInstruccion);
		try {
			setState(538);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(534);
				sentenciaSi();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(535);
				sentenciaVariable();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(536);
				sentenciaCiclo();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(537);
				sentenciaLlamarFuncion();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaSiContext extends ParserRuleContext {
		public CondicionalSiContext condicionalSi() {
			return getRuleContext(CondicionalSiContext.class,0);
		}
		public List<CondicionalAliterSiContext> condicionalAliterSi() {
			return getRuleContexts(CondicionalAliterSiContext.class);
		}
		public CondicionalAliterSiContext condicionalAliterSi(int i) {
			return getRuleContext(CondicionalAliterSiContext.class,i);
		}
		public CondicionalAliterContext condicionalAliter() {
			return getRuleContext(CondicionalAliterContext.class,0);
		}
		public SentenciaSiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaSi; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentenciaSi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentenciaSi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaSi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaSiContext sentenciaSi() throws RecognitionException {
		SentenciaSiContext _localctx = new SentenciaSiContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_sentenciaSi);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(540);
			condicionalSi();
			setState(544);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(541);
					condicionalAliterSi();
					}
					} 
				}
				setState(546);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			}
			setState(548);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ALITER) {
				{
				setState(547);
				condicionalAliter();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionalSiContext extends ParserRuleContext {
		public TerminalNode SI() { return getToken(PigLatinParser.SI, 0); }
		public CondicionalContext condicional() {
			return getRuleContext(CondicionalContext.class,0);
		}
		public SeccionInstruccionContext seccionInstruccion() {
			return getRuleContext(SeccionInstruccionContext.class,0);
		}
		public CondicionalSiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionalSi; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCondicionalSi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCondicionalSi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCondicionalSi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalSiContext condicionalSi() throws RecognitionException {
		CondicionalSiContext _localctx = new CondicionalSiContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_condicionalSi);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(550);
			match(SI);
			setState(551);
			condicional();
			setState(552);
			seccionInstruccion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionalContext extends ParserRuleContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public CondicionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicional; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCondicional(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCondicional(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCondicional(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalContext condicional() throws RecognitionException {
		CondicionalContext _localctx = new CondicionalContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_condicional);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(554);
			match(T__8);
			setState(555);
			expresion();
			setState(556);
			match(T__9);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionalAliterSiContext extends ParserRuleContext {
		public TerminalNode ALITER() { return getToken(PigLatinParser.ALITER, 0); }
		public CondicionalContext condicional() {
			return getRuleContext(CondicionalContext.class,0);
		}
		public SeccionInstruccionContext seccionInstruccion() {
			return getRuleContext(SeccionInstruccionContext.class,0);
		}
		public CondicionalAliterSiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionalAliterSi; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCondicionalAliterSi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCondicionalAliterSi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCondicionalAliterSi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalAliterSiContext condicionalAliterSi() throws RecognitionException {
		CondicionalAliterSiContext _localctx = new CondicionalAliterSiContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_condicionalAliterSi);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(558);
			match(ALITER);
			setState(559);
			condicional();
			setState(560);
			seccionInstruccion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionalAliterContext extends ParserRuleContext {
		public TerminalNode ALITER() { return getToken(PigLatinParser.ALITER, 0); }
		public SeccionInstruccionContext seccionInstruccion() {
			return getRuleContext(SeccionInstruccionContext.class,0);
		}
		public CondicionalAliterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionalAliter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCondicionalAliter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCondicionalAliter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCondicionalAliter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalAliterContext condicionalAliter() throws RecognitionException {
		CondicionalAliterContext _localctx = new CondicionalAliterContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_condicionalAliter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(562);
			match(ALITER);
			setState(563);
			seccionInstruccion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeccionInstruccionContext extends ParserRuleContext {
		public InstruccionContext instruccion() {
			return getRuleContext(InstruccionContext.class,0);
		}
		public SeccionInstruccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionInstruccion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSeccionInstruccion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSeccionInstruccion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSeccionInstruccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionInstruccionContext seccionInstruccion() throws RecognitionException {
		SeccionInstruccionContext _localctx = new SeccionInstruccionContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_seccionInstruccion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(565);
			match(T__5);
			setState(566);
			instruccion();
			setState(567);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaVariableContext extends ParserRuleContext {
		public AsignarVariableContext asignarVariable() {
			return getRuleContext(AsignarVariableContext.class,0);
		}
		public SentenciaVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentenciaVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentenciaVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaVariableContext sentenciaVariable() throws RecognitionException {
		SentenciaVariableContext _localctx = new SentenciaVariableContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_sentenciaVariable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(569);
			asignarVariable();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaCicloContext extends ParserRuleContext {
		public CicloDumContext cicloDum() {
			return getRuleContext(CicloDumContext.class,0);
		}
		public CicloFacereDumContext cicloFacereDum() {
			return getRuleContext(CicloFacereDumContext.class,0);
		}
		public CicloPerContext cicloPer() {
			return getRuleContext(CicloPerContext.class,0);
		}
		public SentenciaCicloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaCiclo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentenciaCiclo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentenciaCiclo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaCiclo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaCicloContext sentenciaCiclo() throws RecognitionException {
		SentenciaCicloContext _localctx = new SentenciaCicloContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_sentenciaCiclo);
		try {
			setState(574);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DUM:
				enterOuterAlt(_localctx, 1);
				{
				setState(571);
				cicloDum();
				}
				break;
			case FACERE:
				enterOuterAlt(_localctx, 2);
				{
				setState(572);
				cicloFacereDum();
				}
				break;
			case PER:
				enterOuterAlt(_localctx, 3);
				{
				setState(573);
				cicloPer();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CicloDumContext extends ParserRuleContext {
		public CondicionalDumContext condicionalDum() {
			return getRuleContext(CondicionalDumContext.class,0);
		}
		public SeccionInstruccionContext seccionInstruccion() {
			return getRuleContext(SeccionInstruccionContext.class,0);
		}
		public CicloDumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cicloDum; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCicloDum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCicloDum(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCicloDum(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CicloDumContext cicloDum() throws RecognitionException {
		CicloDumContext _localctx = new CicloDumContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_cicloDum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(576);
			condicionalDum();
			setState(577);
			seccionInstruccion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionalDumContext extends ParserRuleContext {
		public TerminalNode DUM() { return getToken(PigLatinParser.DUM, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public CondicionalDumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionalDum; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCondicionalDum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCondicionalDum(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCondicionalDum(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalDumContext condicionalDum() throws RecognitionException {
		CondicionalDumContext _localctx = new CondicionalDumContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_condicionalDum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(579);
			match(DUM);
			setState(580);
			match(T__8);
			setState(581);
			expresion();
			setState(582);
			match(T__9);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CicloFacereDumContext extends ParserRuleContext {
		public TerminalNode FACERE() { return getToken(PigLatinParser.FACERE, 0); }
		public SeccionInstruccionContext seccionInstruccion() {
			return getRuleContext(SeccionInstruccionContext.class,0);
		}
		public CondicionalDumContext condicionalDum() {
			return getRuleContext(CondicionalDumContext.class,0);
		}
		public CicloFacereDumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cicloFacereDum; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCicloFacereDum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCicloFacereDum(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCicloFacereDum(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CicloFacereDumContext cicloFacereDum() throws RecognitionException {
		CicloFacereDumContext _localctx = new CicloFacereDumContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_cicloFacereDum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(584);
			match(FACERE);
			setState(585);
			seccionInstruccion();
			setState(586);
			condicionalDum();
			setState(587);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CicloPerContext extends ParserRuleContext {
		public TerminalNode PER() { return getToken(PigLatinParser.PER, 0); }
		public CondicionalPerContext condicionalPer() {
			return getRuleContext(CondicionalPerContext.class,0);
		}
		public SeccionInstruccionContext seccionInstruccion() {
			return getRuleContext(SeccionInstruccionContext.class,0);
		}
		public CicloPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cicloPer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCicloPer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCicloPer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCicloPer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CicloPerContext cicloPer() throws RecognitionException {
		CicloPerContext _localctx = new CicloPerContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_cicloPer);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(589);
			match(PER);
			setState(590);
			condicionalPer();
			setState(591);
			seccionInstruccion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionalPerContext extends ParserRuleContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TipoIncrementoContext tipoIncremento() {
			return getRuleContext(TipoIncrementoContext.class,0);
		}
		public AsignarVariablePrimitivaContext asignarVariablePrimitiva() {
			return getRuleContext(AsignarVariablePrimitivaContext.class,0);
		}
		public DeclAsignPrimitivoContext declAsignPrimitivo() {
			return getRuleContext(DeclAsignPrimitivoContext.class,0);
		}
		public CondicionalPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionalPer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterCondicionalPer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitCondicionalPer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitCondicionalPer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalPerContext condicionalPer() throws RecognitionException {
		CondicionalPerContext _localctx = new CondicionalPerContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_condicionalPer);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(593);
			match(T__8);
			setState(596);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				{
				setState(594);
				asignarVariablePrimitiva();
				}
				break;
			case ESTO:
				{
				setState(595);
				declAsignPrimitivo();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(598);
			match(T__0);
			setState(599);
			expresion();
			setState(600);
			match(T__0);
			setState(601);
			tipoIncremento();
			setState(602);
			match(T__9);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaLlamarFuncionContext extends ParserRuleContext {
		public FuncionContext funcion() {
			return getRuleContext(FuncionContext.class,0);
		}
		public SentenciaLlamarFuncionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaLlamarFuncion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterSentenciaLlamarFuncion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitSentenciaLlamarFuncion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaLlamarFuncion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaLlamarFuncionContext sentenciaLlamarFuncion() throws RecognitionException {
		SentenciaLlamarFuncionContext _localctx = new SentenciaLlamarFuncionContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_sentenciaLlamarFuncion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(604);
			funcion();
			setState(605);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncionContext extends ParserRuleContext {
		public AccesoDatosVariablesContext accesoDatosVariables() {
			return getRuleContext(AccesoDatosVariablesContext.class,0);
		}
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ArgumentoContext argumento() {
			return getRuleContext(ArgumentoContext.class,0);
		}
		public FuncionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).enterFuncion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PigLatinListener ) ((PigLatinListener)listener).exitFuncion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitFuncion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncionContext funcion() throws RecognitionException {
		FuncionContext _localctx = new FuncionContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_funcion);
		try {
			setState(613);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(607);
				accesoDatosVariables();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(608);
				match(ID);
				setState(609);
				match(T__8);
				setState(610);
				argumento();
				setState(611);
				match(T__9);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 34:
			return exprLogica_sempred((ExprLogicaContext)_localctx, predIndex);
		case 35:
			return exprRelacional_sempred((ExprRelacionalContext)_localctx, predIndex);
		case 36:
			return exprAritmetica_sempred((ExprAritmeticaContext)_localctx, predIndex);
		case 37:
			return termino_sempred((TerminoContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean exprLogica_sempred(ExprLogicaContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean exprRelacional_sempred(ExprRelacionalContext _localctx, int predIndex) {
		switch (predIndex) {
		case 2:
			return precpred(_ctx, 7);
		case 3:
			return precpred(_ctx, 6);
		case 4:
			return precpred(_ctx, 5);
		case 5:
			return precpred(_ctx, 4);
		case 6:
			return precpred(_ctx, 3);
		case 7:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean exprAritmetica_sempred(ExprAritmeticaContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean termino_sempred(TerminoContext _localctx, int predIndex) {
		switch (predIndex) {
		case 9:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001<\u0268\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007@\u0002"+
		"A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007E\u0002"+
		"F\u0007F\u0002G\u0007G\u0002H\u0007H\u0001\u0000\u0005\u0000\u0094\b\u0000"+
		"\n\u0000\f\u0000\u0097\t\u0000\u0001\u0000\u0003\u0000\u009a\b\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005"+
		"\u0002\u00a8\b\u0002\n\u0002\f\u0002\u00ab\t\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0005\u0007\u00bb\b\u0007\n\u0007\f\u0007\u00be\t\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0003\b\u00c3\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0003\t\u00ce\b\t\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0003\r\u00e3\b\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0003\u0011\u00f7\b\u0011\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0003\u0012\u00fd\b\u0012\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003"+
		"\u0013\u0107\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0005"+
		"\u0014\u010d\b\u0014\n\u0014\f\u0014\u0110\t\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0003\u0015\u011b\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0003\u0016\u0121\b\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0017\u0001\u0017\u0003\u0017\u0129\b\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0003\u0017\u012e\b\u0017\u0005\u0017\u0130\b"+
		"\u0017\n\u0017\f\u0017\u0133\t\u0017\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0003\u0018\u0139\b\u0018\u0001\u0018\u0001\u0018\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0003\u001b\u0150\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u0166\b\u001e"+
		"\n\u001e\f\u001e\u0169\t\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001!\u0001!\u0001\"\u0001\""+
		"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0005\"\u017e"+
		"\b\"\n\"\f\"\u0181\t\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0005#\u0198\b#\n#\f#\u019b\t#\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0005$\u01a3\b$\n$\f$\u01a6\t$\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0005%\u01ae\b%\n%\f%\u01b1\t%\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u01bc\b&\u0001"+
		"\'\u0001\'\u0003\'\u01c0\b\'\u0001(\u0001(\u0001)\u0001)\u0001)\u0001"+
		")\u0001)\u0003)\u01c9\b)\u0001*\u0001*\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001,\u0001,\u0001-\u0001-\u0001.\u0001.\u0004.\u01d8\b.\u000b.\f."+
		"\u01d9\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0003/\u01e2\b/\u0001"+
		"/\u0001/\u0003/\u01e6\b/\u00010\u00010\u00010\u00010\u00030\u01ec\b0\u0001"+
		"1\u00011\u00011\u00011\u00012\u00052\u01f3\b2\n2\f2\u01f6\t2\u00013\u0001"+
		"3\u00033\u01fa\b3\u00014\u00014\u00014\u00014\u00014\u00014\u00034\u0202"+
		"\b4\u00015\u00015\u00035\u0206\b5\u00016\u00016\u00017\u00017\u00017\u0001"+
		"8\u00018\u00018\u00018\u00038\u0211\b8\u00048\u0213\b8\u000b8\f8\u0214"+
		"\u00019\u00019\u00019\u00019\u00039\u021b\b9\u0001:\u0001:\u0005:\u021f"+
		"\b:\n:\f:\u0222\t:\u0001:\u0003:\u0225\b:\u0001;\u0001;\u0001;\u0001;"+
		"\u0001<\u0001<\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0001>\u0001"+
		">\u0001>\u0001?\u0001?\u0001?\u0001?\u0001@\u0001@\u0001A\u0001A\u0001"+
		"A\u0003A\u023f\bA\u0001B\u0001B\u0001B\u0001C\u0001C\u0001C\u0001C\u0001"+
		"C\u0001D\u0001D\u0001D\u0001D\u0001D\u0001E\u0001E\u0001E\u0001E\u0001"+
		"F\u0001F\u0001F\u0003F\u0255\bF\u0001F\u0001F\u0001F\u0001F\u0001F\u0001"+
		"F\u0001G\u0001G\u0001G\u0001H\u0001H\u0001H\u0001H\u0001H\u0001H\u0003"+
		"H\u0266\bH\u0001H\u0000\u0004DFHJI\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDF"+
		"HJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088\u008a\u008c"+
		"\u008e\u0090\u0000\u0005\u0001\u0000\u0003\u0004\u0002\u0000\u000e\u0011"+
		"\u001f\u001f\u0001\u0000$%\u0001\u0000&\'\u0002\u0000\u0014\u001569\u025f"+
		"\u0000\u0095\u0001\u0000\u0000\u0000\u0002\u00a0\u0001\u0000\u0000\u0000"+
		"\u0004\u00a9\u0001\u0000\u0000\u0000\u0006\u00ae\u0001\u0000\u0000\u0000"+
		"\b\u00b0\u0001\u0000\u0000\u0000\n\u00b3\u0001\u0000\u0000\u0000\f\u00b5"+
		"\u0001\u0000\u0000\u0000\u000e\u00bc\u0001\u0000\u0000\u0000\u0010\u00c2"+
		"\u0001\u0000\u0000\u0000\u0012\u00cd\u0001\u0000\u0000\u0000\u0014\u00cf"+
		"\u0001\u0000\u0000\u0000\u0016\u00d4\u0001\u0000\u0000\u0000\u0018\u00da"+
		"\u0001\u0000\u0000\u0000\u001a\u00e2\u0001\u0000\u0000\u0000\u001c\u00e4"+
		"\u0001\u0000\u0000\u0000\u001e\u00e6\u0001\u0000\u0000\u0000 \u00e8\u0001"+
		"\u0000\u0000\u0000\"\u00f6\u0001\u0000\u0000\u0000$\u00fc\u0001\u0000"+
		"\u0000\u0000&\u0106\u0001\u0000\u0000\u0000(\u0108\u0001\u0000\u0000\u0000"+
		"*\u011a\u0001\u0000\u0000\u0000,\u011c\u0001\u0000\u0000\u0000.\u0128"+
		"\u0001\u0000\u0000\u00000\u0134\u0001\u0000\u0000\u00002\u013c\u0001\u0000"+
		"\u0000\u00004\u0140\u0001\u0000\u0000\u00006\u014f\u0001\u0000\u0000\u0000"+
		"8\u0151\u0001\u0000\u0000\u0000:\u0157\u0001\u0000\u0000\u0000<\u015e"+
		"\u0001\u0000\u0000\u0000>\u016a\u0001\u0000\u0000\u0000@\u016f\u0001\u0000"+
		"\u0000\u0000B\u0172\u0001\u0000\u0000\u0000D\u0174\u0001\u0000\u0000\u0000"+
		"F\u0182\u0001\u0000\u0000\u0000H\u019c\u0001\u0000\u0000\u0000J\u01a7"+
		"\u0001\u0000\u0000\u0000L\u01bb\u0001\u0000\u0000\u0000N\u01bf\u0001\u0000"+
		"\u0000\u0000P\u01c1\u0001\u0000\u0000\u0000R\u01c8\u0001\u0000\u0000\u0000"+
		"T\u01ca\u0001\u0000\u0000\u0000V\u01cc\u0001\u0000\u0000\u0000X\u01d1"+
		"\u0001\u0000\u0000\u0000Z\u01d3\u0001\u0000\u0000\u0000\\\u01d5\u0001"+
		"\u0000\u0000\u0000^\u01e5\u0001\u0000\u0000\u0000`\u01eb\u0001\u0000\u0000"+
		"\u0000b\u01ed\u0001\u0000\u0000\u0000d\u01f4\u0001\u0000\u0000\u0000f"+
		"\u01f9\u0001\u0000\u0000\u0000h\u0201\u0001\u0000\u0000\u0000j\u0205\u0001"+
		"\u0000\u0000\u0000l\u0207\u0001\u0000\u0000\u0000n\u0209\u0001\u0000\u0000"+
		"\u0000p\u0212\u0001\u0000\u0000\u0000r\u021a\u0001\u0000\u0000\u0000t"+
		"\u021c\u0001\u0000\u0000\u0000v\u0226\u0001\u0000\u0000\u0000x\u022a\u0001"+
		"\u0000\u0000\u0000z\u022e\u0001\u0000\u0000\u0000|\u0232\u0001\u0000\u0000"+
		"\u0000~\u0235\u0001\u0000\u0000\u0000\u0080\u0239\u0001\u0000\u0000\u0000"+
		"\u0082\u023e\u0001\u0000\u0000\u0000\u0084\u0240\u0001\u0000\u0000\u0000"+
		"\u0086\u0243\u0001\u0000\u0000\u0000\u0088\u0248\u0001\u0000\u0000\u0000"+
		"\u008a\u024d\u0001\u0000\u0000\u0000\u008c\u0251\u0001\u0000\u0000\u0000"+
		"\u008e\u025c\u0001\u0000\u0000\u0000\u0090\u0265\u0001\u0000\u0000\u0000"+
		"\u0092\u0094\u0003\u0002\u0001\u0000\u0093\u0092\u0001\u0000\u0000\u0000"+
		"\u0094\u0097\u0001\u0000\u0000\u0000\u0095\u0093\u0001\u0000\u0000\u0000"+
		"\u0095\u0096\u0001\u0000\u0000\u0000\u0096\u0099\u0001\u0000\u0000\u0000"+
		"\u0097\u0095\u0001\u0000\u0000\u0000\u0098\u009a\u0003\f\u0006\u0000\u0099"+
		"\u0098\u0001\u0000\u0000\u0000\u0099\u009a\u0001\u0000\u0000\u0000\u009a"+
		"\u009b\u0001\u0000\u0000\u0000\u009b\u009c\u0003b1\u0000\u009c\u009d\u0005"+
		"\r\u0000\u0000\u009d\u009e\u0005\u0001\u0000\u0000\u009e\u009f\u0005\u0000"+
		"\u0000\u0001\u009f\u0001\u0001\u0000\u0000\u0000\u00a0\u00a1\u0005#\u0000"+
		"\u0000\u00a1\u00a2\u0003\u0004\u0002\u0000\u00a2\u00a3\u0005\u0001\u0000"+
		"\u0000\u00a3\u0003\u0001\u0000\u0000\u0000\u00a4\u00a5\u0003\u0006\u0003"+
		"\u0000\u00a5\u00a6\u0005\u0002\u0000\u0000\u00a6\u00a8\u0001\u0000\u0000"+
		"\u0000\u00a7\u00a4\u0001\u0000\u0000\u0000\u00a8\u00ab\u0001\u0000\u0000"+
		"\u0000\u00a9\u00a7\u0001\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000"+
		"\u0000\u00aa\u00ac\u0001\u0000\u0000\u0000\u00ab\u00a9\u0001\u0000\u0000"+
		"\u0000\u00ac\u00ad\u0003\b\u0004\u0000\u00ad\u0005\u0001\u0000\u0000\u0000"+
		"\u00ae\u00af\u00055\u0000\u0000\u00af\u0007\u0001\u0000\u0000\u0000\u00b0"+
		"\u00b1\u00055\u0000\u0000\u00b1\u00b2\u0003\n\u0005\u0000\u00b2\t\u0001"+
		"\u0000\u0000\u0000\u00b3\u00b4\u0007\u0000\u0000\u0000\u00b4\u000b\u0001"+
		"\u0000\u0000\u0000\u00b5\u00b6\u0005\u001c\u0000\u0000\u00b6\u00b7\u0005"+
		"-\u0000\u0000\u00b7\u00b8\u0003\u000e\u0007\u0000\u00b8\r\u0001\u0000"+
		"\u0000\u0000\u00b9\u00bb\u0003\u0010\b\u0000\u00ba\u00b9\u0001\u0000\u0000"+
		"\u0000\u00bb\u00be\u0001\u0000\u0000\u0000\u00bc\u00ba\u0001\u0000\u0000"+
		"\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u000f\u0001\u0000\u0000"+
		"\u0000\u00be\u00bc\u0001\u0000\u0000\u0000\u00bf\u00c3\u0003\u0012\t\u0000"+
		"\u00c0\u00c3\u0003\"\u0011\u0000\u00c1\u00c3\u00036\u001b\u0000\u00c2"+
		"\u00bf\u0001\u0000\u0000\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c2"+
		"\u00c1\u0001\u0000\u0000\u0000\u00c3\u0011\u0001\u0000\u0000\u0000\u00c4"+
		"\u00c5\u0003\u0014\n\u0000\u00c5\u00c6\u0005\u0001\u0000\u0000\u00c6\u00ce"+
		"\u0001\u0000\u0000\u0000\u00c7\u00c8\u0003\u0016\u000b\u0000\u00c8\u00c9"+
		"\u0005\u0001\u0000\u0000\u00c9\u00ce\u0001\u0000\u0000\u0000\u00ca\u00cb"+
		"\u0003\u0018\f\u0000\u00cb\u00cc\u0005\u0001\u0000\u0000\u00cc\u00ce\u0001"+
		"\u0000\u0000\u0000\u00cd\u00c4\u0001\u0000\u0000\u0000\u00cd\u00c7\u0001"+
		"\u0000\u0000\u0000\u00cd\u00ca\u0001\u0000\u0000\u0000\u00ce\u0013\u0001"+
		"\u0000\u0000\u0000\u00cf\u00d0\u0005\u0012\u0000\u0000\u00d0\u00d1\u0005"+
		"5\u0000\u0000\u00d1\u00d2\u0005\u0005\u0000\u0000\u00d2\u00d3\u0003\u001a"+
		"\r\u0000\u00d3\u0015\u0001\u0000\u0000\u0000\u00d4\u00d5\u0005\u0013\u0000"+
		"\u0000\u00d5\u00d6\u00055\u0000\u0000\u00d6\u00d7\u0003<\u001e\u0000\u00d7"+
		"\u00d8\u0005\u0005\u0000\u0000\u00d8\u00d9\u0003\u001a\r\u0000\u00d9\u0017"+
		"\u0001\u0000\u0000\u0000\u00da\u00db\u0005\u0012\u0000\u0000\u00db\u00dc"+
		"\u00055\u0000\u0000\u00dc\u00dd\u0005\u0005\u0000\u0000\u00dd\u00de\u0003"+
		"\u001e\u000f\u0000\u00de\u0019\u0001\u0000\u0000\u0000\u00df\u00e3\u0003"+
		"\u001c\u000e\u0000\u00e0\u00e3\u0003\u001e\u000f\u0000\u00e1\u00e3\u0003"+
		" \u0010\u0000\u00e2\u00df\u0001\u0000\u0000\u0000\u00e2\u00e0\u0001\u0000"+
		"\u0000\u0000\u00e2\u00e1\u0001\u0000\u0000\u0000\u00e3\u001b\u0001\u0000"+
		"\u0000\u0000\u00e4\u00e5\u0007\u0001\u0000\u0000\u00e5\u001d\u0001\u0000"+
		"\u0000\u0000\u00e6\u00e7\u00055\u0000\u0000\u00e7\u001f\u0001\u0000\u0000"+
		"\u0000\u00e8\u00e9\u00055\u0000\u0000\u00e9!\u0001\u0000\u0000\u0000\u00ea"+
		"\u00eb\u0003$\u0012\u0000\u00eb\u00ec\u0005\u0001\u0000\u0000\u00ec\u00f7"+
		"\u0001\u0000\u0000\u0000\u00ed\u00ee\u0003&\u0013\u0000\u00ee\u00ef\u0005"+
		"\u0001\u0000\u0000\u00ef\u00f7\u0001\u0000\u0000\u0000\u00f0\u00f1\u0003"+
		"*\u0015\u0000\u00f1\u00f2\u0005\u0001\u0000\u0000\u00f2\u00f7\u0001\u0000"+
		"\u0000\u0000\u00f3\u00f4\u00034\u001a\u0000\u00f4\u00f5\u0005\u0001\u0000"+
		"\u0000\u00f5\u00f7\u0001\u0000\u0000\u0000\u00f6\u00ea\u0001\u0000\u0000"+
		"\u0000\u00f6\u00ed\u0001\u0000\u0000\u0000\u00f6\u00f0\u0001\u0000\u0000"+
		"\u0000\u00f6\u00f3\u0001\u0000\u0000\u0000\u00f7#\u0001\u0000\u0000\u0000"+
		"\u00f8\u00f9\u0003@ \u0000\u00f9\u00fa\u0003B!\u0000\u00fa\u00fd\u0001"+
		"\u0000\u0000\u0000\u00fb\u00fd\u0003`0\u0000\u00fc\u00f8\u0001\u0000\u0000"+
		"\u0000\u00fc\u00fb\u0001\u0000\u0000\u0000\u00fd%\u0001\u0000\u0000\u0000"+
		"\u00fe\u00ff\u0003@ \u0000\u00ff\u0100\u0003(\u0014\u0000\u0100\u0107"+
		"\u0001\u0000\u0000\u0000\u0101\u0102\u00055\u0000\u0000\u0102\u0103\u0003"+
		"<\u001e\u0000\u0103\u0104\u00050\u0000\u0000\u0104\u0105\u0003B!\u0000"+
		"\u0105\u0107\u0001\u0000\u0000\u0000\u0106\u00fe\u0001\u0000\u0000\u0000"+
		"\u0106\u0101\u0001\u0000\u0000\u0000\u0107\'\u0001\u0000\u0000\u0000\u0108"+
		"\u0109\u0005\u0006\u0000\u0000\u0109\u010e\u0003B!\u0000\u010a\u010b\u0005"+
		"\u0007\u0000\u0000\u010b\u010d\u0003B!\u0000\u010c\u010a\u0001\u0000\u0000"+
		"\u0000\u010d\u0110\u0001\u0000\u0000\u0000\u010e\u010c\u0001\u0000\u0000"+
		"\u0000\u010e\u010f\u0001\u0000\u0000\u0000\u010f\u0111\u0001\u0000\u0000"+
		"\u0000\u0110\u010e\u0001\u0000\u0000\u0000\u0111\u0112\u0005\b\u0000\u0000"+
		"\u0112)\u0001\u0000\u0000\u0000\u0113\u0114\u0003@ \u0000\u0114\u0115"+
		"\u0003\u001e\u000f\u0000\u0115\u011b\u0001\u0000\u0000\u0000\u0116\u0117"+
		"\u0003@ \u0000\u0117\u0118\u0003,\u0016\u0000\u0118\u011b\u0001\u0000"+
		"\u0000\u0000\u0119\u011b\u00032\u0019\u0000\u011a\u0113\u0001\u0000\u0000"+
		"\u0000\u011a\u0116\u0001\u0000\u0000\u0000\u011a\u0119\u0001\u0000\u0000"+
		"\u0000\u011b+\u0001\u0000\u0000\u0000\u011c\u011d\u0005\"\u0000\u0000"+
		"\u011d\u011e\u0003\u001e\u000f\u0000\u011e\u0120\u0005\t\u0000\u0000\u011f"+
		"\u0121\u0003.\u0017\u0000\u0120\u011f\u0001\u0000\u0000\u0000\u0120\u0121"+
		"\u0001\u0000\u0000\u0000\u0121\u0122\u0001\u0000\u0000\u0000\u0122\u0123"+
		"\u0005\n\u0000\u0000\u0123\u0124\u0005\u0005\u0000\u0000\u0124\u0125\u0003"+
		"\u001e\u000f\u0000\u0125-\u0001\u0000\u0000\u0000\u0126\u0129\u0003B!"+
		"\u0000\u0127\u0129\u00030\u0018\u0000\u0128\u0126\u0001\u0000\u0000\u0000"+
		"\u0128\u0127\u0001\u0000\u0000\u0000\u0129\u0131\u0001\u0000\u0000\u0000"+
		"\u012a\u012d\u0005\u0007\u0000\u0000\u012b\u012e\u0003B!\u0000\u012c\u012e"+
		"\u00030\u0018\u0000\u012d\u012b\u0001\u0000\u0000\u0000\u012d\u012c\u0001"+
		"\u0000\u0000\u0000\u012e\u0130\u0001\u0000\u0000\u0000\u012f\u012a\u0001"+
		"\u0000\u0000\u0000\u0130\u0133\u0001\u0000\u0000\u0000\u0131\u012f\u0001"+
		"\u0000\u0000\u0000\u0131\u0132\u0001\u0000\u0000\u0000\u0132/\u0001\u0000"+
		"\u0000\u0000\u0133\u0131\u0001\u0000\u0000\u0000\u0134\u0135\u0005\"\u0000"+
		"\u0000\u0135\u0136\u0003\u001e\u000f\u0000\u0136\u0138\u0005\t\u0000\u0000"+
		"\u0137\u0139\u0003.\u0017\u0000\u0138\u0137\u0001\u0000\u0000\u0000\u0138"+
		"\u0139\u0001\u0000\u0000\u0000\u0139\u013a\u0001\u0000\u0000\u0000\u013a"+
		"\u013b\u0005\n\u0000\u0000\u013b1\u0001\u0000\u0000\u0000\u013c\u013d"+
		"\u0003\\.\u0000\u013d\u013e\u00050\u0000\u0000\u013e\u013f\u0003B!\u0000"+
		"\u013f3\u0001\u0000\u0000\u0000\u0140\u0141\u0005\u0012\u0000\u0000\u0141"+
		"\u0142\u00055\u0000\u0000\u0142\u0143\u0005\u0005\u0000\u0000\u0143\u0144"+
		"\u0003 \u0010\u0000\u0144\u0145\u0003(\u0014\u0000\u01455\u0001\u0000"+
		"\u0000\u0000\u0146\u0147\u00038\u001c\u0000\u0147\u0148\u0005\u0001\u0000"+
		"\u0000\u0148\u0150\u0001\u0000\u0000\u0000\u0149\u014a\u0003:\u001d\u0000"+
		"\u014a\u014b\u0005\u0001\u0000\u0000\u014b\u0150\u0001\u0000\u0000\u0000"+
		"\u014c\u014d\u0003>\u001f\u0000\u014d\u014e\u0005\u0001\u0000\u0000\u014e"+
		"\u0150\u0001\u0000\u0000\u0000\u014f\u0146\u0001\u0000\u0000\u0000\u014f"+
		"\u0149\u0001\u0000\u0000\u0000\u014f\u014c\u0001\u0000\u0000\u0000\u0150"+
		"7\u0001\u0000\u0000\u0000\u0151\u0152\u0005\u0012\u0000\u0000\u0152\u0153"+
		"\u00055\u0000\u0000\u0153\u0154\u0005\u0005\u0000\u0000\u0154\u0155\u0003"+
		"\u001c\u000e\u0000\u0155\u0156\u0003B!\u0000\u01569\u0001\u0000\u0000"+
		"\u0000\u0157\u0158\u0005\u0013\u0000\u0000\u0158\u0159\u00055\u0000\u0000"+
		"\u0159\u015a\u0003<\u001e\u0000\u015a\u015b\u0005\u0005\u0000\u0000\u015b"+
		"\u015c\u0003\u001a\r\u0000\u015c\u015d\u0003(\u0014\u0000\u015d;\u0001"+
		"\u0000\u0000\u0000\u015e\u015f\u0005\u000b\u0000\u0000\u015f\u0160\u0003"+
		"B!\u0000\u0160\u0167\u0005\f\u0000\u0000\u0161\u0162\u0005\u000b\u0000"+
		"\u0000\u0162\u0163\u0003B!\u0000\u0163\u0164\u0005\f\u0000\u0000\u0164"+
		"\u0166\u0001\u0000\u0000\u0000\u0165\u0161\u0001\u0000\u0000\u0000\u0166"+
		"\u0169\u0001\u0000\u0000\u0000\u0167\u0165\u0001\u0000\u0000\u0000\u0167"+
		"\u0168\u0001\u0000\u0000\u0000\u0168=\u0001\u0000\u0000\u0000\u0169\u0167"+
		"\u0001\u0000\u0000\u0000\u016a\u016b\u0005\u0012\u0000\u0000\u016b\u016c"+
		"\u00055\u0000\u0000\u016c\u016d\u0005\u0005\u0000\u0000\u016d\u016e\u0003"+
		",\u0016\u0000\u016e?\u0001\u0000\u0000\u0000\u016f\u0170\u00055\u0000"+
		"\u0000\u0170\u0171\u00050\u0000\u0000\u0171A\u0001\u0000\u0000\u0000\u0172"+
		"\u0173\u0003D\"\u0000\u0173C\u0001\u0000\u0000\u0000\u0174\u0175\u0006"+
		"\"\uffff\uffff\u0000\u0175\u0176\u0003F#\u0000\u0176\u017f\u0001\u0000"+
		"\u0000\u0000\u0177\u0178\n\u0003\u0000\u0000\u0178\u0179\u00051\u0000"+
		"\u0000\u0179\u017e\u0003D\"\u0004\u017a\u017b\n\u0002\u0000\u0000\u017b"+
		"\u017c\u00052\u0000\u0000\u017c\u017e\u0003D\"\u0003\u017d\u0177\u0001"+
		"\u0000\u0000\u0000\u017d\u017a\u0001\u0000\u0000\u0000\u017e\u0181\u0001"+
		"\u0000\u0000\u0000\u017f\u017d\u0001\u0000\u0000\u0000\u017f\u0180\u0001"+
		"\u0000\u0000\u0000\u0180E\u0001\u0000\u0000\u0000\u0181\u017f\u0001\u0000"+
		"\u0000\u0000\u0182\u0183\u0006#\uffff\uffff\u0000\u0183\u0184\u0003H$"+
		"\u0000\u0184\u0199\u0001\u0000\u0000\u0000\u0185\u0186\n\u0007\u0000\u0000"+
		"\u0186\u0187\u0005*\u0000\u0000\u0187\u0198\u0003H$\u0000\u0188\u0189"+
		"\n\u0006\u0000\u0000\u0189\u018a\u0005+\u0000\u0000\u018a\u0198\u0003"+
		"H$\u0000\u018b\u018c\n\u0005\u0000\u0000\u018c\u018d\u0005-\u0000\u0000"+
		"\u018d\u0198\u0003H$\u0000\u018e\u018f\n\u0004\u0000\u0000\u018f\u0190"+
		"\u0005,\u0000\u0000\u0190\u0198\u0003H$\u0000\u0191\u0192\n\u0003\u0000"+
		"\u0000\u0192\u0193\u0005.\u0000\u0000\u0193\u0198\u0003H$\u0000\u0194"+
		"\u0195\n\u0002\u0000\u0000\u0195\u0196\u0005/\u0000\u0000\u0196\u0198"+
		"\u0003H$\u0000\u0197\u0185\u0001\u0000\u0000\u0000\u0197\u0188\u0001\u0000"+
		"\u0000\u0000\u0197\u018b\u0001\u0000\u0000\u0000\u0197\u018e\u0001\u0000"+
		"\u0000\u0000\u0197\u0191\u0001\u0000\u0000\u0000\u0197\u0194\u0001\u0000"+
		"\u0000\u0000\u0198\u019b\u0001\u0000\u0000\u0000\u0199\u0197\u0001\u0000"+
		"\u0000\u0000\u0199\u019a\u0001\u0000\u0000\u0000\u019aG\u0001\u0000\u0000"+
		"\u0000\u019b\u0199\u0001\u0000\u0000\u0000\u019c\u019d\u0006$\uffff\uffff"+
		"\u0000\u019d\u019e\u0003J%\u0000\u019e\u01a4\u0001\u0000\u0000\u0000\u019f"+
		"\u01a0\n\u0002\u0000\u0000\u01a0\u01a1\u0007\u0002\u0000\u0000\u01a1\u01a3"+
		"\u0003J%\u0000\u01a2\u019f\u0001\u0000\u0000\u0000\u01a3\u01a6\u0001\u0000"+
		"\u0000\u0000\u01a4\u01a2\u0001\u0000\u0000\u0000\u01a4\u01a5\u0001\u0000"+
		"\u0000\u0000\u01a5I\u0001\u0000\u0000\u0000\u01a6\u01a4\u0001\u0000\u0000"+
		"\u0000\u01a7\u01a8\u0006%\uffff\uffff\u0000\u01a8\u01a9\u0003L&\u0000"+
		"\u01a9\u01af\u0001\u0000\u0000\u0000\u01aa\u01ab\n\u0002\u0000\u0000\u01ab"+
		"\u01ac\u0007\u0003\u0000\u0000\u01ac\u01ae\u0003L&\u0000\u01ad\u01aa\u0001"+
		"\u0000\u0000\u0000\u01ae\u01b1\u0001\u0000\u0000\u0000\u01af\u01ad\u0001"+
		"\u0000\u0000\u0000\u01af\u01b0\u0001\u0000\u0000\u0000\u01b0K\u0001\u0000"+
		"\u0000\u0000\u01b1\u01af\u0001\u0000\u0000\u0000\u01b2\u01b3\u0005\u001e"+
		"\u0000\u0000\u01b3\u01bc\u0003L&\u0000\u01b4\u01b5\u0005%\u0000\u0000"+
		"\u01b5\u01bc\u0003L&\u0000\u01b6\u01b7\u0005\t\u0000\u0000\u01b7\u01b8"+
		"\u0003B!\u0000\u01b8\u01b9\u0005\n\u0000\u0000\u01b9\u01bc\u0001\u0000"+
		"\u0000\u0000\u01ba\u01bc\u0003N\'\u0000\u01bb\u01b2\u0001\u0000\u0000"+
		"\u0000\u01bb\u01b4\u0001\u0000\u0000\u0000\u01bb\u01b6\u0001\u0000\u0000"+
		"\u0000\u01bb\u01ba\u0001\u0000\u0000\u0000\u01bcM\u0001\u0000\u0000\u0000"+
		"\u01bd\u01c0\u0003P(\u0000\u01be\u01c0\u0003R)\u0000\u01bf\u01bd\u0001"+
		"\u0000\u0000\u0000\u01bf\u01be\u0001\u0000\u0000\u0000\u01c0O\u0001\u0000"+
		"\u0000\u0000\u01c1\u01c2\u0007\u0004\u0000\u0000\u01c2Q\u0001\u0000\u0000"+
		"\u0000\u01c3\u01c9\u0003T*\u0000\u01c4\u01c9\u0003V+\u0000\u01c5\u01c9"+
		"\u0003X,\u0000\u01c6\u01c9\u0003Z-\u0000\u01c7\u01c9\u0003\\.\u0000\u01c8"+
		"\u01c3\u0001\u0000\u0000\u0000\u01c8\u01c4\u0001\u0000\u0000\u0000\u01c8"+
		"\u01c5\u0001\u0000\u0000\u0000\u01c8\u01c6\u0001\u0000\u0000\u0000\u01c8"+
		"\u01c7\u0001\u0000\u0000\u0000\u01c9S\u0001\u0000\u0000\u0000\u01ca\u01cb"+
		"\u00055\u0000\u0000\u01cbU\u0001\u0000\u0000\u0000\u01cc\u01cd\u00055"+
		"\u0000\u0000\u01cd\u01ce\u0005\u000b\u0000\u0000\u01ce\u01cf\u0003B!\u0000"+
		"\u01cf\u01d0\u0005\f\u0000\u0000\u01d0W\u0001\u0000\u0000\u0000\u01d1"+
		"\u01d2\u0003(\u0014\u0000\u01d2Y\u0001\u0000\u0000\u0000\u01d3\u01d4\u0003"+
		",\u0016\u0000\u01d4[\u0001\u0000\u0000\u0000\u01d5\u01d7\u00055\u0000"+
		"\u0000\u01d6\u01d8\u0003^/\u0000\u01d7\u01d6\u0001\u0000\u0000\u0000\u01d8"+
		"\u01d9\u0001\u0000\u0000\u0000\u01d9\u01d7\u0001\u0000\u0000\u0000\u01d9"+
		"\u01da\u0001\u0000\u0000\u0000\u01da]\u0001\u0000\u0000\u0000\u01db\u01dc"+
		"\u0005\u0002\u0000\u0000\u01dc\u01e6\u00055\u0000\u0000\u01dd\u01de\u0005"+
		"\u0002\u0000\u0000\u01de\u01df\u00055\u0000\u0000\u01df\u01e1\u0005\t"+
		"\u0000\u0000\u01e0\u01e2\u0003.\u0017\u0000\u01e1\u01e0\u0001\u0000\u0000"+
		"\u0000\u01e1\u01e2\u0001\u0000\u0000\u0000\u01e2\u01e3\u0001\u0000\u0000"+
		"\u0000\u01e3\u01e6\u0005\n\u0000\u0000\u01e4\u01e6\u0003<\u001e\u0000"+
		"\u01e5\u01db\u0001\u0000\u0000\u0000\u01e5\u01dd\u0001\u0000\u0000\u0000"+
		"\u01e5\u01e4\u0001\u0000\u0000\u0000\u01e6_\u0001\u0000\u0000\u0000\u01e7"+
		"\u01e8\u00055\u0000\u0000\u01e8\u01ec\u00053\u0000\u0000\u01e9\u01ea\u0005"+
		"5\u0000\u0000\u01ea\u01ec\u00054\u0000\u0000\u01eb\u01e7\u0001\u0000\u0000"+
		"\u0000\u01eb\u01e9\u0001\u0000\u0000\u0000\u01eca\u0001\u0000\u0000\u0000"+
		"\u01ed\u01ee\u0005\u001d\u0000\u0000\u01ee\u01ef\u0005-\u0000\u0000\u01ef"+
		"\u01f0\u0003d2\u0000\u01f0c\u0001\u0000\u0000\u0000\u01f1\u01f3\u0003"+
		"f3\u0000\u01f2\u01f1\u0001\u0000\u0000\u0000\u01f3\u01f6\u0001\u0000\u0000"+
		"\u0000\u01f4\u01f2\u0001\u0000\u0000\u0000\u01f4\u01f5\u0001\u0000\u0000"+
		"\u0000\u01f5e\u0001\u0000\u0000\u0000\u01f6\u01f4\u0001\u0000\u0000\u0000"+
		"\u01f7\u01fa\u0003h4\u0000\u01f8\u01fa\u0003r9\u0000\u01f9\u01f7\u0001"+
		"\u0000\u0000\u0000\u01f9\u01f8\u0001\u0000\u0000\u0000\u01fag\u0001\u0000"+
		"\u0000\u0000\u01fb\u01fc\u0003j5\u0000\u01fc\u01fd\u0005\u0001\u0000\u0000"+
		"\u01fd\u0202\u0001\u0000\u0000\u0000\u01fe\u01ff\u0003p8\u0000\u01ff\u0200"+
		"\u0005\u0001\u0000\u0000\u0200\u0202\u0001\u0000\u0000\u0000\u0201\u01fb"+
		"\u0001\u0000\u0000\u0000\u0201\u01fe\u0001\u0000\u0000\u0000\u0202i\u0001"+
		"\u0000\u0000\u0000\u0203\u0206\u0003l6\u0000\u0204\u0206\u0003n7\u0000"+
		"\u0205\u0203\u0001\u0000\u0000\u0000\u0205\u0204\u0001\u0000\u0000\u0000"+
		"\u0206k\u0001\u0000\u0000\u0000\u0207\u0208\u0005(\u0000\u0000\u0208m"+
		"\u0001\u0000\u0000\u0000\u0209\u020a\u00055\u0000\u0000\u020a\u020b\u0005"+
		"(\u0000\u0000\u020bo\u0001\u0000\u0000\u0000\u020c\u0210\u0005)\u0000"+
		"\u0000\u020d\u0211\u00059\u0000\u0000\u020e\u0211\u00055\u0000\u0000\u020f"+
		"\u0211\u0003\u0090H\u0000\u0210\u020d\u0001\u0000\u0000\u0000\u0210\u020e"+
		"\u0001\u0000\u0000\u0000\u0210\u020f\u0001\u0000\u0000\u0000\u0211\u0213"+
		"\u0001\u0000\u0000\u0000\u0212\u020c\u0001\u0000\u0000\u0000\u0213\u0214"+
		"\u0001\u0000\u0000\u0000\u0214\u0212\u0001\u0000\u0000\u0000\u0214\u0215"+
		"\u0001\u0000\u0000\u0000\u0215q\u0001\u0000\u0000\u0000\u0216\u021b\u0003"+
		"t:\u0000\u0217\u021b\u0003\u0080@\u0000\u0218\u021b\u0003\u0082A\u0000"+
		"\u0219\u021b\u0003\u008eG\u0000\u021a\u0216\u0001\u0000\u0000\u0000\u021a"+
		"\u0217\u0001\u0000\u0000\u0000\u021a\u0218\u0001\u0000\u0000\u0000\u021a"+
		"\u0219\u0001\u0000\u0000\u0000\u021bs\u0001\u0000\u0000\u0000\u021c\u0220"+
		"\u0003v;\u0000\u021d\u021f\u0003z=\u0000\u021e\u021d\u0001\u0000\u0000"+
		"\u0000\u021f\u0222\u0001\u0000\u0000\u0000\u0220\u021e\u0001\u0000\u0000"+
		"\u0000\u0220\u0221\u0001\u0000\u0000\u0000\u0221\u0224\u0001\u0000\u0000"+
		"\u0000\u0222\u0220\u0001\u0000\u0000\u0000\u0223\u0225\u0003|>\u0000\u0224"+
		"\u0223\u0001\u0000\u0000\u0000\u0224\u0225\u0001\u0000\u0000\u0000\u0225"+
		"u\u0001\u0000\u0000\u0000\u0226\u0227\u0005\u0016\u0000\u0000\u0227\u0228"+
		"\u0003x<\u0000\u0228\u0229\u0003~?\u0000\u0229w\u0001\u0000\u0000\u0000"+
		"\u022a\u022b\u0005\t\u0000\u0000\u022b\u022c\u0003B!\u0000\u022c\u022d"+
		"\u0005\n\u0000\u0000\u022dy\u0001\u0000\u0000\u0000\u022e\u022f\u0005"+
		"\u0018\u0000\u0000\u022f\u0230\u0003x<\u0000\u0230\u0231\u0003~?\u0000"+
		"\u0231{\u0001\u0000\u0000\u0000\u0232\u0233\u0005\u0018\u0000\u0000\u0233"+
		"\u0234\u0003~?\u0000\u0234}\u0001\u0000\u0000\u0000\u0235\u0236\u0005"+
		"\u0006\u0000\u0000\u0236\u0237\u0003d2\u0000\u0237\u0238\u0005\b\u0000"+
		"\u0000\u0238\u007f\u0001\u0000\u0000\u0000\u0239\u023a\u0003\"\u0011\u0000"+
		"\u023a\u0081\u0001\u0000\u0000\u0000\u023b\u023f\u0003\u0084B\u0000\u023c"+
		"\u023f\u0003\u0088D\u0000\u023d\u023f\u0003\u008aE\u0000\u023e\u023b\u0001"+
		"\u0000\u0000\u0000\u023e\u023c\u0001\u0000\u0000\u0000\u023e\u023d\u0001"+
		"\u0000\u0000\u0000\u023f\u0083\u0001\u0000\u0000\u0000\u0240\u0241\u0003"+
		"\u0086C\u0000\u0241\u0242\u0003~?\u0000\u0242\u0085\u0001\u0000\u0000"+
		"\u0000\u0243\u0244\u0005\u0019\u0000\u0000\u0244\u0245\u0005\t\u0000\u0000"+
		"\u0245\u0246\u0003B!\u0000\u0246\u0247\u0005\n\u0000\u0000\u0247\u0087"+
		"\u0001\u0000\u0000\u0000\u0248\u0249\u0005\u001a\u0000\u0000\u0249\u024a"+
		"\u0003~?\u0000\u024a\u024b\u0003\u0086C\u0000\u024b\u024c\u0005\u0001"+
		"\u0000\u0000\u024c\u0089\u0001\u0000\u0000\u0000\u024d\u024e\u0005\u001b"+
		"\u0000\u0000\u024e\u024f\u0003\u008cF\u0000\u024f\u0250\u0003~?\u0000"+
		"\u0250\u008b\u0001\u0000\u0000\u0000\u0251\u0254\u0005\t\u0000\u0000\u0252"+
		"\u0255\u0003$\u0012\u0000\u0253\u0255\u00038\u001c\u0000\u0254\u0252\u0001"+
		"\u0000\u0000\u0000\u0254\u0253\u0001\u0000\u0000\u0000\u0255\u0256\u0001"+
		"\u0000\u0000\u0000\u0256\u0257\u0005\u0001\u0000\u0000\u0257\u0258\u0003"+
		"B!\u0000\u0258\u0259\u0005\u0001\u0000\u0000\u0259\u025a\u0003`0\u0000"+
		"\u025a\u025b\u0005\n\u0000\u0000\u025b\u008d\u0001\u0000\u0000\u0000\u025c"+
		"\u025d\u0003\u0090H\u0000\u025d\u025e\u0005\u0001\u0000\u0000\u025e\u008f"+
		"\u0001\u0000\u0000\u0000\u025f\u0266\u0003\\.\u0000\u0260\u0261\u0005"+
		"5\u0000\u0000\u0261\u0262\u0005\t\u0000\u0000\u0262\u0263\u0003.\u0017"+
		"\u0000\u0263\u0264\u0005\n\u0000\u0000\u0264\u0266\u0001\u0000\u0000\u0000"+
		"\u0265\u025f\u0001\u0000\u0000\u0000\u0265\u0260\u0001\u0000\u0000\u0000"+
		"\u0266\u0091\u0001\u0000\u0000\u0000,\u0095\u0099\u00a9\u00bc\u00c2\u00cd"+
		"\u00e2\u00f6\u00fc\u0106\u010e\u011a\u0120\u0128\u012d\u0131\u0138\u014f"+
		"\u0167\u017d\u017f\u0197\u0199\u01a4\u01af\u01bb\u01bf\u01c8\u01d9\u01e1"+
		"\u01e5\u01eb\u01f4\u01f9\u0201\u0205\u0210\u0214\u021a\u0220\u0224\u023e"+
		"\u0254\u0265";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}