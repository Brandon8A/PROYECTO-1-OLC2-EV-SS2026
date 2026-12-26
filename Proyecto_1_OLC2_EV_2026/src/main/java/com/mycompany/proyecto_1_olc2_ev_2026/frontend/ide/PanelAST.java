/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class PanelAST extends JPanel {

    public enum TipoAST {
        AST_GENERAL("AST Y", "arbol_y.dot", "arbol_y.png"),
        AST_ZETARIANO("AST Zetariano", "arbol_zetariano.dot", "arbol_zetariano.png"),
        AST_PIGLATIN("AST PigLatin", "arbol_piglatin.dot", "arbol_piglatin.png");
        
        private final String etiqueta;
        private final String nombreDot;
        private final String nombrePng;

        TipoAST(String etiqueta, String nombreDot, String nombrePng) {
            this.etiqueta = etiqueta;
            this.nombreDot = nombreDot;
            this.nombrePng = nombrePng;
        }

        public String getEtiqueta() {
            return etiqueta;
        }

        public String getNombreDot() {
            return nombreDot;
        }

        public String getNombrePng() {
            return nombrePng;
        }
    }

    private final JLabel lblEstado;
    private final JLabel lblImagen;
    private final JScrollPane scrollImagen;
    private final JComboBox<TipoAST> comboTipoAST;

    private BufferedImage imagenOriginal;
    private double factorZoom = 1.0;

    public PanelAST() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        lblEstado = new JLabel("Selecciona o genera un AST para visualizar.");
        lblEstado.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblEstado.setForeground(new Color(80, 85, 92));

        lblImagen = new JLabel();
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setVerticalAlignment(SwingConstants.CENTER);

        scrollImagen = new JScrollPane(lblImagen);
        scrollImagen.setBorder(BorderFactory.createEmptyBorder());
        scrollImagen.getVerticalScrollBar().setUnitIncrement(18);
        scrollImagen.getHorizontalScrollBar().setUnitIncrement(18);
        scrollImagen.getViewport().setBackground(Color.WHITE);

        comboTipoAST = new JComboBox<>(TipoAST.values());
        comboTipoAST.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel item = new JLabel(value != null ? value.getEtiqueta() : "");
            item.setBorder(new EmptyBorder(4, 8, 4, 8));
            if (isSelected) {
                item.setOpaque(true);
                item.setBackground(list.getSelectionBackground());
                item.setForeground(list.getSelectionForeground());
            }
            return item;
        });
        comboTipoAST.addActionListener(e -> {
            TipoAST seleccionado = (TipoAST) comboTipoAST.getSelectedItem();
            if (seleccionado != null) {
                cargarAST(seleccionado);
            }
        });

        add(crearBarraSuperior(), BorderLayout.NORTH);
        add(scrollImagen, BorderLayout.CENTER);
        add(crearBarraInferior(), BorderLayout.SOUTH);

        cargarAST(TipoAST.AST_ZETARIANO);
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        barra.setBackground(new Color(248, 249, 250));
        barra.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 224, 228)));

        JLabel lblSelector = new JLabel("Árbol:");
        lblSelector.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnActualizar.setFocusPainted(false);
        btnActualizar.addActionListener(e -> {
            TipoAST actual = (TipoAST) comboTipoAST.getSelectedItem();
            if (actual != null) {
                cargarAST(actual);
            }
        });

        JButton btnZoomMenos = new JButton("-");
        btnZoomMenos.setFocusPainted(false);
        btnZoomMenos.addActionListener(e -> cambiarZoom(-0.2));

        JButton btnZoomReset = new JButton("100%");
        btnZoomReset.setFocusPainted(false);
        btnZoomReset.addActionListener(e -> {
            factorZoom = 1.0;
            aplicarZoom();
        });

        JButton btnZoomMas = new JButton("+");
        btnZoomMas.setFocusPainted(false);
        btnZoomMas.addActionListener(e -> cambiarZoom(0.2));

        barra.add(lblSelector);
        barra.add(comboTipoAST);
        barra.add(btnActualizar);
        barra.add(Box.createHorizontalStrut(12));
        barra.add(btnZoomMenos);
        barra.add(btnZoomReset);
        barra.add(btnZoomMas);

        return barra;
    }

    private JPanel crearBarraInferior() {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        barra.setBackground(new Color(248, 249, 250));
        barra.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 224, 228)));
        barra.add(lblEstado);
        return barra;
    }

    public void seleccionarTipoAST(TipoAST tipo) {
        if (tipo != null) {
            comboTipoAST.setSelectedItem(tipo);
            cargarAST(tipo);
        }
    }

    public void cargarAST(TipoAST tipo) {
        Path rutaDot = resolverArchivoEnArbolesAST(tipo.getNombreDot());
        if (rutaDot == null || !Files.exists(rutaDot)) {
            imagenOriginal = null;
            lblImagen.setIcon(null);
            lblImagen.setText("No se encontró " + tipo.getNombreDot() + " en arboles_ast/");
            lblEstado.setText("Archivo no encontrado: arboles_ast/" + tipo.getNombreDot());
            return;
        }

        Path rutaPng = rutaDot.getParent().resolve(tipo.getNombrePng());
        lblEstado.setText("Renderizando " + rutaDot.getFileName() + " con Graphviz...");

        SwingWorker<BufferedImage, Void> worker = new SwingWorker<>() {
            @Override
            protected BufferedImage doInBackground() throws Exception {
                byte[] pngBytes = ejecutarDotAPng(rutaDot, rutaPng);
                try (ByteArrayInputStream bais = new ByteArrayInputStream(pngBytes)) {
                    return ImageIO.read(bais);
                }
            }

            @Override
            protected void done() {
                try {
                    BufferedImage img = get();
                    if (img != null) {
                        imagenOriginal = img;
                        factorZoom = 1.0;
                        lblImagen.setText(null);
                        aplicarZoom();
                        lblEstado.setText("Mostrando: " + rutaDot.getFileName()
                                + " (" + img.getWidth() + "x" + img.getHeight() + " px)");
                    } else {
                        imagenOriginal = null;
                        lblImagen.setIcon(null);
                        lblImagen.setText("No se pudo decodificar la imagen generada.");
                        lblEstado.setText("Error al leer la imagen de " + rutaDot.getFileName());
                    }
                } catch (Exception ex) {
                    imagenOriginal = null;
                    lblImagen.setIcon(null);
                    lblImagen.setText("Error al ejecutar Graphviz ('dot'): " + ex.getMessage());
                    lblEstado.setText("Verifica que 'dot' esté instalado y en el PATH.");
                }
            }
        };

        worker.execute();
    }

    private byte[] ejecutarDotAPng(Path rutaDot, Path rutaPngSalida) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(
                "dot",
                "-Tpng",
                rutaDot.toAbsolutePath().toString()
        );
        pb.redirectErrorStream(false);

        Process proceso = pb.start();

        byte[] salidaBytes;
        try (InputStream is = proceso.getInputStream(); ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int leidos;
            while ((leidos = is.read(buffer)) != -1) {
                baos.write(buffer, 0, leidos);
            }
            salidaBytes = baos.toByteArray();
        }

        String erroresDot = new String(proceso.getErrorStream().readAllBytes());
        int codigoSalida = proceso.waitFor();

        if (codigoSalida != 0) {
            throw new IOException("dot terminó con código " + codigoSalida + ": " + erroresDot);
        }

        // Guarda también una copia PNG junto al .dot por si deseas abrirla externamente
        Files.write(rutaPngSalida, salidaBytes);
        return salidaBytes;
    }

    private Path resolverArchivoEnArbolesAST(String nombreArchivo) {
        Path candidatoDirecto = Path.of("arboles_ast", nombreArchivo);
        if (Files.exists(candidatoDirecto)) {
            return candidatoDirecto;
        }

        Path candidatoPadre = Path.of("..", "arboles_ast", nombreArchivo);
        if (Files.exists(candidatoPadre)) {
            return candidatoPadre;
        }

        return candidatoDirecto;
    }

    private void cambiarZoom(double delta) {
        if (imagenOriginal == null) {
            return;
        }
        factorZoom = Math.max(0.2, Math.min(3.0, factorZoom + delta));
        aplicarZoom();
    }

    private void aplicarZoom() {
        if (imagenOriginal == null) {
            return;
        }

        int ancho = Math.max(1, (int) Math.round(imagenOriginal.getWidth() * factorZoom));
        int alto = Math.max(1, (int) Math.round(imagenOriginal.getHeight() * factorZoom));

        Image escalada = imagenOriginal.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        lblImagen.setIcon(new ImageIcon(escalada));
        lblImagen.revalidate();
        lblImagen.repaint();
    }

    public void mostrarMenuEnPestana(Component invocador, int x, int y) {
        JPopupMenu menu = new JPopupMenu();

        for (TipoAST tipo : TipoAST.values()) {
            JMenuItem item = new JMenuItem(tipo.getEtiqueta());
            if (tipo == comboTipoAST.getSelectedItem()) {
                item.setFont(item.getFont().deriveFont(Font.BOLD));
            }
            item.addActionListener(e -> seleccionarTipoAST(tipo));
            menu.add(item);
        }

        menu.show(invocador, x, y);
    }
}
