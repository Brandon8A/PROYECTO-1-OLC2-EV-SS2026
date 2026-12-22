/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.CargadorArchivosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.ContextoArchivoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.AtributoClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ImportacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.MiembroClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.PaqueteZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ArregloLiteralZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.IdentificadorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.InstanciaArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.InstanciaObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.LiteralZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.OperacionBinariaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.OperacionUnariaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.TernarioZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoIndiceZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoMiembroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoPropiedadZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.AccesoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso.LlamadaMetodoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.AsignacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional.CondicionalZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.condicional.ElseIfZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionVariableZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ConstructorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.FuncionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ParametroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.funcion_especial.ImprimirZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.ContinuarZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.RetornoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.SentenciaLlamadaMiembroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.do_while.DoWhileZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.forZ.ForZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.CasoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.DefaultZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.RomperZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.switchz.SwitchZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.sentencia.whileZ.WhileZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.entorno.EntornoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.errores.GestorErroresSemanticosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.SimboloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.TablaSimbolosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TablaTiposZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author brandon
 */
public class AnalizadorSemanticoZ implements VisitanteSemanticoZ {

    private ProgramaZ raiz;

    private TablaTiposZ tablaTipos;
    private TablaSimbolosZ tablaSimbolos;

    private EntornoZ entornoGlobal;
    private EntornoZ entornoActual;

    private GestorErroresSemanticosZ gestorErrores;

    private SimboloZ.Categoria categoriaDeclaracionActual = SimboloZ.Categoria.VARIABLE;

    private String modificadorAccesoActual;

    private TipoSemanticoZ tipoExpresionActual;//Almacena el resultado de la ultima expresion analizada

    private String claseActual = null;
    private boolean dentroDeInstancia = false;
    private int contadorAmbitos = 0;
    private int contadorCiclos;
    private int contadorSwitch;

    private TipoSemanticoZ tipoRetornoActual;//tipo que debe devolver el método
    private boolean metodoVoidActual; //Indica si el metodo es void
    private boolean dentroMetodoActual;//Identifica si esta dentro de un metodo
    private boolean dentroConstructorActual; // identifica si esta dentro de un constructor

    private TipoSemanticoZ tipoSwitchActual;

    private Set<Object> valoresCaseActuales;

    private ContextoArchivoZ contextoArchivo;
    private List<ProgramaZ> programasImportados = new ArrayList<>();

    public AnalizadorSemanticoZ() {

        inicializarComponentes();
    }

    // INICIALIZAR LOS COMPONENTES DEL ANALIZADOR
    private void inicializarComponentes() {
        tablaTipos = new TablaTiposZ();
        tablaSimbolos = new TablaSimbolosZ();
        gestorErrores = new GestorErroresSemanticosZ();
        entornoGlobal = new EntornoZ(
                "GLOBAL",
                "GLOBAL",
                null,
                tablaSimbolos
        );
        entornoActual = entornoGlobal;
        contadorCiclos = 0;
        contadorSwitch = 0;
        tipoSwitchActual = null;
        valoresCaseActuales = null;
        programasImportados = new ArrayList<>();
    }

    // INICIAR UN NUEVO ANALISIS
    public void iniciarAnalisis(ProgramaZ programa) {
        contadorAmbitos = 0;
        this.raiz = programa;
        inicializarComponentes();//Reinicio de valores de la clase
        if (programa == null) {
            agregarError(0, 0, "No se proporcionó un programa para analizar.");
            return;
        }
        programa.accept(this);
    }

    // INICIAR UN NUEVO ANÁLISIS CON CONTEXTO DE ARCHIVO
    public void iniciarAnalisis(ProgramaZ programa, ContextoArchivoZ contextoArchivo) {

        contadorAmbitos = 0;
        this.raiz = programa;
        this.contextoArchivo = contextoArchivo;

        inicializarComponentes();

        if (programa == null) {
            agregarError(0, 0, "No se proporcionó un programa para analizar.");
            return;
        }

        if (contextoArchivo == null) {
            agregarError(0, 0, "No se proporcionó el contexto del archivo Zetariano.");
            return;
        }

        programa.accept(this);
    }

    private void validarNombreArchivo(ClaseZ clase) {

        if (contextoArchivo == null || clase == null) {
            return;
        }

        Path rutaArchivo = contextoArchivo.getRutaArchivo();

        String nombreArchivo = rutaArchivo.getFileName().toString();

        // Validar extensión
        if (!nombreArchivo.endsWith(".z")) {

            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "Los archivos Zetariano deben tener extensión '.z'."
            );

            return;
        }

        // Obtener nombre del archivo sin extensión
        String nombreClaseArchivo = nombreArchivo.substring(
                0,
                nombreArchivo.length() - 2
        );

        // Comparar con el nombre de la clase
        if (!nombreClaseArchivo.equals(clase.getNombre())) {

            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "El nombre del archivo '" + nombreArchivo
                    + "' no coincide con el nombre de la clase '"
                    + clase.getNombre() + "'."
            );
        }
    }

    // CREAR Y ENTRAR A UN NUEVO AMBITO
    public void entrarAmbito(String nombre) {
        entornoActual = entornoActual.crearHijo(nombre);
    }

// CREAR Y ENTRAR A UN AMBITO CON IDENTIFICADOR UNICO
    public void entrarAmbitoUnico(String nombre) {

        contadorAmbitos++;

        String nombreUnico = nombre + "_" + contadorAmbitos;

        entornoActual = entornoActual.crearHijo(nombreUnico);
    }

