/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide.editorCodigo;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.*;
import javax.swing.text.*;

/**
 *
 * @author brandon
 */
public class PanelOtrasVistas extends JPanel {

    private final JTextPane areaCodigo;
    private final JTextArea areaNumerosLinea;
    private final JTextField campoBuscar;
    private final JLabel etiquetaCoincidencias;
    private final JButton btnGuardar;

    private final JTextArea areaConsola;
    private final JTextField campoComandoConsola;
    private final JTextArea areaErrores;

    private final List<Integer> indicesCoincidencias = new ArrayList<>();
    private int indiceActual = -1;

    private ResaltadorCodigo resaltadorCodigo;
    private boolean aplicandoEstilos = false;

    private Runnable onGuardarArchivo;
    private Consumer<String> onComandoConsola;

    private static final Color COLOR_COINCIDENCIA = new Color(255, 235, 130);
    private static final Color COLOR_COINCIDENCIA_ACTUAL = new Color(255, 175, 65);

    public PanelOtrasVistas() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        areaCodigo = new JTextPane();
        areaCodigo.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaCodigo.setBackground(Color.WHITE);
        areaCodigo.setForeground(new Color(35, 38, 42));
        areaCodigo.setCaretColor(new Color(35, 38, 42));
        areaCodigo.setMargin(new Insets(8, 10, 8, 10));

        areaNumerosLinea = new JTextArea("1");
        areaNumerosLinea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaNumerosLinea.setEditable(false);
        areaNumerosLinea.setFocusable(false);
        areaNumerosLinea.setBackground(new Color(246, 248, 250));
        areaNumerosLinea.setForeground(new Color(130, 136, 145));
        areaNumerosLinea.setBorder(new EmptyBorder(8, 10, 8, 10));

        campoBuscar = new JTextField(18);
        campoBuscar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        etiquetaCoincidencias = new JLabel("0 de 0");
        etiquetaCoincidencias.setFont(new Font("SansSerif", Font.PLAIN, 12));
        etiquetaCoincidencias.setForeground(new Color(95, 102, 110));

        btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnGuardar.setFocusPainted(false);

        areaConsola = new JTextArea();
        areaConsola.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaConsola.setEditable(false);
        areaConsola.setBackground(new Color(24, 26, 29));
        areaConsola.setForeground(new Color(225, 228, 232));
        areaConsola.setCaretColor(Color.WHITE);
        areaConsola.setBorder(new EmptyBorder(8, 10, 8, 10));

