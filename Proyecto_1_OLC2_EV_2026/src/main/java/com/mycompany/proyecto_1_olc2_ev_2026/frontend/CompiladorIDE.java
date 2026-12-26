/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend;

import com.mycompany.pig_latin.PigLatinLexer;
import com.mycompany.pig_latin.PigLatinParser;
import com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide.editorCodigo.PanelOtrasVistas;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.ASTBuilderPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.pig_latin.ProgramaPigLatin;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.vista.ASTGraphviz;
import com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide.*;
import com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide.editorCodigo.ResaltadorCodigo;
import com.mycompany.zetariano.ZetarianoLexer;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import javax.swing.*;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.gui.TreeViewer;

/**
 *
 * @author brandon
 */
public class CompiladorIDE extends JFrame {

    private final PanelArbolCarpetas panelArbol;
    private final PanelOtrasVistas panelOtrasVistas;
    private final PanelTablas panelTablaSimbolos;
    private final PanelCodigoC panelCodigoC;
    private final PanelC3D panelC3D;
    private final PanelAST panelAST;
    private final JTabbedPane pestanasDerecha;
    private java.io.File archivoAbiertoActual;

    public CompiladorIDE() {
        setTitle("IDE Compilador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 760);
        setLocationRelativeTo(null);

        panelArbol = new PanelArbolCarpetas();
        panelOtrasVistas = new PanelOtrasVistas();
        panelTablaSimbolos = new PanelTablas();
        panelCodigoC = new PanelCodigoC();
        panelC3D = new PanelC3D();
        panelAST = new PanelAST();

        pestanasDerecha = new JTabbedPane();
        pestanasDerecha.setFont(new Font("SansSerif", Font.PLAIN, 12));
        pestanasDerecha.addTab("Tabla Símbolos", panelTablaSimbolos);
        pestanasDerecha.addTab("Código C", panelCodigoC);
        pestanasDerecha.addTab("C3D", panelC3D);
        pestanasDerecha.addTab("AST", panelAST);
        pestanasDerecha.setSelectedIndex(3);

        configurarMenuPestanaAST();
        configurarEventos();
        setJMenuBar(crearMenuBar());

        JSplitPane splitSuperior = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                panelArbol,
                crearSplitEditorDerecha()
        );
        splitSuperior.setResizeWeight(0.18);
        splitSuperior.setDividerLocation(220);
        splitSuperior.setDividerSize(6);
        splitSuperior.setBorder(null);

        add(splitSuperior, BorderLayout.CENTER);
    }