// SALIR DEL AMBITO ACTUAL
    public void salirAmbito() {
        if (entornoActual.getPadre() != null) {
            entornoActual = entornoActual.getPadre();
        }
    }

    // REGISTRAR UN SIMBOLO EN EL AMBITO ACTUAL
    public boolean registrarSimbolo(SimboloZ simbolo) {

        boolean registrado = entornoActual.registrarSimbolo(simbolo);

        if (!registrado && simbolo != null) {

            gestorErrores.agregarError(
                    0,
                    0,
                    "Declaracion duplicada o invalida: '"
                    + simbolo.getNombre() + "'."
            );
        }

        return registrado;
    }

    // CONSULTAR UN SIMBOLO DESDE EL AMBITO ACTUAL
    public SimboloZ buscarSimbolo(String nombre) {

        return entornoActual.buscar(nombre);
    }

    // CONSULTAR SOBRECARGAS DESDE EL AMBITO ACTUAL
    public java.util.List<SimboloZ> buscarSimbolos(String nombre) {

        return entornoActual.buscarTodos(nombre);
    }

    // REGISTRAR UN ERROR SEMANTICO
    public void agregarError(int linea, int columna, String mensaje) {

        gestorErrores.agregarError(
                linea,
                columna,
                mensaje
        );
    }

    // CONSULTAR SI EXISTEN ERRORES
    public boolean hayErrores() {
        return gestorErrores.hayErrores();
    }

    public ProgramaZ getPrograma() {
        return raiz;
    }

    public TablaTiposZ getTablaTipos() {
        return tablaTipos;
    }

    public TablaSimbolosZ getTablaSimbolos() {
        return tablaSimbolos;
    }

    public EntornoZ getEntornoGlobal() {
        return entornoGlobal;
    }

    public EntornoZ getEntornoActual() {
        return entornoActual;
    }

    public GestorErroresSemanticosZ getGestorErrores() {
        return gestorErrores;
    }

    @Override
    public void visitarPrograma(ProgramaZ programa) {

        // Recorrer los paquetes
        if (programa.getPaquetes() != null) {
            for (PaqueteZ paquete : programa.getPaquetes()) {
                if (paquete != null) {
                    paquete.accept(this);
                }
            }
        }

        // Recorrer las importaciones
        if (programa.getImportaciones() != null) {
            for (ImportacionZ importacion : programa.getImportaciones()) {
                if (importacion != null) {
                    importacion.accept(this);
                }
            }
        }

        // Validar que existan clases
        if (programa.getClases() == null || programa.getClases().isEmpty()) {
            agregarError(
                    programa.getLinea(),
                    programa.getColumna(),
                    "El programa no contiene clases."
            );
            return;
        }

        // Validar nombre del archivo y clase
        if (contextoArchivo != null) {
            validarNombreArchivo(programa.getClases().get(0));
        }

        // Validar paquete raíz cuando no existe declaración package
        if (contextoArchivo != null) {
            validarPaqueteRaiz(programa);
        }

        // Lista de todas las clases que participarán en el análisis
        List<ClaseZ> todasLasClases = new ArrayList<>();

        // Agregar clases importadas
        for (ProgramaZ programaImportado : programasImportados) {

            if (programaImportado != null
                    && programaImportado.getClases() != null) {

                todasLasClases.addAll(programaImportado.getClases());
            }
        }

        // Agregar clases del archivo principal
        todasLasClases.addAll(programa.getClases());

        // Lista de clases registradas correctamente
        List<ClaseZ> clasesRegistradas = new ArrayList<>();

        // PRIMERA FASE: Registrar todas las clases
        for (ClaseZ clase : todasLasClases) {

            if (clase != null && registrarClase(clase)) {
                clasesRegistradas.add(clase);
            }
        }

        // SEGUNDA FASE: Registrar los miembros de todas las clases
        for (ClaseZ clase : clasesRegistradas) {
            registrarMiembrosClase(clase);
        }

        // TERCERA FASE: Analizar los cuerpos de todas las clases
        for (ClaseZ clase : clasesRegistradas) {
            analizarCuerposClase(clase);
        }
    }

    @Override
    public void visitarPaquete(PaqueteZ paquete) {

        validarRutaPaquete(paquete);
    }

    private void validarRutaPaquete(PaqueteZ paquete) {

        if (contextoArchivo == null || paquete == null) {
            return;
        }

        Path rutaArchivo = contextoArchivo.getRutaArchivo();
        Path raizProyecto = contextoArchivo.getRaizProyecto();

        // Obtener la ruta relativa del archivo respecto a la raíz
        Path rutaRelativa = raizProyecto.relativize(rutaArchivo);

        // Obtener el directorio donde se encuentra el archivo
        Path directorioRelativo = rutaRelativa.getParent();

        // Convertir la ruta de carpetas a formato de paquete
        String paqueteEsperado = "";

        if (directorioRelativo != null) {
            paqueteEsperado = directorioRelativo.toString()
                    .replace("/", ".")
                    .replace("\\", ".");
        }

        // Comparar con el paquete declarado
        if (!paquete.getRuta().equals(paqueteEsperado)) {

            agregarError(
                    paquete.getLinea(),
                    paquete.getColumna(),
                    "La ruta del paquete declarado '" + paquete.getRuta()
                    + "' no coincide con la ruta de carpetas esperada '"
                    + paqueteEsperado + "'."
            );
        }
    }

    private void validarPaqueteRaiz(ProgramaZ programa) {

        if (contextoArchivo == null || programa == null) {
            return;
        }

        // Si existe una declaración de paquete, no aplica esta validación.
        if (programa.getPaquetes() != null
                && !programa.getPaquetes().isEmpty()) {
            return;
        }

        Path rutaArchivo = contextoArchivo.getRutaArchivo();
        Path raizProyecto = contextoArchivo.getRaizProyecto();

        Path rutaRelativa = raizProyecto.relativize(rutaArchivo);

        Path directorioRelativo = rutaRelativa.getParent();

        if (directorioRelativo != null && directorioRelativo.getNameCount() > 0) {

            agregarError(
                    programa.getLinea(),
                    programa.getColumna(),
                    "El archivo pertenece a un paquete, pero no declara una instrucción 'package'."
            );
        }
    }

    @Override
    public void visitarImportacion(ImportacionZ importacion) {

        if (importacion == null || contextoArchivo == null) {
            return;
        }

        String rutaImportada = importacion.getRuta();

        // Por ahora, solamente procesar importaciones individuales.
        if (rutaImportada.endsWith(".*")) {
            return;
        }

        // Separar el paquete del nombre de la clase.
        int indiceSeparador = rutaImportada.lastIndexOf('.');

        String paqueteImportado = "";
        String nombreClase = rutaImportada;

        if (indiceSeparador >= 0) {
            paqueteImportado = rutaImportada.substring(0, indiceSeparador);
            nombreClase = rutaImportada.substring(indiceSeparador + 1);
        }

        // Construir la ruta física del archivo.
        Path rutaDirectorio = contextoArchivo.getRaizProyecto();

        if (!paqueteImportado.isEmpty()) {
            rutaDirectorio = rutaDirectorio.resolve(
                    paqueteImportado.replace(".", File.separator)
            );
        }

        Path rutaArchivoImportado = rutaDirectorio.resolve(
                nombreClase + ".z"
        );

        // Comprobar que el archivo exista.
        if (!Files.exists(rutaArchivoImportado)) {
            agregarError(
                    importacion.getLinea(),
                    importacion.getColumna(),
                    "No se encontró el archivo de la clase importada '"
                    + rutaImportada + "'."
            );
            return;
        }

        try {
            // Cargar el archivo y construir su AST.
            CargadorArchivosZ cargador = new CargadorArchivosZ();

            ProgramaZ programaImportado = cargador.cargarArchivo(
                    rutaArchivoImportado
            );

            if (programaImportado == null) {
                agregarError(
                        importacion.getLinea(),
                        importacion.getColumna(),
                        "No se pudo construir el AST de la clase importada '"
                        + rutaImportada + "'."
                );
                return;
            }

            // Validar el contenido del archivo importado.
            if (!validarArchivoImportado(
                    programaImportado,
                    paqueteImportado,
                    nombreClase,
                    importacion)) {

                return;
            }

// Guardar el AST cargado.
            programasImportados.add(programaImportado);

        } catch (IOException e) {
            agregarError(
                    importacion.getLinea(),
                    importacion.getColumna(),
                    "Error al leer la clase importada '"
                    + rutaImportada + "': " + e.getMessage()
            );
        }
    }

    private boolean validarArchivoImportado(
            ProgramaZ programaImportado,
            String paqueteEsperado,
            String nombreClaseEsperado,
            ImportacionZ importacion) {

        if (programaImportado.getClases() == null
                || programaImportado.getClases().isEmpty()) {

            agregarError(
                    importacion.getLinea(),
                    importacion.getColumna(),
                    "El archivo importado no contiene ninguna clase."
            );

            return false;
        }

        // Validar nombre de clase.
        ClaseZ claseImportada = programaImportado.getClases().get(0);

        if (!claseImportada.getNombre().equals(nombreClaseEsperado)) {

            agregarError(
                    importacion.getLinea(),
                    importacion.getColumna(),
                    "La clase declarada en el archivo importado no coincide "
                    + "con el nombre de la importación '"
                    + nombreClaseEsperado + "'."
            );

            return false;
        }

        // Obtener el paquete declarado.
        String paqueteDeclarado = "";

        if (programaImportado.getPaquetes() != null
                && !programaImportado.getPaquetes().isEmpty()) {

            paqueteDeclarado = programaImportado
                    .getPaquetes()
                    .get(0)
                    .getRuta();
        }

        // Validar paquete.
        if (!paqueteDeclarado.equals(paqueteEsperado)) {

            agregarError(
                    importacion.getLinea(),
                    importacion.getColumna(),
                    "El paquete declarado en el archivo importado '"
                    + paqueteDeclarado
                    + "' no coincide con el paquete esperado '"
                    + paqueteEsperado + "'."
            );

            return false;
        }

        return true;
    }

    @Override
    public void visitarClase(ClaseZ clase) {

        if (clase == null) {
            return;
        }

        analizarMiembrosClase(clase);
    }

    @Override
    public void visitarAtributoClase(AtributoClaseZ atributo) {
        // Guardar el contexto anterior
        SimboloZ.Categoria categoriaAnterior = categoriaDeclaracionActual;
        String modificadorAnterior = modificadorAccesoActual;
        try {
            // Establecer el contexto de atributo
            categoriaDeclaracionActual = SimboloZ.Categoria.ATRIBUTO;
            modificadorAccesoActual = atributo.getModificadorAcceso();
            // Obtener la declaracion contenida
            if (atributo.getDeclaracion() == null) {
                agregarError(
                        atributo.getLinea(),
                        atributo.getColumna(),
                        "El atributo no contiene una declaración."
                );
                return;
            }
            // Delegar el analisis al nodo de declaración
            atributo.getDeclaracion().accept(this);
        } finally {
            // Restaurar el contexto anterior
            categoriaDeclaracionActual = categoriaAnterior;
            modificadorAccesoActual = modificadorAnterior;
        }
    }

    @Override
    public void visitarDeclaracionVariable(DeclaracionVariableZ declaracion) {

        registrarDeclaracion(
                declaracion.getLinea(),
                declaracion.getColumna(),
                declaracion.getTipo(),
                declaracion.getNombre(),
                0
        );
    }

    private void registrarDeclaracion(int linea, int columna, TipoDatoZ tipoDato, String nombre, int dimensiones) {
        // Comprobar que exista un tipo declarado
        if (tipoDato == null) {
            agregarError(
                    linea,
                    columna,
                    "La declaración de '" + nombre + "' no tiene un tipo definido."
            );
            return;
        }
        //Visitar el nodo del tipo
        tipoDato.accept(this);
        //Buscar el tipo 
        TipoSemanticoZ tipoSemantico;
        if (dimensiones == 0) {
            tipoSemantico = tablaTipos.obtenerTipo(tipoDato.getNombre());
        } else {
            tipoSemantico = tablaTipos.obtenerTipoArreglo(tipoDato.getNombre(), dimensiones);
        }
        // Comprobar que el tipo exista
        if (tipoSemantico == null) {
            agregarError(
                    linea,
                    columna,
                    "El tipo '" + tipoDato.getNombre()
                    + "' no está declarado."
            );
            return;
        }
        // Crear el símbolo
        SimboloZ simbolo = new SimboloZ(
                nombre,
                categoriaDeclaracionActual,
                tipoSemantico,
                entornoActual.getIdentificador(),
                modificadorAccesoActual
        );
        // Registrar el símbolo en el ámbito actual
        if (!entornoActual.registrarSimbolo(simbolo)) {
            agregarError(
                    linea,
                    columna,
                    "El identificador '" + nombre + "' ya está declarado en el ámbito '" + entornoActual.getIdentificador() + "'."
            );
        }
    }

    @Override
    public void visitarDeclaracionObjeto(DeclaracionObjetoZ declaracion) {

        // Registrar la variable.
        registrarDeclaracion(
                declaracion.getLinea(),
                declaracion.getColumna(),
                declaracion.getTipo(),
                declaracion.getNombre(),
                0
        );

        // Si no existe inicializador, finalizar.
        if (declaracion.getInicializador() == null) {
            return;
        }

        // Obtener el tipo declarado.
        TipoSemanticoZ tipoDeclarado = tablaTipos.obtenerTipo(declaracion.getTipo().getNombre());

        if (tipoDeclarado == null) {
            return;
        }

        // Analizar la expresión inicializadora.
        TipoSemanticoZ tipoInicializador = analizarExpresion(declaracion.getInicializador());

        if (tipoInicializador == null) {
            return;
        }

        // Comprobar compatibilidad entre ambos tipos.
        if (!tiposCompatiblesAsignacion(tipoDeclarado, tipoInicializador)) {

            agregarError(
                    declaracion.getLinea(),
                    declaracion.getColumna(),
                    "No se puede inicializar la variable '"
                    + declaracion.getNombre()
                    + "' de tipo '"
                    + tipoDeclarado.getNombreCompleto()
                    + "' con un valor de tipo '"
                    + tipoInicializador.getNombreCompleto()
                    + "'."
            );
        }
    }

    @Override
    public void visitarDeclaracionArreglo(DeclaracionArregloZ declaracion) {
        // Registrar la variable en el ámbito actual.
        registrarDeclaracion(
                declaracion.getLinea(),
                declaracion.getColumna(),
                declaracion.getTipo(),
                declaracion.getNombre(),
                declaracion.getDimensiones()
        );
        // Si no existe inicializador, no hay nada más que analizar.
        if (declaracion.getInicializador() == null) {
            return;
        }
        // Obtener el tipo declarado del arreglo.
        TipoSemanticoZ tipoDeclarado = tablaTipos.obtenerTipoArreglo(
                declaracion.getTipo().getNombre(),
                declaracion.getDimensiones()
        );
        if (tipoDeclarado == null) {
            return;
        }
        // Analizar el inicializador.
        TipoSemanticoZ tipoInicializador = analizarExpresion(
                declaracion.getInicializador()
        );
        if (tipoInicializador == null) {
            return;
        }
        // Validar que la instancia tenga la misma cantidad de dimensiones.
        if (declaracion.getInicializador() instanceof InstanciaArregloZ) {
            if (tipoDeclarado.getDimensiones() != tipoInicializador.getDimensiones()) {
                agregarError(
                        declaracion.getLinea(),
                        declaracion.getColumna(),
                        "El arreglo '" + declaracion.getNombre()
                        + "' declara " + tipoDeclarado.getDimensiones()
                        + " dimensiones, pero su instancia tiene "
                        + tipoInicializador.getDimensiones() + "."
                );
                return;
            }
        }
        // Comprobar compatibilidad.
        if (!tiposCompatiblesAsignacion(tipoDeclarado, tipoInicializador)) {

            agregarError(
                    declaracion.getLinea(),
                    declaracion.getColumna(),
                    "No se puede inicializar el arreglo '" + declaracion.getNombre()
                    + "' de tipo '" + tipoDeclarado.getNombreCompleto()
                    + "' con un valor de tipo '"
                    + tipoInicializador.getNombreCompleto() + "'."
            );
        }
    }

    @Override
    public void visitarTipoDato(TipoDatoZ tipo) {
        // pendiente por que el  registro y la validación del tipo
        // se realizan en registrarDeclaracion()
    }

    @Override
    public void visitarConstructor(ConstructorZ constructor) {
        List<TipoSemanticoZ> tiposParametros = new ArrayList<>();

        // Validar los tipos de los parámetros
        if (constructor.getParametros() != null) {
            for (ParametroZ parametro : constructor.getParametros()) {
                if (parametro == null) {
                    continue;
                }
                TipoSemanticoZ tipo = resolverTipoParametro(parametro);
                if (tipo == null) {
                    return;
                }
                tiposParametros.add(tipo);
            }
        }

        // Crear el símbolo del constructor
        SimboloZ simboloConstructor = new SimboloZ(
                constructor.getNombre(),
                SimboloZ.Categoria.CONSTRUCTOR,
                null,
                entornoActual.getIdentificador(),
                constructor.getModificadorAcceso()
        );
        simboloConstructor.setParametros(tiposParametros);

        // Registrar el constructor en el ámbito de la clase
        if (!entornoActual.registrarSimbolo(simboloConstructor)) {
            agregarError(
                    constructor.getLinea(),
                    constructor.getColumna(),
                    "El constructor '" + simboloConstructor.getFirma()
                    + "' ya está declarado en la clase."
            );
            return;
        }

        TipoSemanticoZ tipoRetornoAnterior = tipoRetornoActual;
        boolean metodoVoidAnterior = metodoVoidActual;
        boolean dentroMetodoAnterior = dentroMetodoActual;
        boolean dentroConstructorAnterior = dentroConstructorActual;

        // Crear un ámbito independiente usando su firma
        entrarAmbito(simboloConstructor.getFirma());

        boolean contextoAnterior = dentroDeInstancia;
        dentroDeInstancia = true;

        tipoRetornoActual = null;
        metodoVoidActual = false;
        dentroMetodoActual = false;
        dentroConstructorActual = true;

        try {

            // Registrar parámetros
            if (constructor.getParametros() != null) {
                for (ParametroZ parametro : constructor.getParametros()) {
                    if (parametro != null) {
                        parametro.accept(this);
                    }
                }
            }

            // Analizar cuerpo del constructor
            if (constructor.getCuerpo() != null) {
                constructor.getCuerpo().accept(this);
            }

        } finally {
            dentroDeInstancia = contextoAnterior;
            tipoRetornoActual = tipoRetornoAnterior;
            metodoVoidActual = metodoVoidAnterior;
            dentroMetodoActual = dentroMetodoAnterior;
            dentroConstructorActual = dentroConstructorAnterior;
            salirAmbito();
        }
    }

    private TipoSemanticoZ resolverTipoParametro(ParametroZ parametro) {

        if (parametro.getTipo() == null) {

            agregarError(
                    parametro.getLinea(),
                    parametro.getColumna(),
                    "El parámetro '" + parametro.getNombre() + "' no tiene un tipo definido."
            );

            return null;
        }

        //parametro.getTipo().accept(this);
        TipoSemanticoZ tipo = tablaTipos.obtenerTipo(parametro.getTipo().getNombre());

        if (tipo == null) {

            agregarError(
                    parametro.getLinea(),
                    parametro.getColumna(),
                    "El tipo '" + parametro.getTipo().getNombre()
                    + "' del parámetro '" + parametro.getNombre()
                    + "' no está declarado."
            );
        }

        return tipo;
    }

    @Override
    public void visitarParametro(ParametroZ parametro) {

        TipoSemanticoZ tipo = resolverTipoParametro(parametro);

        if (tipo == null) {
            return;
        }

        SimboloZ simboloParametro = new SimboloZ(
                parametro.getNombre(),
                SimboloZ.Categoria.PARAMETRO,
                tipo,
                entornoActual.getIdentificador(),
                null
        );

        if (!entornoActual.registrarSimbolo(simboloParametro)) {

            agregarError(
                    parametro.getLinea(),
                    parametro.getColumna(),
                    "El parámetro '" + parametro.getNombre()
                    + "' ya está declarado en este constructor."
            );
        }
    }

    @Override
    public void visitarBloque(BloqueZ bloque) {
        if (bloque == null || bloque.getInstrucciones() == null) {
            return;
        }
        for (InstruccionZ instruccion : bloque.getInstrucciones()) {
            if (instruccion != null) {
                instruccion.accept(this);
            }
        }
    }

    @Override
    public void visitarIdentificador(IdentificadorZ identificador) {
        // Reconocer la palabra reservada this
        if (identificador.getNombre().equals("this")) {
            if (!dentroDeInstancia || claseActual == null) {
                agregarError(
                        identificador.getLinea(),
                        identificador.getColumna(),
                        "'this' solamente puede utilizarse "
                        + "dentro de constructores y métodos de instancia."
                );
                tipoExpresionActual = null;
                return;
            }
            tipoExpresionActual = tablaTipos.obtenerTipo(claseActual);
            return;
        }
        SimboloZ simbolo = buscarIdentificador(identificador.getNombre());
        if (simbolo == null) {
            agregarError(
                    identificador.getLinea(),
                    identificador.getColumna(),
                    "El identificador '" + identificador.getNombre()
                    + "' no está declarado."
            );
            tipoExpresionActual = null;
            return;
        }
        tipoExpresionActual = simbolo.getTipo();
    }

    /**
     * Metodo que recorre los ambitos y filtre categorias permitidas
     *
     * @param nombre
     * @return
     */
    private SimboloZ buscarIdentificador(String nombre) {
        // Buscar primero en el ámbito actual y sus padres
        EntornoZ actual = entornoActual;
        while (actual != null) {
            List<SimboloZ> encontrados = actual.buscarLocal(nombre);
            for (SimboloZ simbolo : encontrados) {
                SimboloZ.Categoria categoria = simbolo.getCategoria();
                if (categoria == SimboloZ.Categoria.VARIABLE
                        || categoria == SimboloZ.Categoria.PARAMETRO
                        || categoria == SimboloZ.Categoria.ATRIBUTO) {

                    return simbolo;
                }
            }
            actual = actual.getPadre();
        }
        // Si no se encontró, buscar como atributo de la clase actual
        if (claseActual != null) {
            String ambitoClase = entornoGlobal.getIdentificador() + "." + claseActual;
            List<SimboloZ> atributos = tablaSimbolos.buscarPorCategoria(
                    nombre,
                    ambitoClase,
                    SimboloZ.Categoria.ATRIBUTO
            );
            if (!atributos.isEmpty()) {
                return atributos.get(0);
            }
        }
        return null;
    }

    @Override
    public void visitarLiteral(LiteralZ literal) {
        TipoSemanticoZ tipo = resolverTipoLiteral(literal);
        if (tipo == null) {
            agregarError(
                    literal.getLinea(),
                    literal.getColumna(),
                    "No se reconoce el tipo de literal '"
                    + literal.getTipo() + "'."
            );
            return;
        }
        tipoExpresionActual = tipo;
    }

    /**
     * Permite analizar expresiones anidadas y recuperar su tipo
     *
     * @param expresion
     * @return
     */
    private TipoSemanticoZ analizarExpresion(ExpresionZ expresion) {

        if (expresion == null) {
            return null;
        }

        tipoExpresionActual = null;

        expresion.accept(this);

        return tipoExpresionActual;
    }

    private TipoSemanticoZ resolverTipoLiteral(LiteralZ literal) {
        String tipo = literal.getTipo();
        if (tipo == null) {
            return null;
        }
        return switch (tipo) {
            case "entero" ->
                tablaTipos.obtenerTipo("int");
            case "decimal" ->
                tablaTipos.obtenerTipo("double");
            case "cadena" ->
                tablaTipos.obtenerTipo("String");
            case "caracter" ->
                tablaTipos.obtenerTipo("char");
            case "booleano" ->
                tablaTipos.obtenerTipo("boolean");
            case "null" ->
                new TipoSemanticoZ("null", false, 0);
            default ->
                null;
        };
    }

    @Override
    public void visitarFuncion(FuncionZ funcion) {
        List<TipoSemanticoZ> tiposParametros = new ArrayList<>();
        // Validar el tipo de retorno
        TipoSemanticoZ tipoRetorno = null;
        if (!funcion.isVoid()) {
            if (funcion.getTipoRetorno() == null) {
                agregarError(
                        funcion.getLinea(),
                        funcion.getColumna(),
                        "El método '" + funcion.getNombre() + "' no tiene un tipo de retorno definido."
                );
                return;
            }
            tipoRetorno = tablaTipos.obtenerTipo(funcion.getTipoRetorno().getNombre());
            if (tipoRetorno == null) {
                agregarError(
                        funcion.getLinea(),
                        funcion.getColumna(),
                        "El tipo de retorno '"
                        + funcion.getTipoRetorno().getNombre()
                        + "' no está declarado."
                );
                return;
            }
        }
        // Validar los tipos de los parámetros
        if (funcion.getParametros() != null) {
            for (ParametroZ parametro : funcion.getParametros()) {
                if (parametro == null) {
                    continue;
                }
                TipoSemanticoZ tipo = resolverTipoParametro(parametro);
                if (tipo == null) {
                    return;
                }
                tiposParametros.add(tipo);
            }
        }
        // Crear el símbolo del método
        SimboloZ simboloMetodo = new SimboloZ(
                funcion.getNombre(),
                SimboloZ.Categoria.METODO,
                tipoRetorno,
                entornoActual.getIdentificador(),
                funcion.getModificadorAcceso()
        );
        simboloMetodo.setParametros(tiposParametros);
        simboloMetodo.setSobrescribe(funcion.isSobrescribe());
        simboloMetodo.setVoid(funcion.isVoid());
        // Registrar el método en el ámbito de la clase
        if (!entornoActual.registrarSimbolo(simboloMetodo)) {
            agregarError(
                    funcion.getLinea(),
                    funcion.getColumna(),
                    "El método '" + simboloMetodo.getFirma()
                    + "' ya está declarado en la clase."
            );
            return;
        }

        TipoSemanticoZ tipoRetornoAnterior = tipoRetornoActual;
        boolean metodoVoidAnterior = metodoVoidActual;
        boolean dentroMetodoAnterior = dentroMetodoActual;
        boolean dentroConstructorAnterior = dentroConstructorActual;

        // Crear ámbito independiente para el método
        entrarAmbito(simboloMetodo.getFirma());
        boolean contextoAnterior = dentroDeInstancia;
        dentroDeInstancia = true;
        try {
            // Registrar parámetros
            if (funcion.getParametros() != null) {
                for (ParametroZ parametro : funcion.getParametros()) {
                    if (parametro != null) {
                        parametro.accept(this);
                    }
                }
            }

            tipoRetornoActual = tipoRetorno;
            metodoVoidActual = funcion.isVoid();
            dentroMetodoActual = true;
            dentroConstructorActual = false;

            // Analizar cuerpo del método
            if (funcion.getCuerpo() != null) {
                funcion.getCuerpo().accept(this);
            }
        } finally {
            dentroDeInstancia = contextoAnterior;
            tipoRetornoActual = tipoRetornoAnterior;
            metodoVoidActual = metodoVoidAnterior;
            dentroMetodoActual = dentroMetodoAnterior;
            dentroConstructorActual = dentroConstructorAnterior;
            salirAmbito();

        }
    }

    @Override
    public void visitarImprimir(ImprimirZ imprimir) {
        if (imprimir.getExpresion() != null) {
            analizarExpresion(imprimir.getExpresion());
        }
    }

    private TipoSemanticoZ inferirTipoAritmetico(TipoSemanticoZ izquierda, TipoSemanticoZ derecha, String operador) {

        if (izquierda == null || derecha == null) {
            return null;
        }

        // Concatenación de cadenas
        if (operador.equals("+") && (izquierda.getNombre().equals("String") || derecha.getNombre().equals("String"))) {
            return tablaTipos.obtenerTipo("String");
        }

        // No se permiten operaciones aritméticas con char o boolean
        if (!esTipoNumerico(izquierda) || !esTipoNumerico(derecha)) {

            return null;
        }

        // La división siempre produce double
        if (operador.equals("/")) {
            return tablaTipos.obtenerTipo("double");
        }

        // Se selecciona el tipo de mayor jerarquía
        if (obtenerJerarquiaTipo(izquierda)
                >= obtenerJerarquiaTipo(derecha)) {

            return izquierda;
        }

        return derecha;
    }

    private boolean esTipoNumerico(TipoSemanticoZ tipo) {
        if (tipo == null) {
            return false;
        }
        return tipo.getNombre().equals("int") || tipo.getNombre().equals("double");
    }

    private int obtenerJerarquiaTipo(TipoSemanticoZ tipo) {

        if (tipo == null) {
            return 0;
        }

        return switch (tipo.getNombre()) {
            case "String" ->
                5;
            case "double" ->
                4;
            case "int" ->
                3;
            case "char" ->
                2;
            case "boolean" ->
                1;
            default ->
                0;
        };
    }

    @Override
    public void visitarOperacionBinaria(OperacionBinariaZ operacion) {

        if (operacion == null || operacion.getIzquierda() == null || operacion.getDerecha() == null) {
            tipoExpresionActual = null;
            return;
        }

        // Analizar operando izquierdo
        TipoSemanticoZ tipoIzquierda = analizarExpresion(operacion.getIzquierda());

        // Analizar operando derecho
        TipoSemanticoZ tipoDerecha = analizarExpresion(operacion.getDerecha());

        String operador = operacion.getOperador();

        if (tipoIzquierda == null || tipoDerecha == null) {
            tipoExpresionActual = null;
            return;
        }

        TipoSemanticoZ resultado = null;

        switch (operador) {

            // OPERACIONES ARITMÉTICAS
            case "+", "-", "*", "/", "%" -> {

                resultado = inferirTipoAritmetico(
                        tipoIzquierda,
                        tipoDerecha,
                        operador
                );

                if (resultado == null) {

                    agregarError(
                            operacion.getLinea(),
                            operacion.getColumna(),
                            "No se puede aplicar el operador '"
                            + operador + "' entre los tipos "
                            + tipoIzquierda.getNombreCompleto()
                            + " y "
                            + tipoDerecha.getNombreCompleto() + "."
                    );
                }
            }

            // OPERACIONES RELACIONALES
            case ">", "<", ">=", "<=" -> {

                if (esTipoNumerico(tipoIzquierda)
                        && esTipoNumerico(tipoDerecha)) {

                    resultado = tablaTipos.obtenerTipo("boolean");

                } else {

                    agregarError(
                            operacion.getLinea(),
                            operacion.getColumna(),
                            "El operador '" + operador
                            + "' requiere operandos numéricos."
                    );
                }
            }

            // OPERACIONES DE IGUALDAD
            case "==", "!=" -> {

                if (tiposCompatiblesIgualdad(
                        tipoIzquierda,
                        tipoDerecha
                )) {

                    resultado = tablaTipos.obtenerTipo("boolean");

                } else {

                    agregarError(
                            operacion.getLinea(),
                            operacion.getColumna(),
                            "No se pueden comparar los tipos "
                            + tipoIzquierda.getNombreCompleto()
                            + " y "
                            + tipoDerecha.getNombreCompleto()
                            + " con el operador '" + operador + "'."
                    );
                }
            }

            // OPERACIONES LÓGICAS
            case "&&", "||" -> {

                if (tipoIzquierda.getNombre().equals("boolean") && tipoDerecha.getNombre().equals("boolean")) {

                    resultado = tablaTipos.obtenerTipo("boolean");

                } else {

                    agregarError(
                            operacion.getLinea(),
                            operacion.getColumna(),
                            "El operador '" + operador
                            + "' requiere dos operandos booleanos."
                    );
                }
            }

            default -> {

                agregarError(
                        operacion.getLinea(),
                        operacion.getColumna(),
                        "Operador binario no reconocido: "
                        + operador + "."
                );
            }
        }

        tipoExpresionActual = resultado;

        System.out.println(
                "[INFERENCIA] "
                + operacion.getIzquierda().getClass().getSimpleName()
                + " " + operador + " "
                + operacion.getDerecha().getClass().getSimpleName()
                + " -> "
                + (resultado != null
                        ? resultado.getNombreCompleto()
                        : "ERROR")
        );
    }

    private boolean tiposCompatiblesIgualdad(TipoSemanticoZ izquierda, TipoSemanticoZ derecha) {

        if (izquierda == null || derecha == null) {
            return false;
        }

        if (izquierda.getNombre().equals(derecha.getNombre())) {
            return true;
        }

        return esTipoNumerico(izquierda)
                && esTipoNumerico(derecha);
    }

    @Override
    public void visitarOperacionUnaria(OperacionUnariaZ operacion) {

        if (operacion == null || operacion.getExpresion() == null) {
            tipoExpresionActual = null;
            return;
        }

        // Analizar la expresión interna
        TipoSemanticoZ tipoExpresion = analizarExpresion(operacion.getExpresion());

        if (tipoExpresion == null) {
            tipoExpresionActual = null;
            return;
        }

        String operador = operacion.getOperador();

        TipoSemanticoZ resultado = null;

        switch (operador) {

            // NEGACIÓN LÓGICA
            case "!" -> {

                if (tipoExpresion.getNombre().equals("boolean")) {
                    resultado = tablaTipos.obtenerTipo("boolean");
                } else {
                    agregarError(
                            operacion.getLinea(),
                            operacion.getColumna(),
                            "El operador '!' requiere una expresión "
                            + "de tipo boolean."
                    );
                }
            }

            // NEGACIÓN ARITMÉTICA
            case "-" -> {
                if (esTipoNumerico(tipoExpresion)) {

                    resultado = tipoExpresion;

                } else {

                    agregarError(
                            operacion.getLinea(),
                            operacion.getColumna(),
                            "El operador '-' requiere una expresión "
                            + "de tipo int o double."
                    );
                }
            }

            // OPERADOR NO RECONOCIDO
            default -> {

                agregarError(
                        operacion.getLinea(),
                        operacion.getColumna(),
                        "Operador unario no reconocido: "
                        + operador + "."
                );
            }
        }

        tipoExpresionActual = resultado;

        // Mensaje temporal para comprobar la inferencia
        if (resultado != null) {

            System.out.println(
                    "[INFERENCIA UNARIA] "
                    + operador
                    + " -> "
                    + resultado.getNombreCompleto()
            );
        }
    }

    @Override
    public void visitarAccesoMiembro(AccesoMiembroZ acceso) {
        if (acceso == null || acceso.getBase() == null) {
            tipoExpresionActual = null;
            return;
        }
        // CASO ESPECIAL: llamada a un método independiente
        if (acceso.getBase() instanceof IdentificadorZ identificador
                && !identificador.getNombre().equals("this")
                && acceso.getAccesos() != null
                && !acceso.getAccesos().isEmpty()
                && acceso.getAccesos().get(0) instanceof LlamadaMetodoZ llamada) {

            if (claseActual == null) {
                tipoExpresionActual = null;
                return;
            }

            // Obtener el ámbito de la clase actual
            String ambitoClase = entornoGlobal.getIdentificador()
                    + "." + claseActual;

            // Analizar los argumentos
            List<TipoSemanticoZ> tiposArgumentos = new ArrayList<>();

            if (llamada.getArgumentos() != null) {

                for (ExpresionZ argumento : llamada.getArgumentos()) {

                    TipoSemanticoZ tipoArgumento = analizarExpresion(argumento);

                    if (tipoArgumento == null) {
                        tipoExpresionActual = null;
                        return;
                    }

                    tiposArgumentos.add(tipoArgumento);
                }
            }

            // Buscar el método en la clase actual
            SimboloZ metodo = tablaSimbolos.buscarPorFirma(
                    identificador.getNombre(),
                    ambitoClase,
                    SimboloZ.Categoria.METODO,
                    tiposArgumentos
            );

            if (metodo == null) {

                agregarError(
                        identificador.getLinea(),
                        identificador.getColumna(),
                        "No existe un método '" + identificador.getNombre()
                        + "' con los argumentos proporcionados "
                        + "en la clase '" + claseActual + "'."
                );

                tipoExpresionActual = null;
                return;
            }

            // Verificar si el método devuelve void
            if (metodo.isVoid()) {

                // Una llamada void no puede tener accesos posteriores
                if (acceso.getAccesos().size() > 1) {

                    AccesoZ siguienteAcceso = acceso.getAccesos().get(1);

                    agregarError(
                            siguienteAcceso.getLinea(),
                            siguienteAcceso.getColumna(),
                            "No se puede acceder a un atributo o método "
                            + "sobre el resultado de una llamada void."
                    );
                }

                tipoExpresionActual = null;
                return;
            }

            // Verificar que el método tenga un tipo de retorno
            if (metodo.getTipo() == null) {

                agregarError(
                        identificador.getLinea(),
                        identificador.getColumna(),
                        "No se pudo determinar el tipo de retorno "
                        + "del método '" + identificador.getNombre() + "'."
                );

                tipoExpresionActual = null;
                return;
            }

            // Resolver los accesos posteriores utilizando el tipo retornado
            tipoExpresionActual = resolverAccesosMiembro(
                    metodo.getTipo(),
                    acceso.getAccesos().subList(1, acceso.getAccesos().size())
            );

            return;
        }

        // FLUJO ORIGINAL: resolver el tipo de la expresión base
        TipoSemanticoZ tipoBase = analizarExpresion(acceso.getBase());

        if (tipoBase == null) {
            tipoExpresionActual = null;
            return;
        }

        // Resolver los accesos encadenados
        tipoExpresionActual = resolverAccesosMiembro(tipoBase, acceso.getAccesos());
    }

    @Override
    public void visitarTernario(TernarioZ ternario) {

        // Analizar la condición
        TipoSemanticoZ tipoCondicion = analizarExpresion(ternario.getCondicion());

        // Analizar las alternativas
        TipoSemanticoZ tipoVerdadero = analizarExpresion(ternario.getVerdadero());

        TipoSemanticoZ tipoFalso = analizarExpresion(ternario.getFalso());

        // Validar que la condición sea booleana
        if (tipoCondicion != null && !tipoCondicion.getNombre().equals("boolean")) {

            agregarError(
                    ternario.getLinea(),
                    ternario.getColumna(),
                    "La condición del operador ternario debe ser de tipo boolean."
            );
        }

        // Si alguna expresión no tiene tipo, no se puede inferir el resultado
        if (tipoCondicion == null
                || tipoVerdadero == null
                || tipoFalso == null) {

            tipoExpresionActual = null;
            return;
        }

        // Si la condición no es booleana, no se considera válido el ternario
        if (!tipoCondicion.getNombre().equals("boolean")) {
            tipoExpresionActual = null;
            return;
        }

        // Determinar el tipo resultante según la jerarquía
        if (obtenerJerarquiaTipo(tipoVerdadero) >= obtenerJerarquiaTipo(tipoFalso)) {

            tipoExpresionActual = tipoVerdadero;

        } else {

            tipoExpresionActual = tipoFalso;
        }

        System.out.println(
                "[INFERENCIA TERNARIA] "
                + tipoVerdadero.getNombre()
                + " : "
                + tipoFalso.getNombre()
                + " -> "
                + tipoExpresionActual.getNombre()
        );
    }

    @Override
    public void visitarSentenciaLlamadaMiembro(SentenciaLlamadaMiembroZ sentencia) {
        if (sentencia == null || sentencia.getAcceso() == null) {
            return;
        }
        sentencia.getAcceso().accept(this);
    }

    private void analizarMiembrosClase(ClaseZ clase) {
        String claseAnterior = claseActual;
        claseActual = clase.getNombre();
        entrarAmbito(clase.getNombre());
        try {
            if (clase.getMiembros() != null) {
                for (MiembroClaseZ miembro : clase.getMiembros()) {
                    if (miembro != null) {
                        miembro.accept(this);
                    }
                }
            }
        } finally {
            salirAmbito();
            claseActual = claseAnterior;
        }
    }

    private boolean registrarClase(ClaseZ clase) {
        // Validar que el tipo no exista
        if (tablaTipos.existeTipo(clase.getNombre())) {
            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "El tipo '" + clase.getNombre() + "' ya existe."
            );
            return false;
        }
        // Crear el símbolo de la clase
        SimboloZ simboloClase = new SimboloZ(
                clase.getNombre(),
                SimboloZ.Categoria.CLASE,
                null,
                entornoGlobal.getIdentificador(),
                "PUBLIC"
        );
        simboloClase.setClasePadre(clase.getClasePadre());
        // Registrar el símbolo
        if (!entornoGlobal.registrarSimbolo(simboloClase)) {
            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "La clase '" + clase.getNombre()
                    + "' ya está declarada."
            );
            return false;
        }
        // Registrar el tipo
        if (!tablaTipos.registrarTipo(clase.getNombre(), false)) {
            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "El tipo '" + clase.getNombre() + "' ya existe."
            );
            return false;
        }
        return true;
    }

    @Override
    public void visitarInstanciaObjeto(InstanciaObjetoZ instancia) {

        if (instancia == null || instancia.getTipo() == null) {
            tipoExpresionActual = null;
            return;
        }

        // Validar que el tipo exista.
        TipoSemanticoZ tipoObjeto = convertirTipo(instancia.getTipo());

        if (tipoObjeto == null) {
            tipoExpresionActual = null;
            return;
        }

        // No permitir instanciar tipos primitivos.
        if (tipoObjeto.isPrimitivo()) {

            agregarError(
                    instancia.getLinea(),
                    instancia.getColumna(),
                    "No se puede instanciar el tipo primitivo '"
                    + tipoObjeto.getNombre() + "'."
            );

            tipoExpresionActual = null;
            return;
        }

        // Obtener los constructores de la clase.
        List<SimboloZ> constructores = obtenerConstructoresClase(
                tipoObjeto.getNombre()
        );

        // Obtener los tipos de los argumentos.
        List<TipoSemanticoZ> tiposArgumentos = obtenerTiposArgumentos(
                instancia.getArgumentos()
        );

        if (tiposArgumentos == null) {
            tipoExpresionActual = null;
            return;
        }

        // Buscar un constructor compatible.
        SimboloZ constructor = buscarConstructorCompatible(
                constructores,
                tiposArgumentos
        );

        if (constructor == null) {

            agregarError(
                    instancia.getLinea(),
                    instancia.getColumna(),
                    "No existe un constructor compatible para la clase '"
                    + tipoObjeto.getNombre()
                    + "' con los argumentos proporcionados."
            );

            tipoExpresionActual = null;
            return;
        }

        //La expresión representa una instancia de la clase.
        tipoExpresionActual = tipoObjeto;
    }

    @Override
    public void visitarAccesoPropiedad(AccesoPropiedadZ acceso) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void visitarAccesoIndice(AccesoIndiceZ acceso) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void visitarLlamadaMetodo(LlamadaMetodoZ llamada) {

    }

    private void registrarFirmaMetodo(FuncionZ funcion) {

        List<TipoSemanticoZ> tiposParametros = new ArrayList<>();

        // Validar el tipo de retorno
        TipoSemanticoZ tipoRetorno = null;

        if (!funcion.isVoid()) {

            if (funcion.getTipoRetorno() == null) {

                agregarError(
                        funcion.getLinea(),
                        funcion.getColumna(),
                        "El método '" + funcion.getNombre()
                        + "' no tiene un tipo de retorno definido."
                );

                return;
            }

            tipoRetorno = tablaTipos.obtenerTipo(
                    funcion.getTipoRetorno().getNombre()
            );

            if (tipoRetorno == null) {

                agregarError(
                        funcion.getLinea(),
                        funcion.getColumna(),
                        "El tipo de retorno '"
                        + funcion.getTipoRetorno().getNombre()
                        + "' no está declarado."
                );

                return;
            }
        }

        // Validar los tipos de los parámetros
        if (funcion.getParametros() != null) {

            for (ParametroZ parametro : funcion.getParametros()) {

                if (parametro == null) {
                    continue;
                }

                TipoSemanticoZ tipo = resolverTipoParametro(parametro);

                if (tipo == null) {
                    return;
                }

                tiposParametros.add(tipo);
            }
        }

        // Crear el símbolo del método
        SimboloZ simboloMetodo = new SimboloZ(
                funcion.getNombre(),
                SimboloZ.Categoria.METODO,
                tipoRetorno,
                entornoActual.getIdentificador(),
                funcion.getModificadorAcceso()
        );

        simboloMetodo.setParametros(tiposParametros);
        simboloMetodo.setSobrescribe(funcion.isSobrescribe());
        simboloMetodo.setVoid(funcion.isVoid());

        // Registrar la firma del método
        if (!entornoActual.registrarSimbolo(simboloMetodo)) {

            agregarError(
                    funcion.getLinea(),
                    funcion.getColumna(),
                    "El método '" + simboloMetodo.getFirma()
                    + "' ya está declarado en la clase."
            );
        }
    }

    private void registrarFirmaConstructor(ConstructorZ constructor) {

        List<TipoSemanticoZ> tiposParametros = new ArrayList<>();

        // Validar los tipos de los parámetros
        if (constructor.getParametros() != null) {

            for (ParametroZ parametro : constructor.getParametros()) {

                if (parametro == null) {
                    continue;
                }

                TipoSemanticoZ tipo = resolverTipoParametro(parametro);

                if (tipo == null) {
                    return;
                }

                tiposParametros.add(tipo);
            }
        }

        // Crear el símbolo del constructor
        SimboloZ simboloConstructor = new SimboloZ(
                constructor.getNombre(),
                SimboloZ.Categoria.CONSTRUCTOR,
                null,
                entornoActual.getIdentificador(),
                constructor.getModificadorAcceso()
        );

        simboloConstructor.setParametros(tiposParametros);

        // Registrar la firma del constructor
        if (!entornoActual.registrarSimbolo(simboloConstructor)) {

            agregarError(
                    constructor.getLinea(),
                    constructor.getColumna(),
                    "El constructor '" + simboloConstructor.getFirma()
                    + "' ya está declarado en la clase."
            );
        }
    }

    private void registrarMiembrosClase(ClaseZ clase) {
        // Guardar el contexto anterior
        String claseAnterior = claseActual;
        claseActual = clase.getNombre();
        // Entrar al ámbito de la clase
        entrarAmbito(clase.getNombre());
        try {
            // Recorrer los miembros de la clase
            if (clase.getMiembros() != null) {
                for (MiembroClaseZ miembro : clase.getMiembros()) {
                    if (miembro == null) {
                        continue;
                    }
                    // Registrar atributos
                    if (miembro instanceof AtributoClaseZ atributo) {
                        atributo.accept(this);
                        // Registrar firmas de métodos
                    } else if (miembro instanceof FuncionZ funcion) {
                        registrarFirmaMetodo(funcion);
                        // Registrar firmas de constructores
                    } else if (miembro instanceof ConstructorZ constructor) {
                        registrarFirmaConstructor(constructor);
                    }
                }
            }

        } finally {
            // Restaurar el ámbito y la clase anterior
            salirAmbito();
            claseActual = claseAnterior;
        }
    }

    private void analizarCuerposClase(ClaseZ clase) {

        // Guardar el contexto anterior
        String claseAnterior = claseActual;

        claseActual = clase.getNombre();

        // Entrar al ámbito de la clase
        entrarAmbito(clase.getNombre());

        try {

            // Recorrer los miembros de la clase
            if (clase.getMiembros() != null) {

                for (MiembroClaseZ miembro : clase.getMiembros()) {

                    if (miembro == null) {
                        continue;
                    }

                    // Analizar el cuerpo de los métodos
                    if (miembro instanceof FuncionZ funcion) {

                        analizarCuerpoMetodo(funcion);

                        // Analizar el cuerpo de los constructores
                    } else if (miembro instanceof ConstructorZ constructor) {

                        analizarCuerpoConstructor(constructor);
                    }
                }
            }

        } finally {

            // Restaurar el ámbito y la clase anterior
            salirAmbito();
            claseActual = claseAnterior;
        }
    }

    private void analizarCuerpoMetodo(FuncionZ funcion) {

        // Obtener los tipos de los parámetros
        List<TipoSemanticoZ> tiposParametros = new ArrayList<>();

        if (funcion.getParametros() != null) {

            for (ParametroZ parametro : funcion.getParametros()) {

                if (parametro == null) {
                    continue;
                }

                TipoSemanticoZ tipo = resolverTipoParametro(parametro);

                if (tipo == null) {
                    return;
                }

                tiposParametros.add(tipo);
            }
        }

        // Obtener la firma del método
        SimboloZ simboloMetodo = tablaSimbolos.buscarPorFirma(
                funcion.getNombre(),
                entornoActual.getIdentificador(),
                SimboloZ.Categoria.METODO,
                tiposParametros
        );

        if (simboloMetodo == null) {
            return;
        }

        // Entrar al ámbito del método
        entrarAmbito(simboloMetodo.getFirma());

        boolean contextoAnterior = dentroDeInstancia;
        dentroDeInstancia = true;

        TipoSemanticoZ tipoRetornoAnterior = tipoRetornoActual;
        boolean metodoVoidAnterior = metodoVoidActual;
        boolean dentroMetodoAnterior = dentroMetodoActual;
        boolean dentroConstructorAnterior = dentroConstructorActual;

        tipoRetornoActual = simboloMetodo.getTipo();
        metodoVoidActual = simboloMetodo.isVoid();
        dentroMetodoActual = true;
        dentroConstructorActual = false;

        try {

            // Registrar los parámetros
            if (funcion.getParametros() != null) {

                for (ParametroZ parametro : funcion.getParametros()) {

                    if (parametro != null) {
                        parametro.accept(this);
                    }
                }
            }

            // Analizar el cuerpo
            if (funcion.getCuerpo() != null) {
                funcion.getCuerpo().accept(this);
            }

        } finally {

            tipoRetornoActual = tipoRetornoAnterior;
            metodoVoidActual = metodoVoidAnterior;
            dentroMetodoActual = dentroMetodoAnterior;
            dentroConstructorActual = dentroConstructorAnterior;

            dentroDeInstancia = contextoAnterior;
            salirAmbito();
        }
    }

    private void analizarCuerpoConstructor(ConstructorZ constructor) {
        // Obtener los tipos de los parámetros
        List<TipoSemanticoZ> tiposParametros = new ArrayList<>();
        if (constructor.getParametros() != null) {
            for (ParametroZ parametro : constructor.getParametros()) {
                if (parametro == null) {
                    continue;
                }
                TipoSemanticoZ tipo = resolverTipoParametro(parametro);
                if (tipo == null) {
                    return;
                }
                tiposParametros.add(tipo);
            }
        }

        // Obtener la firma del constructor
        SimboloZ simboloConstructor = tablaSimbolos.buscarPorFirma(
                constructor.getNombre(),
                entornoActual.getIdentificador(),
                SimboloZ.Categoria.CONSTRUCTOR,
                tiposParametros
        );
        if (simboloConstructor == null) {
            return;
        }
        // Entrar al ámbito del constructor
        entrarAmbito(simboloConstructor.getFirma());

        boolean contextoAnterior = dentroDeInstancia;
        dentroDeInstancia = true;

        TipoSemanticoZ tipoRetornoAnterior = tipoRetornoActual;
        boolean metodoVoidAnterior = metodoVoidActual;
        boolean dentroMetodoAnterior = dentroMetodoActual;
        boolean dentroConstructorAnterior = dentroConstructorActual;

        tipoRetornoActual = null;
        metodoVoidActual = false;
        dentroMetodoActual = false;
        dentroConstructorActual = true;

        try {
            // Registrar los parámetros
            if (constructor.getParametros() != null) {
                for (ParametroZ parametro : constructor.getParametros()) {
                    if (parametro != null) {
                        parametro.accept(this);
                    }
                }
            }

            // Analizar el cuerpo
            if (constructor.getCuerpo() != null) {
                constructor.getCuerpo().accept(this);
            }

        } finally {

            dentroDeInstancia = contextoAnterior;
            tipoRetornoActual = tipoRetornoAnterior;
            metodoVoidActual = metodoVoidAnterior;
            dentroMetodoActual = dentroMetodoAnterior;
            dentroConstructorActual = dentroConstructorAnterior;

            salirAmbito();
        }
    }

    private TipoSemanticoZ resolverAccesosMiembro(TipoSemanticoZ tipoInicial, List<AccesoZ> accesos) {
        if (tipoInicial == null) {
            return null;
        }
        if (accesos == null || accesos.isEmpty()) {
            return tipoInicial;
        }
        TipoSemanticoZ tipoResultado = tipoInicial;
        boolean resultadoVoid = false;
        // Recorrer los accesos encadenados
        for (int i = 0; i < accesos.size(); i++) {
            AccesoZ accesoActual = accesos.get(i);
            // No se puede continuar después de una llamada void
            if (resultadoVoid) {
                agregarError(
                        accesoActual.getLinea(),
                        accesoActual.getColumna(),
                        "No se puede acceder a un atributo o método "
                        + "sobre el resultado de una llamada void."
                );
                return null;
            }

            // Resolver acceso mediante índice
            if (accesoActual instanceof AccesoIndiceZ indice) {

                // Comprobar que el tipo actual sea un arreglo
                if (!tipoResultado.esArreglo()) {

                    agregarError(
                            indice.getLinea(),
                            indice.getColumna(),
                            "No se puede acceder mediante un índice "
                            + "a un valor de tipo '"
                            + tipoResultado.getNombreCompleto() + "'."
                    );

                    return null;
                }

                // Analizar la expresión del índice
                TipoSemanticoZ tipoIndice = analizarExpresion(
                        indice.getIndice()
                );

                if (tipoIndice == null) {
                    return null;
                }

                // Comprobar que el índice sea de tipo int
                if (!tipoIndice.isPrimitivo()
                        || tipoIndice.esArreglo()
                        || !tipoIndice.getNombre().equals("int")) {

                    agregarError(
                            indice.getLinea(),
                            indice.getColumna(),
                            "El índice de un arreglo debe ser de tipo 'int'."
                    );

                    return null;
                }

                // Reducir una dimensión del arreglo
                tipoResultado = new TipoSemanticoZ(
                        tipoResultado.getNombre(),
                        tipoResultado.isPrimitivo(),
                        tipoResultado.getDimensiones() - 1
                );

                // Continuar con el siguiente acceso
                continue;
            }

            // Validar el tipo del objeto receptor
            if (tipoResultado.isPrimitivo() || tipoResultado.esArreglo()) {
                agregarError(
                        accesoActual.getLinea(),
                        accesoActual.getColumna(),
                        "No se pueden acceder a miembros de un valor "
                        + "de tipo '" + tipoResultado.getNombreCompleto() + "'."
                );
                return null;
            }

            // Determinar la clase del objeto receptor
            String claseReceptora = tipoResultado.getNombre();

            if (!tablaTipos.existeTipo(claseReceptora)) {
                agregarError(
                        accesoActual.getLinea(),
                        accesoActual.getColumna(),
                        "El tipo '" + claseReceptora
                        + "' no está registrado."
                );
                return null;
            }

            // Obtener el ámbito de la clase receptora
            String ambitoClase = entornoGlobal.getIdentificador() + "." + claseReceptora;

            // Resolver el acceso a propiedad
            if (accesoActual instanceof AccesoPropiedadZ propiedad) {
                String nombre = propiedad.getNombre();
                boolean esLlamadaMetodo = i + 1 < accesos.size() && accesos.get(i + 1) instanceof LlamadaMetodoZ;
                if (esLlamadaMetodo) {
                    LlamadaMetodoZ llamada = (LlamadaMetodoZ) accesos.get(i + 1);
                    List<TipoSemanticoZ> tiposArgumentos = new ArrayList<>();
                    if (llamada.getArgumentos() != null) {
                        for (ExpresionZ argumento : llamada.getArgumentos()) {
                            TipoSemanticoZ tipoArgumento = analizarExpresion(argumento);
                            if (tipoArgumento == null) {
                                return null;
                            }
                            tiposArgumentos.add(tipoArgumento);
                        }
                    }
                    SimboloZ metodo = tablaSimbolos.buscarPorFirma(
                            nombre,
                            ambitoClase,
                            SimboloZ.Categoria.METODO,
                            tiposArgumentos
                    );
                    if (metodo == null) {
                        agregarError(
                                propiedad.getLinea(),
                                propiedad.getColumna(),
                                "No existe un método '" + nombre
                                + "' con los argumentos proporcionados "
                                + "en la clase '" + claseReceptora + "'."
                        );
                        return null;
                    }
                    tipoResultado = metodo.getTipo();
                    resultadoVoid = metodo.isVoid();
                    if (!resultadoVoid && tipoResultado == null) {
                        agregarError(
                                propiedad.getLinea(),
                                propiedad.getColumna(),
                                "El método '" + nombre
                                + "' no tiene un tipo de retorno válido."
                        );
                        return null;
                    }
                    i++;
                } else {
                    List<SimboloZ> encontrados
                            = tablaSimbolos.buscarPorCategoria(
                                    nombre,
                                    ambitoClase,
                                    SimboloZ.Categoria.ATRIBUTO
                            );
                    if (encontrados.isEmpty()) {
                        agregarError(
                                propiedad.getLinea(),
                                propiedad.getColumna(),
                                "El atributo '" + nombre
                                + "' no existe en la clase '"
                                + claseReceptora + "'."
                        );
                        return null;
                    }
                    tipoResultado = encontrados.get(0).getTipo();
                    resultadoVoid = false;
                }
            } else {
                agregarError(
                        accesoActual.getLinea(),
                        accesoActual.getColumna(),
                        "Este tipo de acceso todavía no está implementado."
                );
                return null;
            }
        }
        return tipoResultado;
    }

    @Override
    public void visitarCondicional(CondicionalZ condicional) {

        if (condicional == null) {
            return;
        }

        // VALIDAR LA CONDICION DEL IF
        validarCondicion(condicional.getCondicion(), condicional.getLinea(), condicional.getColumna());

        // ANALIZAR EL BLOQUE IF
        if (condicional.getBloqueIf() != null) {

            //entrarAmbito("IF");
            entrarAmbitoUnico("IF");

            try {
                condicional.getBloqueIf().accept(this);
            } finally {
                salirAmbito();
            }
        }

        // ANALIZAR LAS RAMAS ELSE IF
        if (condicional.getRamasElseIf() != null) {

            for (ElseIfZ elseIf : condicional.getRamasElseIf()) {

                if (elseIf != null) {
                    elseIf.accept(this);
                }
            }
        }

        // ANALIZAR EL BLOQUE ELSE
        if (condicional.getBloqueElse() != null) {

            //entrarAmbito("ELSE");
            entrarAmbitoUnico("ELSE");

            try {
                condicional.getBloqueElse().accept(this);
            } finally {
                salirAmbito();
            }
        }
    }

    @Override
    public void visitarElseIf(ElseIfZ elseIf) {

        if (elseIf == null) {
            return;
        }

        // VALIDAR LA CONDICION DEL ELSE IF
        validarCondicion(elseIf.getCondicion(), elseIf.getLinea(), elseIf.getColumna());

        // ANALIZAR SU BLOQUE
        if (elseIf.getBloque() != null) {

            entrarAmbitoUnico("ELSE_IF");

            try {
                elseIf.getBloque().accept(this);
            } finally {
                salirAmbito();
            }
        }
    }

    private boolean validarCondicion(ExpresionZ condicion, int linea, int columna) {

        if (condicion == null) {
            agregarError(
                    linea,
                    columna,
                    "La condición del condicional no puede estar vacía."
            );
            return false;
        }
        TipoSemanticoZ tipo = analizarExpresion(condicion);
        if (tipo == null) {
            return false;
        }

        if (!tipo.isPrimitivo() || tipo.esArreglo() || !tipo.getNombre().equals("boolean")) {
            agregarError(
                    linea,
                    columna,
                    "La condición debe ser de tipo 'boolean', "
                    + "pero se obtuvo '" + tipo.getNombreCompleto() + "'."
            );
            return false;
        }
        return true;
    }

    @Override
    public void visitarAsignacion(AsignacionZ asignacion) {

        if (asignacion == null || asignacion.getDestino() == null) {
            return;
        }

        // Verificar que el destino sea modificable.
        if (!esDestinoAsignable(asignacion.getDestino())) {

            agregarError(
                    asignacion.getLinea(),
                    asignacion.getColumna(),
                    "El destino de la asignación no es modificable."
            );

            return;
        }

        // Analizar el destino.
        TipoSemanticoZ tipoDestino = analizarExpresion(asignacion.getDestino());

        if (tipoDestino == null) {
            return;
        }

        String operador = asignacion.getOperador();

        // Operadores de incremento y decremento.
        if ("++".equals(operador) || "--".equals(operador)) {

            if (!esTipoNumerico(tipoDestino)
                    || tipoDestino.esArreglo()) {

                agregarError(
                        asignacion.getLinea(),
                        asignacion.getColumna(),
                        "El operador '" + operador
                        + "' solamente puede utilizarse con tipos numéricos."
                );
            }

            return;
        }

        // Analizar el valor.
        TipoSemanticoZ tipoValor = analizarExpresion(
                asignacion.getValor()
        );

        if (tipoValor == null) {
            return;
        }

        // Operadores compuestos.
        if ("+=".equals(operador) || "-=".equals(operador) || "*=".equals(operador)) {
            if (!esTipoNumerico(tipoDestino) || !esTipoNumerico(tipoValor) || tipoDestino.esArreglo() || tipoValor.esArreglo()) {
                agregarError(
                        asignacion.getLinea(),
                        asignacion.getColumna(),
                        "El operador '" + operador
                        + "' solamente puede utilizarse con tipos numéricos."
                );
            }
            return;
        }
        // Asignación simple.
        if (!tiposCompatiblesAsignacion(tipoDestino, tipoValor)) {

            agregarError(
                    asignacion.getLinea(),
                    asignacion.getColumna(),
                    "No se puede asignar un valor de tipo '"
                    + tipoValor.getNombreCompleto()
                    + "' a un destino de tipo '"
                    + tipoDestino.getNombreCompleto() + "'."
            );
        }
    }

    private boolean tiposCompatiblesAsignacion(TipoSemanticoZ destino, TipoSemanticoZ valor) {

        if (destino == null || valor == null) {
            return false;
        }

        // Los tipos deben tener las mismas dimensiones.
        if (destino.getDimensiones() != valor.getDimensiones()) {
            return false;
        }

        // Los tipos deben pertenecer a la misma categoría.
        if (destino.isPrimitivo() != valor.isPrimitivo()) {
            return false;
        }

        // Permitir asignaciones numéricas entre int y double.
        if (destino.getDimensiones() == 0
                && esTipoNumerico(destino)
                && esTipoNumerico(valor)) {
            return true;
        }

        // Comparar los tipos completos.
        return destino.equals(valor);
    }

    private boolean esDestinoAsignable(ExpresionZ destino) {

        if (destino instanceof IdentificadorZ identificador) {

            return !identificador.getNombre().equals("this");
        }

        if (destino instanceof AccesoMiembroZ acceso) {

            List<AccesoZ> accesos = acceso.getAccesos();

            if (accesos == null || accesos.isEmpty()) {
                return esDestinoAsignable(acceso.getBase());
            }

            AccesoZ ultimoAcceso = accesos.get(accesos.size() - 1);

            return ultimoAcceso instanceof AccesoPropiedadZ
                    || ultimoAcceso instanceof AccesoIndiceZ;
        }

        return false;
    }

    private TipoSemanticoZ convertirTipo(TipoDatoZ tipoDato) {

        if (tipoDato == null) {
            return null;
        }

        TipoSemanticoZ tipo = tablaTipos.obtenerTipo(tipoDato.getNombre());

        if (tipo == null) {

            agregarError(
                    tipoDato.getLinea(),
                    tipoDato.getColumna(),
                    "El tipo '" + tipoDato.getNombre() + "' no está declarado."
            );

            return null;
        }

        return tipo;
    }

    @Override
    public void visitarArregloLiteral(ArregloLiteralZ arreglo) {
        if (arreglo == null || arreglo.getElementos() == null || arreglo.getElementos().isEmpty()) {
            tipoExpresionActual = null;
            return;
        }

        // Analizar el primer elemento.
        TipoSemanticoZ tipoElemento = analizarExpresion(arreglo.getElementos().get(0));

        if (tipoElemento == null) {
            tipoExpresionActual = null;
            return;
        }

        // Obtener la longitud del primer subarreglo, si corresponde.
        int longitudSubarreglo = -1;

        if (arreglo.getElementos().get(0) instanceof ArregloLiteralZ primerArreglo) {
            longitudSubarreglo = primerArreglo.getElementos().size();
        }

        // Verificar que todos los elementos tengan la misma estructura de tipo.
        for (int i = 1; i < arreglo.getElementos().size(); i++) {

            TipoSemanticoZ tipoActual = analizarExpresion(
                    arreglo.getElementos().get(i)
            );

            if (tipoActual == null) {
                tipoExpresionActual = null;
                return;
            }
            // Verificar que los subarreglos tengan la misma longitud.
            if (arreglo.getElementos().get(i) instanceof ArregloLiteralZ subarreglo) {
                if (longitudSubarreglo == -1) {
                    agregarError(
                            arreglo.getLinea(),
                            arreglo.getColumna(),
                            "Todos los elementos del arreglo deben tener la misma estructura."
                    );
                    tipoExpresionActual = null;
                    return;
                }
                if (subarreglo.getElementos().size() != longitudSubarreglo) {
                    agregarError(
                            arreglo.getLinea(),
                            arreglo.getColumna(),
                            "El arreglo multidimensional debe ser rectangular. "
                            + "Se esperaba una longitud de " + longitudSubarreglo
                            + ", pero se obtuvo " + subarreglo.getElementos().size() + "."
                    );
                    tipoExpresionActual = null;
                    return;
                }
            }
            if (!tipoElemento.equals(tipoActual)) {
                agregarError(
                        arreglo.getLinea(),
                        arreglo.getColumna(),
                        "Todos los elementos del arreglo deben tener el mismo tipo y dimensiones. "
                        + "Se esperaba '" + tipoElemento.getNombreCompleto()
                        + "', pero se obtuvo '" + tipoActual.getNombreCompleto() + "'."
                );
                tipoExpresionActual = null;
                return;
            }
        }
        // El arreglo agrega una dimensión al tipo de sus elementos.
        tipoExpresionActual = new TipoSemanticoZ(
                tipoElemento.getNombre(),
                tipoElemento.isPrimitivo(),
                tipoElemento.getDimensiones() + 1
        );
    }

    @Override
    public void visitarInstanciaArreglo(InstanciaArregloZ instancia) {

        if (instancia == null || instancia.getTipo() == null) {
            tipoExpresionActual = null;
            return;
        }

        // Resolver el tipo base del arreglo.
        TipoSemanticoZ tipoBase = convertirTipo(instancia.getTipo());

        if (tipoBase == null) {
            tipoExpresionActual = null;
            return;
        }

        // Obtener las dimensiones.
        List<ExpresionZ> dimensiones = instancia.getDimensiones();

        if (dimensiones == null || dimensiones.isEmpty()) {

            agregarError(
                    instancia.getLinea(),
                    instancia.getColumna(),
                    "La instancia de un arreglo debe especificar al menos una dimensión."
            );

            tipoExpresionActual = null;
            return;
        }

        // Validar cada dimensión.
        for (ExpresionZ dimension : dimensiones) {

            TipoSemanticoZ tipoDimension = analizarExpresion(dimension);

            if (tipoDimension == null) {
                tipoExpresionActual = null;
                return;
            }

            if (!tipoDimension.getNombre().equals("int") || !tipoDimension.isPrimitivo() || tipoDimension.esArreglo()) {

                agregarError(
                        instancia.getLinea(),
                        instancia.getColumna(),
                        "Las dimensiones de un arreglo deben ser expresiones de tipo 'int'."
                );

                tipoExpresionActual = null;
                return;
            }
        }

        // Construir el tipo semántico del arreglo.
        tipoExpresionActual = new TipoSemanticoZ(
                tipoBase.getNombre(),
                tipoBase.isPrimitivo(),
                dimensiones.size()
        );
    }

    private List<SimboloZ> obtenerConstructoresClase(String nombreClase) {

        if (nombreClase == null || entornoActual == null) {
            return new ArrayList<>();
        }

        // Buscar el símbolo de la clase en la tabla global.
        List<SimboloZ> clases = tablaSimbolos.buscarPorCategoria(
                nombreClase,
                "GLOBAL",
                SimboloZ.Categoria.CLASE
        );

        if (clases.isEmpty()) {
            return new ArrayList<>();
        }

        // Obtener el ámbito donde se registraron sus constructores.
        String ambitoClase = clases.get(0).getAmbito()
                + "." + nombreClase;

        // Recuperar todos sus constructores.
        return tablaSimbolos.buscarPorCategoria(
                nombreClase,
                ambitoClase,
                SimboloZ.Categoria.CONSTRUCTOR
        );
    }

    private List<TipoSemanticoZ> obtenerTiposArgumentos(List<ExpresionZ> argumentos) {

        List<TipoSemanticoZ> tipos = new ArrayList<>();

        if (argumentos == null) {
            return tipos;
        }

        for (ExpresionZ argumento : argumentos) {

            TipoSemanticoZ tipo = analizarExpresion(argumento);

            if (tipo == null) {
                return null;
            }

            tipos.add(tipo);
        }

        return tipos;
    }

    private SimboloZ buscarConstructorCompatible(List<SimboloZ> constructores, List<TipoSemanticoZ> tiposArgumentos) {

        if (constructores == null || tiposArgumentos == null) {
            return null;
        }

        for (SimboloZ constructor : constructores) {

            List<TipoSemanticoZ> parametros = constructor.getParametros();

            // Debe coincidir la cantidad de argumentos.
            if (parametros.size() != tiposArgumentos.size()) {
                continue;
            }

            boolean compatible = true;

            for (int i = 0; i < parametros.size(); i++) {

                if (!tiposCompatiblesAsignacion(
                        parametros.get(i),
                        tiposArgumentos.get(i))) {

                    compatible = false;
                    break;
                }
            }

            if (compatible) {
                return constructor;
            }
        }

        return null;
    }

    @Override
    public void visitarWhile(WhileZ ciclo) {
        if (ciclo == null) {
            return;
        }
        validarCondicion(
                ciclo.getCondicion(),
                ciclo.getLinea(),
                ciclo.getColumna()
        );
        if (ciclo.getCuerpo() != null) {
            entrarAmbitoUnico("WHILE");
            contadorCiclos++;
            try {
                ciclo.getCuerpo().accept(this);
            } finally {
                contadorCiclos--;
                salirAmbito();
            }
        }
    }

    @Override
    public void visitarDoWhile(DoWhileZ ciclo) {
        if (ciclo == null) {
            return;
        }
        if (ciclo.getCuerpo() != null) {
            entrarAmbitoUnico("DO_WHILE");
            contadorCiclos++;
            try {
                ciclo.getCuerpo().accept(this);
            } finally {
                contadorCiclos--;
                salirAmbito();
            }
        }
        validarCondicion(
                ciclo.getCondicion(),
                ciclo.getLinea(),
                ciclo.getColumna()
        );
    }

    @Override
    public void visitarFor(ForZ ciclo) {
        if (ciclo == null) {
            return;
        }
        entrarAmbitoUnico("FOR");
        contadorCiclos++;
        try {
            //  Inicialización
            if (ciclo.getInicializacion() != null) {
                ciclo.getInicializacion().accept(this);
            }
            //  Condición
            if (ciclo.getCondicion() != null) {
                validarCondicion(
                        ciclo.getCondicion(),
                        ciclo.getLinea(),
                        ciclo.getColumna()
                );
            }
            //  Cuerpo
            if (ciclo.getCuerpo() != null) {
                ciclo.getCuerpo().accept(this);
            }
            //  Incremento
            if (ciclo.getIncremento() != null) {
                ciclo.getIncremento().accept(this);
            }
        } finally {
            contadorCiclos--;
            salirAmbito();
        }
    }

    @Override
    public void visitarRomper(RomperZ sentencia) {
        if (sentencia == null) {
            return;
        }
        if (contadorCiclos == 0 && contadorSwitch == 0) {
            gestorErrores.agregarError(
                    sentencia.getLinea(),
                    sentencia.getColumna(),
                    "La sentencia 'break' solamente puede utilizarse dentro de un ciclo o una sentencia 'switch'."
            );
        }
    }

    @Override
    public void visitarContinuar(ContinuarZ sentencia) {
        if (sentencia == null) {
            return;
        }
        if (contadorCiclos == 0) {
            gestorErrores.agregarError(
                    sentencia.getLinea(),
                    sentencia.getColumna(),
                    "La sentencia 'continue' solamente puede utilizarse dentro de un ciclo."
            );
        }
    }

    @Override
    public void visitarRetorno(RetornoZ sentencia) {

        if (sentencia == null) {
            return;
        }

        ExpresionZ expresion = sentencia.getExpresion();

        // Validar que return esté dentro de un método o constructor
        if (!dentroMetodoActual && !dentroConstructorActual) {
            agregarError(
                    sentencia.getLinea(),
                    sentencia.getColumna(),
                    "La sentencia 'return' solamente puede utilizarse dentro de un método o constructor."
            );
            return;
        }

        // Validar return sin expresión
        if (expresion == null) {

            // Un método no void debe retornar un valor
            if (dentroMetodoActual && !metodoVoidActual) {
                agregarError(
                        sentencia.getLinea(),
                        sentencia.getColumna(),
                        "Un método que retorna '" + tipoRetornoActual.getNombreCompleto()
                        + "' debe retornar un valor."
                );
            }

            return;
        }

        // Analizar la expresión retornada
        TipoSemanticoZ tipoValor = analizarExpresion(expresion);

        if (tipoValor == null) {
            return;
        }

        // Un constructor no puede retornar valores
        if (dentroConstructorActual) {
            agregarError(
                    sentencia.getLinea(),
                    sentencia.getColumna(),
                    "Un constructor no puede retornar un valor."
            );
            return;
        }

        // Un método void no puede retornar valores
        if (metodoVoidActual) {
            agregarError(
                    sentencia.getLinea(),
                    sentencia.getColumna(),
                    "Un método 'void' no puede retornar un valor."
            );
            return;
        }

        // Validar compatibilidad entre el tipo esperado y el retornado
        if (!tiposCompatiblesAsignacion(tipoRetornoActual, tipoValor)) {
            agregarError(
                    sentencia.getLinea(),
                    sentencia.getColumna(),
                    "El valor retornado debe ser de tipo '"
                    + tipoRetornoActual.getNombreCompleto()
                    + "', pero se obtuvo '"
                    + tipoValor.getNombreCompleto()
                    + "'."
            );
        }
    }

    @Override
    public void visitarSwitch(SwitchZ sentencia) {
        if (sentencia == null) {
            return;
        }
        // Analizar la expresión del SWITCH
        TipoSemanticoZ tipoExpresion = analizarExpresion(sentencia.getExpresion());
        boolean tipoValido = false;
        // Validar que el tipo sea int, char o String
        if (tipoExpresion != null) {
            String nombreTipo = tipoExpresion.getNombre();
            tipoValido = tipoExpresion.getDimensiones() == 0
                    && (nombreTipo.equals("int")
                    || nombreTipo.equals("char")
                    || nombreTipo.equals("String"));

            if (!tipoValido) {
                agregarError(
                        sentencia.getLinea(),
                        sentencia.getColumna(),
                        "La expresión de 'switch' debe ser de tipo 'int', 'char' o 'String', pero se obtuvo '"
                        + tipoExpresion.getNombreCompleto() + "'."
                );
            }
        }

        // Guardar los contextos anteriores para permitir SWITCH anidados
        TipoSemanticoZ tipoAnterior = tipoSwitchActual;
        Set<Object> valoresAnteriores = valoresCaseActuales;

        // Establecer los contextos del SWITCH actual
        tipoSwitchActual = tipoValido ? tipoExpresion : null;
        valoresCaseActuales = new HashSet<>();
        entrarAmbitoUnico("SWITCH");
        contadorSwitch++;
        try {
            // Analizar los CASE
            if (sentencia.getCasos() != null) {
                for (CasoZ caso : sentencia.getCasos()) {
                    if (caso != null) {
                        caso.accept(this);
                    }
                }
            }
            // Analizar DEFAULT
            if (sentencia.getDefecto() != null) {
                sentencia.getDefecto().accept(this);
            }
        } finally {
            contadorSwitch--;
            tipoSwitchActual = tipoAnterior;
            valoresCaseActuales = valoresAnteriores;
            salirAmbito();
        }
    }

    @Override
    public void visitarCaso(CasoZ caso) {

        if (caso == null) {
            return;
        }
        // Analizar el valor del CASE
        TipoSemanticoZ tipoCaso = analizarExpresion(caso.getValor());
        if (tipoCaso != null && tipoSwitchActual != null) {
            if (!tipoSwitchActual.equals(tipoCaso)) {
                agregarError(
                        caso.getLinea(),
                        caso.getColumna(),
                        "El valor del 'case' debe ser de tipo '"
                        + tipoSwitchActual.getNombreCompleto()
                        + "', pero se obtuvo '"
                        + tipoCaso.getNombreCompleto() + "'."
                );
            } else if (caso.getValor() instanceof LiteralZ literal) {
                Object valor = literal.getValor();
                if (!valoresCaseActuales.add(valor)) {
                    agregarError(
                            caso.getLinea(),
                            caso.getColumna(),
                            "El valor '" + valor
                            + "' está duplicado en 'switch'."
                    );
                }
            }
        }
        // Analizar las instrucciones del CASE
        if (caso.getBloque() != null) {
            entrarAmbitoUnico("CASE");
            try {
                caso.getBloque().accept(this);
            } finally {
                salirAmbito();
            }
        }
        // Validar BREAK si existe
        if (caso.getRomper() != null) {
            caso.getRomper().accept(this);
        }
    }

    @Override
    public void visitarDefault(DefaultZ defecto) {
    }

}
