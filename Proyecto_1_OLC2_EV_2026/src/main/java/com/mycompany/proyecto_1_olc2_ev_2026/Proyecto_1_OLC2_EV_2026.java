/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.proyecto_1_olc2_ev_2026;

import com.mycompany.pig_latin.PigLatinLexer;
import com.mycompany.pig_latin.PigLatinParser;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.ASTBuilderPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.ProgramaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.vista.ASTGraphviz;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.ASTBuilderZetariano;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.CargadorArchivosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.ContextoArchivoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.IdentificadorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.LiteralZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.OperacionBinariaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.AnalizadorSemanticoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.SimboloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.TablaSimbolosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TablaTiposZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.frontend.CompiladorIDE;
import com.mycompany.zetariano.ZetarianoLexer;
import com.mycompany.zetariano.ZetarianoParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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

        //pruebas();
       // pruebasPigLatin();

        
        CompiladorIDE ide = new CompiladorIDE();
        ide.iniciarVisual();
         
    }

    public static void pruebasPigLatin() {
        String codigoPigLatin = """
    MAIOR>
    FINIS;
    """;

        try {
            PigLatinLexer lexer = new PigLatinLexer(CharStreams.fromString(codigoPigLatin));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            PigLatinParser parser = new PigLatinParser(tokens);
            PigLatinParser.ProgramaContext arbol = parser.programa();
            if (parser.getNumberOfSyntaxErrors() == 0) {
                ASTBuilderPigLatin builder = new ASTBuilderPigLatin();
                ProgramaPigLatin programa = (ProgramaPigLatin) builder.visit(arbol);
                ASTGraphviz graphviz = new ASTGraphviz();
                graphviz.guardarDot(
                        programa,
                        Path.of("arbol_ast_piglatin.dot")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void pruebas() {

        try {

            String codigo = """
                public class Estudiante {
                    // Atributos públicos (el encapsulamiento se verá en la Parte 2)​
                    String nombre;
                    int edad;
                
                    // CONSTRUCTOR: Sirve para inicializar el objeto al crearlo​
                    public Estudiante(String nombreParametro, int edadParametro) {
                        nombre = nombreParametro;
                        edad = edadParametro;
                    }
                
                /* Sobrecarga de constructor, ​
                tambien se pueden sobrecargar metodos. */
                    public Estudiante() {
                        nombre = "Sin nombre";
                        edad = 0;
                    }
                
                    // MÉTODOS: Acciones o comportamientos que puede realizar el objeto​
                    public void saludar() {
                        println("¡Hola! Me llamo " + nombre + " y tengo " + edad + "años.");
                    }
                    
                    public int calcularAnioNacimiento(int anioActual) {
                        return anioActual - edad;
                    }
                
                    public int obtenerEdad() {
                        return edad;
                    }
                
                    public String getNombre() {
                        return nombre;
                    }
                
                    public void hablar(String mensaje) {
                        println(nombre + " dice: " + mensaje);
                    }
                }
                """;

            CharStream entrada = CharStreams.fromString(codigo);
            ZetarianoLexer lexer = new ZetarianoLexer(entrada);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ZetarianoParser parser = new ZetarianoParser(tokens);

            ParseTree arbol = parser.programa();

            // Construir AST del archivo principal
            ASTBuilderZetariano astBuilder = new ASTBuilderZetariano();
            ProgramaZ programa = (ProgramaZ) astBuilder.visit(arbol);

            // Preparar directorio del proyecto de prueba
            Path raizProyecto = Path.of("target/pruebas-z");

            Path directorioModelos = raizProyecto.resolve("modelos");
            Path directorioEstudiantes = raizProyecto.resolve("estudiantes");

            Files.createDirectories(directorioModelos);
            Files.createDirectories(directorioEstudiantes);

            // Crear archivo Persona.z
            Path rutaPersona = directorioModelos.resolve("Persona.z");

            String codigoPersona = """
                package modelos;

                public class Persona {
                }
                """;

            if (!Files.exists(rutaPersona)) {
                Files.writeString(rutaPersona, codigoPersona);
            }

            // Crear archivo Estudiante.z
            Path rutaEstudiante = directorioEstudiantes.resolve("Estudiante.z");

            if (!Files.exists(rutaEstudiante)) {
                Files.writeString(rutaEstudiante, codigo);
            }

            // Probar carga del archivo Persona.z
            CargadorArchivosZ cargador = new CargadorArchivosZ();

            ProgramaZ programaImportado = cargador.cargarArchivo(rutaPersona);
            //*******************Pruebas de GDA*********************
            // Construir expresión: edad + 10
            IdentificadorZ edad = new IdentificadorZ(1, 1, "edad");

            LiteralZ diez = new LiteralZ(1, 8, 10, "int");

            OperacionBinariaZ suma = new OperacionBinariaZ(1, 1, edad, "+", diez);
            //**********************FIN**************************

            System.out.println("\n========== ARCHIVO IMPORTADO ==========");
            System.out.println("Clase encontrada: "
                    + programaImportado.getClases().get(0).getNombre());

            System.out.println("Paquete encontrado: "
                    + programaImportado.getPaquetes().get(0).getRuta());

            // Iniciar análisis semántico
            AnalizadorSemanticoZ analizador = new AnalizadorSemanticoZ();

            ContextoArchivoZ contexto = new ContextoArchivoZ(
                    rutaEstudiante,
                    raizProyecto
            );

            analizador.iniciarAnalisis(programa, contexto);

            // Mostrar resultados
            System.out.println("\n========== TABLA DE TIPOS ==========");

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

        } catch (IOException e) {
            System.out.println("Error durante la prueba: " + e.getMessage());
        }
    }

}