    private JSplitPane crearSplitEditorDerecha() {
        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                panelOtrasVistas,
                pestanasDerecha
        );
        split.setResizeWeight(0.62);
        split.setDividerSize(6);
        split.setBorder(null);
        return split;
    }

    private void configurarMenuPestanaAST() {
        int indiceAST = pestanasDerecha.indexOfTab("AST");
        pestanasDerecha.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int tabIndex = pestanasDerecha.indexAtLocation(e.getX(), e.getY());
                if (tabIndex == indiceAST) {
                    pestanasDerecha.setSelectedIndex(indiceAST);
                    Rectangle rect = pestanasDerecha.getBoundsAt(indiceAST);
                    int menuX = (rect != null) ? rect.x : e.getX();
                    int menuY = (rect != null) ? rect.y + rect.height : e.getY();
                    panelAST.mostrarMenuEnPestana(pestanasDerecha, menuX, menuY);
                }
            }
        });
    }

    private void configurarEventos() {
        panelArbol.setOnArchivoSeleccionado(this::cargarArchivoEnEditor);
        panelOtrasVistas.setOnGuardarArchivo(this::guardarArchivoActual);

        panelOtrasVistas.setOnComandoConsola(cmd -> {
            switch (cmd) {
                case "ayuda" ->
                    panelOtrasVistas.escribirConsola("Comandos disponibles: ayuda, analizar, limpiar");
                case "analizar" ->
                    ejecutarAnalisis();
                case "limpiar" ->
                    panelOtrasVistas.limpiarConsola();
                default ->
                    panelOtrasVistas.escribirConsola("Comando no reconocido: '" + cmd + "'. Escribe 'ayuda'.");
            }
        });

        panelArbol.setOnEventoArbol(mensaje
                -> panelOtrasVistas.escribirConsola(mensaje)
        );
    }

    private void cargarArchivoEnEditor(java.io.File archivo) {
        try {
            String contenido = java.nio.file.Files.readString(archivo.toPath(), java.nio.charset.StandardCharsets.UTF_8);
            archivoAbiertoActual = archivo;
            panelOtrasVistas.setCodigo(contenido);
            panelOtrasVistas.escribirConsola("Archivo cargado: " + archivo.getName());
            panelOtrasVistas.setResaltador(new ResaltadorCodigo(ZetarianoLexer::new));
        } catch (java.io.IOException ex) {
            panelOtrasVistas.escribirConsola("Error al leer '" + archivo.getName() + "': " + ex.getMessage());
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo leer el archivo:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void guardarArchivoActual() {
        if (archivoAbiertoActual == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un archivo del árbol antes de guardar.",
                    "Aviso",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        try {
            java.nio.file.Files.writeString(
                    archivoAbiertoActual.toPath(),
                    panelOtrasVistas.getCodigo(),
                    java.nio.charset.StandardCharsets.UTF_8
            );
            panelOtrasVistas.escribirConsola("Cambios guardados en: " + archivoAbiertoActual.getName());
        } catch (java.io.IOException ex) {
            panelOtrasVistas.escribirConsola("Error al guardar '" + archivoAbiertoActual.getName() + "': " + ex.getMessage());
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo guardar el archivo:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private JMenuBar crearMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(245, 245, 245));
        menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(215, 215, 215)));

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));
        menuArchivo.add(itemSalir);

        JMenu menuAnalizar = new JMenu("Analizar");
        JMenuItem itemCompilar = new JMenuItem("Compilar / Analizar");
        itemCompilar.addActionListener(e -> ejecutarAnalisis());
        JMenuItem itemLimpiar = new JMenuItem("Limpiar consola");
        itemLimpiar.addActionListener(e -> panelOtrasVistas.limpiarConsola());
        menuAnalizar.add(itemCompilar);
        menuAnalizar.add(itemLimpiar);

        menuBar.add(menuArchivo);
        menuBar.add(menuAnalizar);
        return menuBar;
    }

    private void ejecutarAnalisis() {
        String codigo = panelOtrasVistas.getCodigo();
        System.out.println(codigo);
        panelOtrasVistas.setErrores("No hay errores registrados.");
        panelOtrasVistas.escribirConsola("Iniciando análisis...");

        System.out.println("Metodo ejecutar ANALISIS");

        CharStream entrada = CharStreams.fromString(codigo);

        PigLatinLexer lexer = new PigLatinLexer(entrada);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        PigLatinParser parser = new PigLatinParser(tokens);

        StringBuilder errores = new StringBuilder();
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                    int line, int charPositionInLine, String msg,
                    RecognitionException e) {
                errores.append("Línea ")
                        .append(line)
                        .append(":")
                        .append(charPositionInLine)
                        .append(" - ")
                        .append(msg)
                        .append("\n");
            }
        });

        ParseTree arbol = parser.programa();

        if (parser.getNumberOfSyntaxErrors() > 0) {
            panelOtrasVistas.setErrores(errores.toString());
            panelOtrasVistas.escribirConsola("Errores sintácticos: " + parser.getNumberOfSyntaxErrors());
            return;
        }

        // CONSTRUCCION DEL AST PROPIO DE PIGLATIN
        panelOtrasVistas.escribirConsola("Construyendo AST...");

        ASTBuilderPigLatin builder = new ASTBuilderPigLatin();

        ProgramaPigLatin programa = (ProgramaPigLatin) builder.visit(arbol);

        if (programa == null) {
            panelOtrasVistas.escribirConsola("No fue posible construir el AST.");
            return;
        }

        // GENERACION DEL ARCHIVO DOT
        ASTGraphviz graphviz = new ASTGraphviz();

        Path rutaAST = guardarArbol(
                graphviz,
                programa,
                "arbol_piglatin.dot"
        );

        if (rutaAST == null) {
            panelOtrasVistas.escribirConsola("No se pudo generar el AST.");
            return;
        }

        // MOSTRAR EL AST EN LA INTERFAZ
        panelAST.seleccionarTipoAST(PanelAST.TipoAST.AST_PIGLATIN);

        // Seleccionar automáticamente la pestaña AST
        pestanasDerecha.setSelectedComponent(panelAST);

        panelOtrasVistas.escribirConsola("AST de PigLatin generado y mostrado correctamente.");

        //  Representación en texto del árbol sintáctico
        String arbolTexto = arbol.toStringTree(parser);
        System.out.println("AST / ParseTree:\n" + arbolTexto);
        panelOtrasVistas.escribirConsola("Árbol sintáctico generado correctamente.");

        // Ventana grafica de ANTLR para inspeccionar el ast
        SwingUtilities.invokeLater(() -> {
            TreeViewer visor = new TreeViewer(Arrays.asList(parser.getRuleNames()), arbol);
            visor.setScale(1.2);

            JFrame frameVisor = new JFrame("Árbol Sintáctico - PigLatin");
            frameVisor.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frameVisor.add(new JScrollPane(visor));
            frameVisor.setSize(850, 600);
            frameVisor.setLocationRelativeTo(this);
            frameVisor.setVisible(true);
        });
    }

    private Path guardarArbol(ASTGraphviz graphviz, ASTNodo raiz, String nombreArchivo) {
        if (raiz == null) {
            panelOtrasVistas.escribirConsola("No se puede generar " + nombreArchivo + ": la raíz del AST es nula.");
            return null;
        }

        try {
            Path directorio = Path.of("arboles_ast");
            Files.createDirectories(directorio);
            Path ruta = directorio.resolve(nombreArchivo);
            graphviz.guardarDot(raiz, ruta);
            panelOtrasVistas.escribirConsola("Archivo " + ruta + " generado correctamente.");
            return ruta;
        } catch (IOException e) {
            panelOtrasVistas.escribirConsola("Error al generar " + nombreArchivo + ": " + e.getMessage());
            return null;
        }
    }

    public void iniciarVisual() {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                System.out.println("Error en archivo CompiladorIDE.java: " + ignored.getMessage());
            }
            setLocationRelativeTo(null);
            setVisible(true);
        });
    }
}
