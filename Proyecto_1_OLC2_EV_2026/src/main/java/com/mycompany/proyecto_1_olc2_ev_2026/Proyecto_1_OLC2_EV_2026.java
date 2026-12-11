/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.proyecto_1_olc2_ev_2026;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTBuilder;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.Programa;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.vista.ASTGraphviz;
import com.mycompany.proyecto_1_olc2_ev_2026.configuracion.IndentationTokenSource;
import com.mycompany.y.yLexer;
import com.mycompany.y.yParser;
import java.io.IOException;
import org.antlr.v4.gui.Trees;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.tree.ParseTree;

import java.nio.file.Path;

/**
 *
 * @author brandon
 */
public class Proyecto_1_OLC2_EV_2026 {

    public static void main(String[] args) {
        // 1. Obtener la ruta del archivo que se analizará.
        String prueba = """
%estructuras
estructura Persona:
    entero edad
    cadena nombre
    flotante promedio

%funciones
definir procesar() -> entero:
    elegir(opcion):
        caso 1:
            // Código para la opción 1
            x = 10
            romper​
        siempre:​
            // Código por defecto
            x = 30​
            romper

    retornar 0
""";

        System.out.println("Cadena: " + prueba);
        // 2. Leer el archivo fuente.
        CharStream input = CharStreams.fromString(prueba);

        // Crear el lexer.
        yLexer lexer = new yLexer(input);

        // Procesar los tokens para generar INDENT y DEDENT.
        CommonTokenStream tokens = IndentationTokenSource.procesar(lexer);

        // Cargar todos los tokens.
        tokens.fill();

        // Mostrar los tokens generados.
        System.out.println("========== TOKENS ==========");

        for (Token token : tokens.getTokens()) {
            String nombreToken
                    = token.getType() == Token.EOF
                    ? "EOF"
                    : lexer.getVocabulary()
                            .getSymbolicName(token.getType());

            System.out.println(nombreToken + " -> " + token.getText());
        }

        // Regresar al inicio del flujo de tokens.
        tokens.seek(0);

        // 6. Crear el parser.
        yParser parser = new yParser(tokens);
        // Mostrar errores sintácticos.
        parser.removeErrorListeners();
        parser.addErrorListener(ConsoleErrorListener.INSTANCE);

        // 7. Ejecutar la regla inicial.
        ParseTree arbol = parser.programa();

        System.out.println("Errores sintácticos: " + parser.getNumberOfSyntaxErrors());

        if (parser.getNumberOfSyntaxErrors() > 0) {
            System.out.println("No se puede construir el AST: existen errores sintácticos.");
            return;
        }

        ASTBuilder builder = new ASTBuilder();

        Programa raiz = (Programa) builder.visit(arbol);

        if (raiz == null) {

            System.out.println("Error: no se pudo construir la raíz del AST");

        } else {

            System.out.println("AST construido correctamente");
            System.out.println("Estructuras: " + raiz.getEstructuras().size());
            System.out.println("Funciones: " + raiz.getFunciones().size());

            System.out.println("------------------------------------");

            ASTGraphviz imagenAST = new ASTGraphviz();

            try {

                imagenAST.guardarDot(
                        raiz,
                        Path.of("arbol_ast.dot")
                );

                System.out.println("Archivo arbol_ast.dot generado correctamente.");

            } catch (IOException e) {

                System.err.println("Error al generar el archivo DOT: " + e.getMessage());

            }
        }

        System.out.println("\n========== ARBOL SINTACTICO ==========");
        System.out.println(arbol.toStringTree(parser));

        // 9. Mostrar el árbol gráficamente.
        Trees.inspect(arbol, parser);
    }
}