        campoComandoConsola = new JTextField();
        campoComandoConsola.setFont(new Font("Monospaced", Font.PLAIN, 13));
        campoComandoConsola.setBackground(new Color(32, 35, 39));
        campoComandoConsola.setForeground(Color.WHITE);
        campoComandoConsola.setCaretColor(Color.WHITE);
        campoComandoConsola.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(55, 60, 66)),
                new EmptyBorder(6, 10, 6, 10)
        ));

        areaErrores = new JTextArea("No hay errores registrados.");
        areaErrores.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaErrores.setEditable(false);
        areaErrores.setBackground(new Color(252, 250, 250));
        areaErrores.setForeground(new Color(160, 35, 35));
        areaErrores.setBorder(new EmptyBorder(8, 10, 8, 10));

        JPanel panelSuperior = crearBarraSuperior();
        JScrollPane scrollEditor = crearScrollEditor();
        JTabbedPane pestanasInferiores = crearPestanasInferiores();

        JPanel panelEditorCompleto = new JPanel(new BorderLayout());
        panelEditorCompleto.setBackground(Color.WHITE);
        panelEditorCompleto.add(panelSuperior, BorderLayout.NORTH);
        panelEditorCompleto.add(scrollEditor, BorderLayout.CENTER);

        JSplitPane splitVertical = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                panelEditorCompleto,
                pestanasInferiores
        );
        splitVertical.setResizeWeight(0.72);
        splitVertical.setDividerLocation(460);
        splitVertical.setDividerSize(6);
        splitVertical.setBorder(null);

        add(splitVertical, BorderLayout.CENTER);

        configurarListeners();
        escribirConsola("> Escribe 'ayuda', 'analizar' o 'limpiar'...");
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        barra.setBackground(new Color(248, 249, 250));
        barra.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 224, 228)));

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JButton btnAnterior = new JButton("▲");
        btnAnterior.setFont(new Font("SansSerif", Font.PLAIN, 10));
        btnAnterior.setFocusPainted(false);
        btnAnterior.setMargin(new Insets(2, 6, 2, 6));
        btnAnterior.addActionListener(e -> navegarCoincidencia(-1));

        JButton btnSiguiente = new JButton("▼");
        btnSiguiente.setFont(new Font("SansSerif", Font.PLAIN, 10));
        btnSiguiente.setFocusPainted(false);
        btnSiguiente.setMargin(new Insets(2, 6, 2, 6));
        btnSiguiente.addActionListener(e -> navegarCoincidencia(1));

        JButton btnLimpiarBusqueda = new JButton("✕");
        btnLimpiarBusqueda.setFont(new Font("SansSerif", Font.PLAIN, 11));
        btnLimpiarBusqueda.setFocusPainted(false);
        btnLimpiarBusqueda.setMargin(new Insets(2, 6, 2, 6));
        btnLimpiarBusqueda.addActionListener(e -> limpiarBusqueda());

        btnGuardar.addActionListener(e -> {
            if (onGuardarArchivo != null) {
                onGuardarArchivo.run();
            }
        });

        barra.add(lblBuscar);
        barra.add(campoBuscar);
        barra.add(btnAnterior);
        barra.add(btnSiguiente);
        barra.add(btnLimpiarBusqueda);
        barra.add(etiquetaCoincidencias);
        barra.add(Box.createHorizontalStrut(8));
        barra.add(btnGuardar);

        return barra;
    }

    private JScrollPane crearScrollEditor() {
        JScrollPane scroll = new JScrollPane(areaCodigo);
        scroll.setRowHeaderView(areaNumerosLinea);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    private JTabbedPane crearPestanasInferiores() {
        JPanel panelConsola = new JPanel(new BorderLayout());
        panelConsola.setBackground(new Color(24, 26, 29));

        JScrollPane scrollConsola = new JScrollPane(areaConsola);
        scrollConsola.setBorder(BorderFactory.createEmptyBorder());

        panelConsola.add(scrollConsola, BorderLayout.CENTER);
        panelConsola.add(campoComandoConsola, BorderLayout.SOUTH);

        JScrollPane scrollErrores = new JScrollPane(areaErrores);
        scrollErrores.setBorder(BorderFactory.createEmptyBorder());

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabs.addTab("Consola", panelConsola);
        tabs.addTab("Errores", scrollErrores);
        return tabs;
    }

    private void configurarListeners() {
        areaCodigo.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                onTextoModificado();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                onTextoModificado();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // Evitar recursión cuando se cambian atributos de estilo
            }
        });

        campoBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                actualizarBusqueda(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                actualizarBusqueda(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                actualizarBusqueda(true);
            }
        });

        campoBuscar.addActionListener(e -> navegarCoincidencia(1));

        campoComandoConsola.addActionListener(e -> {
            String cmd = campoComandoConsola.getText().trim();
            campoComandoConsola.setText("");
            if (cmd.isEmpty()) {
                return;
            }
            escribirConsola("> " + cmd);
            if (onComandoConsola != null) {
                onComandoConsola.accept(cmd);
            }
        });

        // Atajo Ctrl+S para guardar
        InputMap im = areaCodigo.getInputMap(JComponent.WHEN_FOCUSED);
        ActionMap am = areaCodigo.getActionMap();
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()), "guardarArchivo");
        am.put("guardarArchivo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (onGuardarArchivo != null) {
                    onGuardarArchivo.run();
                }
            }
        });
    }

    private void onTextoModificado() {
        actualizarNumerosLinea();
        if (!aplicandoEstilos) {
            aplicarResaltado();
        }
        actualizarBusqueda(false);
    }

    public void setResaltador(ResaltadorCodigo resaltador) {
        this.resaltadorCodigo = resaltador;
        aplicarResaltado();
    }

    public void aplicarResaltado() {
        if (resaltadorCodigo == null) {
            return;
        }
        aplicandoEstilos = true;
        try {
            resaltadorCodigo.aplicarColores(areaCodigo.getStyledDocument(), areaCodigo.getText());
        } finally {
            aplicandoEstilos = false;
        }
    }

    private void actualizarNumerosLinea() {
        String texto = areaCodigo.getText();
        int totalLineas = texto.isEmpty() ? 1 : texto.split("\n", -1).length;
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= totalLineas; i++) {
            sb.append(i);
            if (i < totalLineas) {
                sb.append("\n");
            }
        }
        areaNumerosLinea.setText(sb.toString());
    }

    private void actualizarBusqueda(boolean enfocarPrimera) {
        indicesCoincidencias.clear();
        indiceActual = -1;

        String termino = campoBuscar.getText();
        String contenido = areaCodigo.getText();

        if (termino == null || termino.isEmpty() || contenido == null || contenido.isEmpty()) {
            limpiarResaltadosBusqueda();
            etiquetaCoincidencias.setText("0 de 0");
            return;
        }

        String textoLower = contenido.toLowerCase();
        String terminoLower = termino.toLowerCase();

        int pos = 0;
        while ((pos = textoLower.indexOf(terminoLower, pos)) != -1) {
            indicesCoincidencias.add(pos);
            pos += termino.length();
        }

        if (indicesCoincidencias.isEmpty()) {
            limpiarResaltadosBusqueda();
            etiquetaCoincidencias.setText("0 de 0");
        } else {
            indiceActual = enfocarPrimera ? 0 : Math.min(0, indicesCoincidencias.size() - 1);
            pintarCoincidencias(termino.length(), enfocarPrimera);
        }
    }

    private void navegarCoincidencia(int delta) {
        if (indicesCoincidencias.isEmpty()) {
            return;
        }
        int total = indicesCoincidencias.size();
        indiceActual = (indiceActual + delta + total) % total;
        pintarCoincidencias(campoBuscar.getText().length(), true);
    }

    private void pintarCoincidencias(int longitudTermino, boolean moverCursor) {
        limpiarResaltadosBusqueda();
        Highlighter highlighter = areaCodigo.getHighlighter();

        for (int i = 0; i < indicesCoincidencias.size(); i++) {
            int inicio = indicesCoincidencias.get(i);
            int fin = Math.min(inicio + longitudTermino, areaCodigo.getDocument().getLength());
            Color colorFondo = (i == indiceActual) ? COLOR_COINCIDENCIA_ACTUAL : COLOR_COINCIDENCIA;
            try {
                highlighter.addHighlight(
                        inicio,
                        fin,
                        new DefaultHighlighter.DefaultHighlightPainter(colorFondo)
                );
            } catch (BadLocationException ignored) {
            }
        }

        etiquetaCoincidencias.setText((indiceActual + 1) + " de " + indicesCoincidencias.size());

        if (moverCursor && indiceActual >= 0 && indiceActual < indicesCoincidencias.size()) {
            int inicio = indicesCoincidencias.get(indiceActual);
            int fin = Math.min(inicio + longitudTermino, areaCodigo.getDocument().getLength());
            areaCodigo.requestFocusInWindow();
            areaCodigo.select(inicio, fin);
        }
    }

    private void limpiarResaltadosBusqueda() {
        Highlighter highlighter = areaCodigo.getHighlighter();
        Highlighter.Highlight[] highlights = highlighter.getHighlights();
        for (Highlighter.Highlight h : highlights) {
            if (h.getPainter() instanceof DefaultHighlighter.DefaultHighlightPainter) {
                highlighter.removeHighlight(h);
            }
        }
    }

    private void limpiarBusqueda() {
        campoBuscar.setText("");
        limpiarResaltadosBusqueda();
        indicesCoincidencias.clear();
        indiceActual = -1;
        etiquetaCoincidencias.setText("0 de 0");
    }

    public String getCodigo() {
        return areaCodigo.getText();
    }

    public void setCodigo(String codigo) {
        aplicandoEstilos = true;
        try {
            areaCodigo.setText(codigo != null ? codigo : "");
            areaCodigo.setCaretPosition(0);
        } finally {
            aplicandoEstilos = false;
        }
        actualizarNumerosLinea();
        aplicarResaltado();
        actualizarBusqueda(false);
    }

    public void escribirConsola(String mensaje) {
        if (areaConsola.getText().isEmpty()) {
            areaConsola.setText(mensaje);
        } else {
            areaConsola.append("\n" + mensaje);
        }
        areaConsola.setCaretPosition(areaConsola.getDocument().getLength());
    }

    public void limpiarConsola() {
        areaConsola.setText("");
    }

    public void setErrores(String textoErrores) {
        areaErrores.setText(textoErrores != null ? textoErrores : "");
        areaErrores.setCaretPosition(0);
    }

    public void setOnGuardarArchivo(Runnable onGuardarArchivo) {
        this.onGuardarArchivo = onGuardarArchivo;
    }

    public void setOnComandoConsola(Consumer<String> onComandoConsola) {
        this.onComandoConsola = onComandoConsola;
    }
}
