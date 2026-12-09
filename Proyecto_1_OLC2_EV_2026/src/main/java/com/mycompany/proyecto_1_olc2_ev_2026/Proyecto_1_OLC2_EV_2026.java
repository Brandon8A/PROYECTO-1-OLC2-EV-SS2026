/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto_1_olc2_ev_2026;

import com.mycompany.proyecto_1_olc2_ev_2026.configuracion.IndentationTokenSource;
import com.mycompany.y.yLexer;
import com.mycompany.y.yParser;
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

estructura Materia:
    cadena nombre
    entero creditos
    flotante nota

estructura Estudiante:
    entero carnet
    cadena nombre
    entero edad
    bool activo
    Materia materia
    entero calificaciones[5]

estructura Universidad:
    cadena nombre
    Estudiante estudiantes[10]
    entero cantidadEstudiantes


%funciones

definir mostrarMensaje(cadena mensaje):
    imprimir(mensaje)


definir calcularPromedio(flotante nota1, flotante nota2, flotante nota3):
    flotante promedio = (nota1 + nota2 + nota3) / 3
    imprimir("Promedio calculado:")
    imprimir(promedio)


definir evaluarEstudiante(entero edad, flotante promedio):
    si(edad >= 18) entonces
        imprimir("El estudiante es mayor de edad")

        si(promedio >= 60) entonces
            imprimir("El estudiante aprobo")
        sino (promedio < 60) entonces
            imprimir("El estudiante reprobo")
        contrario
            imprimir("Promedio no valido")

    sino (edad < 18) entonces
        imprimir("El estudiante es menor de edad")
    contrario
        imprimir("Edad no valida")


definir clasificarNota(flotante nota):
    elegir(nota):
        caso 100:
            imprimir("Calificacion perfecta")
            romper

        caso 90:
            imprimir("Excelente rendimiento")
            romper

        caso 60:
            imprimir("Calificacion aprobatoria")
            romper

        siempre:
            imprimir("Calificacion sin categoria especial")
            romper


definir procesarCalificaciones(entero cantidad):
    entero i = 0
    entero aprobados = 0
    entero reprobados = 0

    para(entero posicion = 0; posicion < cantidad; posicion++):
        imprimir("Procesando calificacion")

        si(posicion == 2) entonces
            continuar

        si(posicion == 8) entonces
            romper

        aprobados = aprobados + 1

    imprimir("Total de aprobados:")
    imprimir(aprobados)


definir contarEstudiantes(entero cantidad):
    entero contador = 0

    mientras(contador < cantidad) hacer
        contador++

        si(contador == 2) entonces
            continuar

        imprimir("Estudiante procesado")

        si(contador == 5) entonces
            romper

    imprimir("Fin del ciclo mientras")


definir validarIntentos():
    entero intentos = 0

    hacer:
        intentos++

        imprimir("Validando intento")

        si(intentos == 4) entonces
            romper

    mientras(intentos < 10)

    imprimir("Validacion finalizada")


definir registrarEstudiante():
    entero carnet = 2026001
    cadena nombre = "Carlos Ramirez"
    entero edad = 21
    bool activo = verdadero
    flotante promedio = 85.5

    entero calificaciones[5] = {90, 85, 80, 95, 78}

    Estudiante estudiante
    Materia materia

    imprimir("Registrando estudiante")
    imprimir(carnet)
    imprimir(nombre)
    imprimir(edad)
    imprimir(activo)
    imprimir(promedio)

    mostrarMensaje("Datos registrados correctamente")

    calcularPromedio(90, 85, 80)

    evaluarEstudiante(edad, promedio)

    clasificarNota(100)

    procesarCalificaciones(10)

    contarEstudiantes(5)

    validarIntentos()


definir principal():
    entero opcion = 1
    entero cantidad = 5
    entero resultado = 0
    flotante nota = 95.5
    cadena universidad = "Universidad de San Carlos"
    bool continuarPrograma = verdadero

    imprimir("================================")
    imprimir("SISTEMA DE ADMINISTRACION")
    imprimir("================================")

    registrarEstudiante()

    si(continuarPrograma == verdadero) entonces
        imprimir("El sistema esta funcionando")

        si(cantidad > 0) entonces
            imprimir("Existen estudiantes registrados")

            resultado = cantidad * 2 + 10
        contrario
            imprimir("No existen estudiantes")
    contrario
        imprimir("El sistema esta deshabilitado")

    elegir(opcion):
        caso 1:
            imprimir("Opcion de registro seleccionada")
            resultado = 100
            romper

        caso 2:
            imprimir("Opcion de consulta seleccionada")
            resultado = 200
            romper

        caso 3:
            imprimir("Opcion de eliminacion seleccionada")
            resultado = 300
            romper

        siempre:
            imprimir("Opcion no reconocida")
            resultado = 0
            romper

    para(entero i = 0; i < 5; i++):
        si(i == 2) entonces
            continuar

        imprimir("Iteracion del ciclo para")

        si(i == 4) entonces
            romper

    mientras(cantidad > 0) hacer
        cantidad--

        si(cantidad == 2) entonces
            continuar

        imprimir("Ejecutando ciclo mientras")

    hacer:
        resultado++

        si(resultado == 105) entonces
            romper

    mientras(resultado < 200)

    imprimir("================================")
    imprimir("FIN DEL PROGRAMA")
    imprimir("================================")

                """;

        System.out.println("Cadena: " + prueba);
        // 2. Leer el archivo fuente.
        CharStream input = CharStreams.fromString(prueba);

        // 3. Crear el lexer.
        yLexer lexer = new yLexer(input);

        // 4. Procesar los tokens para generar INDENT y DEDENT.
        CommonTokenStream tokens = IndentationTokenSource.procesar(lexer);

        // 5. Cargar todos los tokens.
        tokens.fill();

        // Mostrar los tokens generados.
        System.out.println("========== TOKENS ==========");

        for (Token token : tokens.getTokens()) {
            String nombreToken =
                    token.getType() == Token.EOF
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

        // 8. Mostrar el árbol sintáctico.
        System.out.println("\n========== ARBOL SINTACTICO ==========");
        System.out.println(arbol.toStringTree(parser));

        // 9. Mostrar el árbol gráficamente.
        Trees.inspect(arbol, parser);
    }
}
