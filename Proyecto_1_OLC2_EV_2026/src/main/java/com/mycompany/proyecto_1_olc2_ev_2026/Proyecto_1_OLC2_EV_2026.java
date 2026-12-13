/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.proyecto_1_olc2_ev_2026;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.ASTBuilderY;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Programa;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.vista.ASTGraphviz;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.ASTBuilderZetariano;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.configuracion.IndentationTokenSource;
import com.mycompany.y.yLexer;
import com.mycompany.y.yParser;
import com.mycompany.zetariano.ZetarianoLexer;
import com.mycompany.zetariano.ZetarianoParser;
import java.io.IOException;
import java.nio.file.Files;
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
        String codigo = """
package animales;
    
    public class Perro {
    
        public void probar() {
    
            int edad;
            int resultado = 10;
    
            resultado = 20;
            resultado += 5;
            resultado -= 2;
            resultado *= 3;
    
            resultado++;
            resultado--;
    
            int[] numeros;
            numeros = {10, 20, 30};
            numeros = new int[10];
            numeros[2] = 50;
    
            Persona persona;
            persona = new Persona();
        }
    }
""";

        System.out.println("Cadena: " + codigo);
        // 2. Leer el archivo fuente.
        CharStream input = CharStreams.fromString(codigo);

        /*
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

        ASTBuilderY builder = new ASTBuilderY();

        Programa raizY = (Programa) builderY.visit(arbolY);

        guardarArbol(graphviz, raizY, "arbol_y.dot");
         */
        ZetarianoLexer lexer = new ZetarianoLexer(input);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        ZetarianoParser parser = new ZetarianoParser(tokens);

        // Ejecutar análisis sintáctico
        ZetarianoParser.ProgramaContext arbol = parser.programa();

        // Verificar errores sintácticos
        if (parser.getNumberOfSyntaxErrors() > 0) {
            System.out.println("Existen errores sintácticos.");
            return;
        }

        // Construir AST
        ASTBuilderZetariano builder = new ASTBuilderZetariano();

        ProgramaZ programa = (ProgramaZ) builder.visit(arbol);

        if (programa == null) {

            System.out.println("Error: no se pudo construir la raíz del AST.");

        } else {

            System.out.println("AST de Zetariano construido correctamente.");

            ASTGraphviz graphviz = new ASTGraphviz();

            guardarArbol(graphviz, programa, "arbol_zetariano.dot");
        }

        System.out.println("\n========== ARBOL SINTACTICO ==========");
        //System.out.println(arbol.toStringTree(parser));

        Trees.inspect(arbol, parser);
    }

    private static void guardarArbol(ASTGraphviz graphviz, ASTNodo raiz, String nombreArchivo) {

        if (raiz == null) {
            System.out.println("No se puede generar " + nombreArchivo + ": la raíz del AST es nula.");
            return;
        }

        try {
            Path directorio = Path.of("arboles_ast");

            Files.createDirectories(directorio);

            Path ruta = directorio.resolve(nombreArchivo);

            graphviz.guardarDot(raiz, ruta);

            System.out.println("Archivo " + ruta + " generado correctamente.");

        } catch (IOException e) {
            System.err.println("Error al generar " + nombreArchivo + ": " + e.getMessage());
        }
    }

    private static Path resolverRutaImportacion(Path archivoPrincipal, String rutaImportada) {

        int ultimaExtension = rutaImportada.lastIndexOf('.');

        String directoriosYArchivo = rutaImportada.substring(0, ultimaExtension);

        String extension = rutaImportada.substring(ultimaExtension);

        String rutaSistema = directoriosYArchivo.replace(".", java.io.File.separator) + extension;

        return archivoPrincipal.getParent().resolve(rutaSistema).normalize();
    }

    private static void analizarImportacion(Path ruta) throws IOException {

        if (!Files.exists(ruta)) {
            System.err.println("No se encontró el archivo importado: " + ruta);
            return;
        }

        String nombre = ruta.getFileName().toString();

        if (nombre.endsWith(".z")) {

            System.out.println("Analizando archivo Zetariano: " + ruta);

            // Lexer Zetariano
            // Parser Zetariano
            // ASTBuilderZetariano
            // Generar arbol_zetariano.dot
        } else if (nombre.endsWith(".y")) {

            System.out.println("Analizando archivo Y: " + ruta);

            // Lexer Y
            // Parser Y
            // ASTBuilderY
            // Generar arbol_y.dot
        }
    }
}
