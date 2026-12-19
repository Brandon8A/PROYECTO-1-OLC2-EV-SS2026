/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.proyecto_1_olc2_ev_2026;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.ASTBuilderZetariano;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.AnalizadorSemanticoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.SimboloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.TablaSimbolosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TablaTiposZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.frontend.CompiladorIDE;
import com.mycompany.zetariano.ZetarianoLexer;
import com.mycompany.zetariano.ZetarianoParser;
import java.util.List;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 *
 * @author brandon
 */
public class Proyecto_1_OLC2_EV_2026 {

    public static void main(String[] args) {

        pruebas();

        /*
        CompiladorIDE ide = new CompiladorIDE();
        ide.iniciarVisual();
         */
    }

    public static void pruebas() {

        String codigo = """
                    public class Estudiante {
                    
                        public int edad;
                        public double promedio;
                        public String nombre;
                        public boolean activo;
                    
                        public void evaluar() {
                    
                            // Incremento y decremento válidos.
                            edad++;
                            edad--;
                            promedio++;
                            promedio--;
                    
                            // Asignaciones compuestas válidas.
                            edad += 5;
                            edad -= 2;
                            edad *= 3;
                    
                            promedio += 1.5;
                            promedio -= edad;
                            promedio *= 2;
                    
                            // Operaciones inválidas.
                            nombre++;
                            activo--;
                    
                            nombre += "Hola";
                            activo *= 2;
                            nombre -= 5;
                        }
                    }
                    """;

        CharStream entrada = CharStreams.fromString(codigo);

        ZetarianoLexer lexer = new ZetarianoLexer(entrada);
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        ZetarianoParser parser = new ZetarianoParser(tokens);

        ParseTree arbol = parser.programa();

        // Construir AST
        ASTBuilderZetariano astBuilder = new ASTBuilderZetariano();

        ProgramaZ programa = (ProgramaZ) astBuilder.visit(arbol);

        // Iniciar análisis semántico
        AnalizadorSemanticoZ analizador = new AnalizadorSemanticoZ();

        analizador.iniciarAnalisis(programa);

        // Mostrar resultados
        System.out.println("========== TABLA DE TIPOS ==========");

        analizador.getTablaTipos().getTipos().forEach(
                (nombre, tipo) -> System.out.println(tipo)
        );

        System.out.println("\n========== TABLA DE SÍMBOLOS ==========");

        analizador.getTablaSimbolos().getSimbolos().forEach(
                simbolo -> System.out.println(simbolo)
        );

        System.out.println("\n========== ERRORES SEMÁNTICOS ==========");

        if (analizador.hayErrores()) {

            analizador.getGestorErrores().imprimirErrores();

        } else {

            System.out.println("No se encontraron errores semánticos.");
        }
    }
}
