/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide.editorCodigo;

import java.awt.Color;
import java.util.List;
import java.util.function.Function;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.Vocabulary;

/**
 *
 * @author brandon
 */
public class ResaltadorCodigo {

    private final Function<CharStream, ? extends Lexer> fabricaLexer;

    private final SimpleAttributeSet estiloNormal;
    private final SimpleAttributeSet estiloReservada;
    private final SimpleAttributeSet estiloOperador;
    private final SimpleAttributeSet estiloNumero;
    private final SimpleAttributeSet estiloTexto;
    private final SimpleAttributeSet estiloIdentificador;

    public ResaltadorCodigo() {
        this(null);
    }

    public ResaltadorCodigo(Function<CharStream, ? extends Lexer> fabricaLexer) {
        this.fabricaLexer = fabricaLexer;

        this.estiloNormal = crearEstilo(new Color(35, 38, 42), false, false);
        this.estiloReservada = crearEstilo(new Color(0, 102, 204), true, false);
        this.estiloOperador = crearEstilo(new Color(142, 36, 170), true, false);
        this.estiloNumero = crearEstilo(new Color(180, 90, 0), false, false);
        this.estiloTexto = crearEstilo(new Color(46, 125, 50), false, false);
        this.estiloIdentificador = crearEstilo(new Color(35, 38, 42), false, false);
    }

    private SimpleAttributeSet crearEstilo(Color color, boolean negrita, boolean cursiva) {
        SimpleAttributeSet attrs = new SimpleAttributeSet();
        StyleConstants.setForeground(attrs, color);
        StyleConstants.setBold(attrs, negrita);
        StyleConstants.setItalic(attrs, cursiva);
        return attrs;
    }

    public void aplicarColores(StyledDocument doc, String codigo) {
        if (doc == null || codigo == null) {
            return;
        }

        int longitudDoc = doc.getLength();
        if (longitudDoc <= 0 || codigo.isEmpty()) {
            return;
        }

        // 1. Limpiar estilo previo en todo el documento
        doc.setCharacterAttributes(0, longitudDoc, estiloNormal, true);

        // 2. Pintar tokens generados por el Lexer de ANTLR4
        if (fabricaLexer != null) {
            CharStream input = CharStreams.fromString(codigo);
            Lexer lexer = fabricaLexer.apply(input);
            lexer.removeErrorListeners();

            List<? extends Token> tokens = lexer.getAllTokens();
            Vocabulary vocabulario = lexer.getVocabulary();

            for (Token token : tokens) {
                if (token.getType() == Token.EOF) {
                    continue;
                }

                int inicio = token.getStartIndex();
                int fin = token.getStopIndex();
                if (inicio < 0 || fin < inicio || inicio >= longitudDoc) {
                    continue;
                }

                // En ANTLR4 stopIndex es inclusivo -> longitud = fin - inicio + 1
                int longitud = Math.min(fin - inicio + 1, longitudDoc - inicio);
                String nombreToken = vocabulario.getSymbolicName(token.getType());

                SimpleAttributeSet estilo = obtenerEstiloToken(nombreToken);
                doc.setCharacterAttributes(inicio, longitud, estilo, true);
            }
        }

        // 3. Pintado manual adicional (comentarios, rangos fijos o casos puntuales)
        colorearManual(doc, codigo, longitudDoc);
    }

    private SimpleAttributeSet obtenerEstiloToken(String nombreToken) {
        if (nombreToken == null) {
            return estiloNormal;
        }

        return switch (nombreToken) {
            case "FINIS_PRINCIPAL", "NUMERUS", "TEXTUM", "DECIMALIS", "LITTERA", "ESTO", "SERIES", "VERUM", "FALSUS", "SI", "FINIS", "ALITER", "DUM", "FACERE", "PER", "VARIABILES", "MAIOR", "NEGACION", "BOOL", "PERGE", "INTERRUMPE", "NOVUS", "IMPORT" ->
                estiloReservada;

            case "SUMA", "RESTA", "MULTIPLICACION", "DIVISION", "LEER_TEXTO", "IMPRIMIR_TEXTO", "IGUALDAD", "DESIGUALDAD", "MENOR_QUE", "MAYOR_QUE", "MAYOR_IGUAL_QUE", "MENOR_IGUAL_QUE", "ASIGNACION", "AND", "OR", "SUMA_ABREVIADA", "RESTA_ABREVIADA" ->
                estiloOperador;

            case "DECIMAL", "ENTERO" ->
                estiloNumero;

            case "CADENA", "CARACTER" ->
                estiloTexto;

            case "ID" ->
                estiloIdentificador;

            default ->
                estiloNormal;
        };
    }

    protected void colorearManual(StyledDocument doc, String codigo, int longitudDoc) {
        // Aquí puedes pintar rangos manualmente cuando lo necesites:
        // pintarRangoManual(doc, inicio, fin, longitudDoc, new Color(128, 134, 139), false, true);
    }

    public void pintarRangoManual(StyledDocument doc, int inicio, int fin, int longitudDoc,
            Color color, boolean negrita, boolean cursiva) {
        if (doc == null || inicio < 0 || fin <= inicio || inicio >= longitudDoc) {
            return;
        }
        int longitud = Math.min(fin - inicio, longitudDoc - inicio);
        doc.setCharacterAttributes(inicio, longitud, crearEstilo(color, negrita, cursiva), true);
    }

}
