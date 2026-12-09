package com.mycompany.proyecto_1_olc2_ev_2026.configuracion;

import com.mycompany.y.yLexer;
import com.mycompany.y.yParser;
import org.antlr.v4.runtime.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IndentationTokenSource {

    // Ancho de indentacion: cuatro espacios
    private static final int ANCHO_INDENTACION = 4;

    public static CommonTokenStream procesar(Lexer lexer) {

        // Obtener todos los tokens originales del lexer
        List<? extends Token> tokensOriginales = lexer.getAllTokens();

        List<Token> tokensProcesados = new ArrayList<>();

        // Pila de niveles de indentación
        Stack<Integer> nivelesIndentacion = new Stack<>();
        nivelesIndentacion.push(0);

        boolean inicioLinea = true;

        for (Token token : tokensOriginales) {
            int tipo = token.getType();

            // Conservar los saltos de línea
            if (tipo == yLexer.SALTO_LINEA) {
                tokensProcesados.add(token);
                inicioLinea = true;
                continue;
            }

            // Procesar indentación únicamente al inicio de línea
            if (inicioLinea) {
                int columna = token.getCharPositionInLine();

                // Validar que la indentacion sea múltiplo de cuatro
                if (columna % ANCHO_INDENTACION != 0) {
                    throw new RuntimeException("Error de indentación en la línea " + token.getLine() + ": se esperaban múltiplos de cuatro espacios.");
                }

                int nivelActual = nivelesIndentacion.peek();

                // Aumento la indentacion
                if (columna > nivelActual) {
                    nivelesIndentacion.push(columna);
                    tokensProcesados.add(crearTokenVirtual(yParser.INDENT, token));
                }

                // Disminuyó la indentación
                else if (columna < nivelActual) {
                    while (!nivelesIndentacion.isEmpty() && columna < nivelesIndentacion.peek()) {
                        nivelesIndentacion.pop();
                        tokensProcesados.add(crearTokenVirtual(yParser.DEDENT, token));
                    }

                    // Validar que el nuevo nivel exista en la pila
                    if (nivelesIndentacion.peek() != columna) {
                        throw new RuntimeException("Error de indentación inconsistente en la línea " + token.getLine());
                    }
                }
                inicioLinea = false;
            }
            tokensProcesados.add(token);
        }

        // Cerrar todos los bloques pendientes al llegar al final
        Token ultimoToken = tokensOriginales.isEmpty()
                ? null
                : tokensOriginales.get(tokensOriginales.size() - 1);

        while (nivelesIndentacion.size() > 1) {
            nivelesIndentacion.pop();
            tokensProcesados.add(crearTokenVirtual(yParser.DEDENT, ultimoToken));
        }

        // Agregar EOF al final
        CommonToken eof = new CommonToken(Token.EOF, "<EOF>");

        if (ultimoToken != null) {
            eof.setLine(ultimoToken.getLine());
            eof.setCharPositionInLine(ultimoToken.getCharPositionInLine());
        }

        tokensProcesados.add(eof);

        return new CommonTokenStream(new ListTokenSource(tokensProcesados));
    }

    private static CommonToken crearTokenVirtual(int tipo, Token referencia) {
        CommonToken token = new CommonToken(tipo, tipo == yParser.INDENT ? "<INDENT>" : "<DEDENT>");
        if (referencia != null) {
            token.setLine(referencia.getLine());
            token.setCharPositionInLine(referencia.getCharPositionInLine());
        }
        return token;
    }
}
