/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.zetariano.ZetarianoLexer;
import com.mycompany.zetariano.ZetarianoParser;
import java.io.IOException;
import java.nio.file.Path;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 *
 * @author brandon
 */
public class CargadorArchivosZ {
    public ProgramaZ cargarArchivo(Path rutaArchivo) throws IOException {

        // Leer el contenido del archivo
        CharStream entrada = CharStreams.fromPath(rutaArchivo);

        // Crear lexer
        ZetarianoLexer lexer = new ZetarianoLexer(entrada);

        // Crear tokens
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // Crear parser
        ZetarianoParser parser = new ZetarianoParser(tokens);

        // Obtener árbol sintáctico
         ParseTree arbol = parser.programa();

        // Construir AST
        ASTBuilderZetariano astBuilder = new ASTBuilderZetariano();

        return (ProgramaZ) astBuilder.visit(arbol);
    }
}
