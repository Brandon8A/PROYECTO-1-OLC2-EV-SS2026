/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.AtributoClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ImportacionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.MiembroClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.PaqueteZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.ProgramaZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.ExpresionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.IdentificadorZ;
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
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.InstruccionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionArregloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionObjetoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.declaracion.DeclaracionVariableZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ConstructorZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.FuncionZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.ParametroZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion.funcion_especial.ImprimirZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.entorno.EntornoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.errores.GestorErroresSemanticosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.SimboloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.TablaSimbolosZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TablaTiposZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ;
import java.util.ArrayList;
import java.util.List;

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
    }

    // INICIAR UN NUEVO ANALISIS
    public void iniciarAnalisis(ProgramaZ programa) {

        this.raiz = programa;

        inicializarComponentes();//Reinicio de valores de la clase

        if (programa == null) {
            agregarError(0, 0, "No se proporcionó un programa para analizar.");
            return;
        }

        programa.accept(this);
    }

    // CREAR Y ENTRAR A UN NUEVO AMBITO
    public void entrarAmbito(String nombre) {
        entornoActual = entornoActual.crearHijo(nombre);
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

        // Recorrer la clase principal
        if (programa.getClase() != null) {

            programa.getClase().accept(this);

        } else {

            agregarError(
                    programa.getLinea(),
                    programa.getColumna(),
                    "El programa no contiene una clase principal."
            );
        }
    }

    @Override
    public void visitarPaquete(PaqueteZ paquete) {

        // Pendiente de realizar.
    }

    @Override
    public void visitarImportacion(ImportacionZ importacion) {

        // PEndiente
    }

    @Override
    public void visitarClase(ClaseZ clase) {

        // Registrar el tipo de la clase
        boolean tipoRegistrado = tablaTipos.registrarTipo(clase.getNombre(), false);

        if (!tipoRegistrado) {
            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "El tipo '" + clase.getNombre() + "' ya existe."
            );
            return;
        }

        //Crear el símbolo de la clase
        SimboloZ simboloClase = new SimboloZ(
                clase.getNombre(),
                SimboloZ.Categoria.CLASE,
                null,
                entornoGlobal.getIdentificador(),
                "PUBLIC"
        );

        String claseAnterior = claseActual;
        claseActual = clase.getNombre();
        simboloClase.setClasePadre(clase.getClasePadre());

        // Registrar el símbolo
        if (!entornoGlobal.registrarSimbolo(simboloClase)) {

            agregarError(
                    clase.getLinea(),
                    clase.getColumna(),
                    "La clase '" + clase.getNombre()
                    + "' ya está declarada."
            );

            return;
        }

        // Entrar al ámbito de la clase
        entrarAmbito(clase.getNombre());

        try {

            // Recorrer los miembros de la clase
            if (clase.getMiembros() != null) {

                for (MiembroClaseZ miembro : clase.getMiembros()) {

                    if (miembro != null) {
                        miembro.accept(this);
                    }
                }
            }

        } finally {

            //Garantizamos que salga del ámbito de la clase
            salirAmbito();
            claseActual = claseAnterior;
        }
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

        registrarDeclaracion(
                declaracion.getLinea(),
                declaracion.getColumna(),
                declaracion.getTipo(),
                declaracion.getNombre(),
                0
        );
    }

    @Override
    public void visitarDeclaracionArreglo(DeclaracionArregloZ declaracion) {

        registrarDeclaracion(
                declaracion.getLinea(),
                declaracion.getColumna(),
                declaracion.getTipo(),
                declaracion.getNombre(),
                declaracion.getDimensiones()
        );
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

        // Crear un ámbito independiente usando su firma
        entrarAmbito(simboloConstructor.getFirma());

        boolean contextoAnterior = dentroDeInstancia;
        dentroDeInstancia = true;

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

            // Analizar cuerpo del método
            if (funcion.getCuerpo() != null) {
                funcion.getCuerpo().accept(this);
            }

        } finally {
            dentroDeInstancia = contextoAnterior;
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

        // Identificar si la expresión base es this.
        if (acceso.getBase() instanceof IdentificadorZ identificador && identificador.getNombre().equals("this")) {

            // Validar el contexto de instancia.
            if (!dentroDeInstancia || claseActual == null) {
                agregarError(
                        acceso.getLinea(),
                        acceso.getColumna(),
                        "'this' solamente puede utilizarse "
                        + "dentro de constructores y métodos de instancia."
                );
                tipoExpresionActual = null;
                return;
            }

            // Obtener el ámbito de la clase actual.
            String ambitoClase = entornoGlobal.getIdentificador() + "." + claseActual;

            TipoSemanticoZ tipoResultado = tablaTipos.obtenerTipo(claseActual);

            // Resolver los accesos encadenados.
            if (acceso.getAccesos() != null) {
                for (AccesoZ accesoActual : acceso.getAccesos()) {
                    if (accesoActual instanceof AccesoPropiedadZ propiedad) {
                        List<SimboloZ> encontrados = tablaSimbolos.buscarPorCategoria(
                                propiedad.getNombre(),
                                ambitoClase,
                                SimboloZ.Categoria.ATRIBUTO
                        );
                        if (encontrados.isEmpty()) {
                            agregarError(
                                    propiedad.getLinea(),
                                    propiedad.getColumna(),
                                    "El atributo '" + propiedad.getNombre()
                                    + "' no existe en la clase '"
                                    + claseActual + "'."
                            );
                            tipoExpresionActual = null;
                            return;
                        }
                        tipoResultado = encontrados.get(0).getTipo();
                    } else {
                        // Otros tipos de acceso se implementarán después.
                        agregarError(
                                accesoActual.getLinea(),
                                accesoActual.getColumna(),
                                "Este tipo de acceso todavía no está implementado."
                        );
                        tipoExpresionActual = null;
                        return;
                    }
                }
            }
            tipoExpresionActual = tipoResultado;
            return;
        }

        // Comportamiento anterior para otras expresiones base.
        TipoSemanticoZ tipoBase = analizarExpresion(acceso.getBase());

        if (tipoBase == null) {
            tipoExpresionActual = null;
            return;
        }

        if (acceso.getAccesos() == null || acceso.getAccesos().isEmpty()) {
            tipoExpresionActual = tipoBase;
            return;
        }

        agregarError(
                acceso.getLinea(),
                acceso.getColumna(),
                "No se ha implementado todavía la resolución "
                + "de accesos a propiedades, índices y métodos."
        );

        tipoExpresionActual = null;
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
    public void visitarInstanciaObjeto(InstanciaObjetoZ instancia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
