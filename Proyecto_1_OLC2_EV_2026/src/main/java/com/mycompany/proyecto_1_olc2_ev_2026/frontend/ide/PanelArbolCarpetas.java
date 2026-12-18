/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.*;

/**
 *
 * @author brandon
 */
public class PanelArbolCarpetas extends JPanel {

    private final JTree arbolTrabajo;
    private final DefaultTreeModel modeloArbol;
    private DefaultMutableTreeNode raiz;
    private File carpetaRaizActual;
    private Consumer<File> onArchivoSeleccionado;
    private Consumer<String> onEventoArbol;

    private int hoverRow = -1;

    public PanelArbolCarpetas() {
        setLayout(new BorderLayout());
        setOpaque(false);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(65, 68, 72)));

        // Cabecera
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(8, 12, 8, 10));

        JLabel titulo = new JLabel("Árbol de Trabajo");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        botones.setOpaque(false);

        JButton btnAbrirCarpeta = new JButton("Abrir");
        btnAbrirCarpeta.setToolTipText("Abrir otra carpeta desde el equipo");
        btnAbrirCarpeta.setFont(new Font("SansSerif", Font.PLAIN, 11));
        btnAbrirCarpeta.setMargin(new Insets(2, 7, 2, 7));
        btnAbrirCarpeta.setFocusable(false);
        btnAbrirCarpeta.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAbrirCarpeta.addActionListener(e -> abrirCarpetaExterna());

        JButton btnMas = new JButton("+");
        btnMas.setToolTipText("Crear carpeta o archivo");
        btnMas.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnMas.setMargin(new Insets(0, 8, 0, 8));
        btnMas.setFocusable(false);
        btnMas.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPopupMenu menuCrear = crearMenuCreacion();
        btnMas.addActionListener(e -> menuCrear.show(btnMas, 0, btnMas.getHeight() + 2));

        botones.add(btnAbrirCarpeta);
        botones.add(btnMas);

        header.add(titulo, BorderLayout.WEST);
        header.add(botones, BorderLayout.EAST);

        // Carpeta y archivos reales iniciales en disco
        File baseProyecto = Path.of(System.getProperty("user.home"), "Proyecto_Compilador").toFile();
        carpetaRaizActual = baseProyecto;

        File dirSrc = new File(baseProyecto, "src");
        File dirPruebas = new File(baseProyecto, "pruebas");
        dirSrc.mkdirs();
        dirPruebas.mkdirs();

        File fPrograma = new File(dirSrc, "programa.src");
        File fCalculo = new File(dirSrc, "calculo_area.src");
        File fGramatica = new File(dirPruebas, "gramatica.txt");

        try {
            if (!fPrograma.exists()) {
                fPrograma.createNewFile();
            }
            if (!fCalculo.exists()) {
                fCalculo.createNewFile();
            }
            if (!fGramatica.exists()) {
                fGramatica.createNewFile();
            }
        } catch (Exception ignored) {
        }

        // CAMBIO 1: Cargar dinámicamente todo lo que hay en disco (cualquier extensión)
        raiz = new DefaultMutableTreeNode(new NodoItem(baseProyecto.getName(), true, baseProyecto));
        cargarDirectorioEnNodo(baseProyecto, raiz);

        modeloArbol = new DefaultTreeModel(raiz);
        arbolTrabajo = new JTree(modeloArbol);
        arbolTrabajo.setRowHeight(26);
        arbolTrabajo.setOpaque(true);
        arbolTrabajo.setBackground(Color.WHITE);
        arbolTrabajo.setShowsRootHandles(true);
        arbolTrabajo.setBorder(new EmptyBorder(4, 6, 8, 6));
        arbolTrabajo.setCellRenderer(new ArbolRenderer());

        UIManager.put("Tree.drawsFocusBorderAroundIcon", Boolean.FALSE);
        UIManager.put("Tree.focusInputMap", new UIDefaults.LazyInputMap(new Object[0]));

        expandirTodo();

        // CAMBIO 2: Seleccionar programa.src buscándolo en el árbol cargado desde disco
        DefaultMutableTreeNode nodoInicial = buscarNodoPorNombre(raiz, "programa.src");
        if (nodoInicial != null) {
            arbolTrabajo.setSelectionPath(new TreePath(nodoInicial.getPath()));
        }

        arbolTrabajo.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = arbolTrabajo.getRowForLocation(e.getX(), e.getY());
                if (row != hoverRow) {
                    hoverRow = row;
                    arbolTrabajo.repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (hoverRow != -1) {
                    hoverRow = -1;
                    arbolTrabajo.repaint();
                }
            }
        });

        arbolTrabajo.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) arbolTrabajo.getLastSelectedPathComponent();
            if (nodo != null && nodo.getUserObject() instanceof NodoItem item && !item.esCarpeta) {
                if (onArchivoSeleccionado != null && item.archivo != null && item.archivo.isFile()) {
                    onArchivoSeleccionado.accept(item.archivo);
                } else if (onEventoArbol != null) {
                    onEventoArbol.accept("Archivo virtual seleccionado: " + item.nombre);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(arbolTrabajo);
        scroll.setOpaque(true);
        scroll.getViewport().setOpaque(true);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(null);

        add(header, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void abrirCarpetaExterna() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccionar carpeta");
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        selector.setAcceptAllFileFilterUsed(false);

        int resultado = selector.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION && selector.getSelectedFile() != null) {
            File carpetaElegida = selector.getSelectedFile();
            carpetaRaizActual = carpetaElegida;

            String nombreRaiz = carpetaElegida.getName().isEmpty()
                    ? carpetaElegida.getAbsolutePath()
                    : carpetaElegida.getName();

            raiz = new DefaultMutableTreeNode(new NodoItem(nombreRaiz, true, carpetaElegida));
            cargarDirectorioEnNodo(carpetaElegida, raiz);
            modeloArbol.setRoot(raiz);
            modeloArbol.reload();
            expandirTodo();

            if (onEventoArbol != null) {
                onEventoArbol.accept("Carpeta abierta: " + carpetaElegida.getAbsolutePath());
            }
        }
    }

    private void cargarDirectorioEnNodo(File directorio, DefaultMutableTreeNode nodoPadre) {
        File[] hijos = directorio.listFiles();
        if (hijos == null) {
            return;
        }

        Arrays.sort(hijos, Comparator
                .comparing((File f) -> !f.isDirectory())
                .thenComparing(f -> f.getName().toLowerCase()));

        for (File hijo : hijos) {
            if (hijo.isHidden()) {
                continue;
            }
            boolean esCarpeta = hijo.isDirectory();
            DefaultMutableTreeNode nodoHijo = new DefaultMutableTreeNode(new NodoItem(hijo.getName(), esCarpeta, hijo));
            nodoPadre.add(nodoHijo);
            if (esCarpeta) {
                cargarDirectorioEnNodo(hijo, nodoHijo);
            }
        }
    }

    private JPopupMenu crearMenuCreacion() {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem itemCarpeta = new JMenuItem("Nueva carpeta");
        itemCarpeta.addActionListener(e -> crearElemento(true, null));

        JMenuItem itemSrc = new JMenuItem("Nuevo archivo (.src)");
        itemSrc.addActionListener(e -> crearElemento(false, ".src"));

        JMenuItem itemTxt = new JMenuItem("Nuevo archivo (.txt)");
        itemTxt.addActionListener(e -> crearElemento(false, ".txt"));

        JMenuItem itemC = new JMenuItem("Nuevo archivo (.c)");
        itemC.addActionListener(e -> crearElemento(false, ".c"));

        JMenuItem itemPersonalizado = new JMenuItem("Archivo personalizado...");
        itemPersonalizado.addActionListener(e -> crearElemento(false, ""));

        menu.add(itemCarpeta);
        menu.addSeparator();
        menu.add(itemSrc);
        menu.add(itemTxt);
        menu.add(itemC);
        menu.addSeparator();
        menu.add(itemPersonalizado);

        return menu;
    }

    private void crearElemento(boolean esCarpeta, String extensionPorDefecto) {
        DefaultMutableTreeNode carpetaDestino = obtenerCarpetaDestino();

        String tipoTexto = esCarpeta
                ? "carpeta"
                : (extensionPorDefecto.isEmpty() ? "archivo" : "archivo (" + extensionPorDefecto + ")");

        String entrada = JOptionPane.showInputDialog(
                this,
                "Nombre de la " + tipoTexto + " en '" + obtenerNombreNodo(carpetaDestino) + "':",
                esCarpeta ? "Crear carpeta" : "Crear archivo",
                JOptionPane.PLAIN_MESSAGE
        );

        if (entrada == null) {
            return;
        }
        String nombreLimpio = entrada.trim();
        if (nombreLimpio.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!esCarpeta && !extensionPorDefecto.isEmpty() && !nombreLimpio.contains(".")) {
            nombreLimpio += extensionPorDefecto;
        }

        if (existeHijoConNombre(carpetaDestino, nombreLimpio)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ya existe '" + nombreLimpio + "' en '" + obtenerNombreNodo(carpetaDestino) + "'.",
                    "Duplicado",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        File archivoNuevo = null;
        if (carpetaDestino.getUserObject() instanceof NodoItem itemDestino && itemDestino.archivo != null) {
            File candidato = new File(itemDestino.archivo, nombreLimpio);
            try {
                if (esCarpeta) {
                    if (!candidato.exists() && candidato.mkdirs()) {
                        archivoNuevo = candidato;
                    }
                } else {
                    if (candidato.createNewFile()) {
                        archivoNuevo = candidato;
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo crear en disco: " + ex.getMessage(),
                        "Error de E/S",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
        }

        DefaultMutableTreeNode nuevoNodo = new DefaultMutableTreeNode(new NodoItem(nombreLimpio, esCarpeta, archivoNuevo));
        modeloArbol.insertNodeInto(nuevoNodo, carpetaDestino, carpetaDestino.getChildCount());

        TreePath rutaNuevo = new TreePath(nuevoNodo.getPath());
        arbolTrabajo.expandPath(new TreePath(carpetaDestino.getPath()));
        arbolTrabajo.setSelectionPath(rutaNuevo);
        arbolTrabajo.scrollPathToVisible(rutaNuevo);

        if (onEventoArbol != null) {
            onEventoArbol.accept((esCarpeta ? "Carpeta creada: " : "Archivo creado: ")
                    + nombreLimpio + " en " + obtenerNombreNodo(carpetaDestino));
        }
    }

    private DefaultMutableTreeNode obtenerCarpetaDestino() {
        Object seleccionado = arbolTrabajo.getLastSelectedPathComponent();
        if (seleccionado instanceof DefaultMutableTreeNode nodo) {
            if (nodo.getUserObject() instanceof NodoItem item) {
                if (item.esCarpeta) {
                    return nodo;
                }
                if (nodo.getParent() instanceof DefaultMutableTreeNode padre) {
                    return padre;
                }
            }
        }
        return raiz;
    }

    private boolean existeHijoConNombre(DefaultMutableTreeNode padre, String nombre) {
        for (int i = 0; i < padre.getChildCount(); i++) {
            if (padre.getChildAt(i) instanceof DefaultMutableTreeNode hijo) {
                if (hijo.getUserObject() instanceof NodoItem item && item.nombre.equalsIgnoreCase(nombre)) {
                    return true;
                }
            }
        }
        return false;
    }

    private DefaultMutableTreeNode buscarNodoPorNombre(DefaultMutableTreeNode actual, String nombreBuscado) {
        if (actual.getUserObject() instanceof NodoItem item && item.nombre.equals(nombreBuscado)) {
            return actual;
        }
        for (int i = 0; i < actual.getChildCount(); i++) {
            if (actual.getChildAt(i) instanceof DefaultMutableTreeNode hijo) {
                DefaultMutableTreeNode encontrado = buscarNodoPorNombre(hijo, nombreBuscado);
                if (encontrado != null) {
                    return encontrado;
                }
            }
        }
        return null;
    }

    private String obtenerNombreNodo(DefaultMutableTreeNode nodo) {
        if (nodo.getUserObject() instanceof NodoItem item) {
            return item.nombre;
        }
        return nodo.toString();
    }

    private void expandirTodo() {
        for (int i = 0; i < arbolTrabajo.getRowCount(); i++) {
            arbolTrabajo.expandRow(i);
        }
    }

    public void setOnArchivoSeleccionado(Consumer<File> listener) {
        this.onArchivoSeleccionado = listener;
    }

    public void setOnEventoArbol(Consumer<String> listener) {
        this.onEventoArbol = listener;
    }

    private record NodoItem(String nombre, boolean esCarpeta, File archivo) {

        NodoItem(String nombre, boolean esCarpeta) {
            this(nombre, esCarpeta, null);
        }

        @Override
        public String toString() {
            return nombre;
        }
    }

    private class ArbolRenderer extends DefaultTreeCellRenderer {

        private final Icon iconoCarpeta = crearIconoCarpeta(new Color(232, 178, 72));
        private final Icon iconoArchivo = crearIconoArchivo(new Color(74, 144, 226));
        private final Color colorTextoNormal = new Color(35, 38, 42);
        private final Color colorFondoSeleccion = new Color(53, 116, 240);
        private final Color colorFondoHover = new Color(235, 240, 248);

        ArbolRenderer() {
            setOpaque(true);
            setBorderSelectionColor(null);
            setBackgroundNonSelectionColor(Color.WHITE);
            setBackgroundSelectionColor(colorFondoSeleccion);
            setTextNonSelectionColor(colorTextoNormal);
            setTextSelectionColor(Color.WHITE);
            setBorder(new EmptyBorder(3, 6, 3, 8));
        }

        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel,
                boolean expanded, boolean leaf, int row, boolean hasFocus) {
            super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, false);
            setBorderSelectionColor(null);

            if (sel) {
                setBackground(colorFondoSeleccion);
                setForeground(Color.WHITE);
            } else if (row == hoverRow) {
                setBackground(colorFondoHover);
                setForeground(colorTextoNormal);
            } else {
                setBackground(Color.WHITE);
                setForeground(colorTextoNormal);
            }

            if (value instanceof DefaultMutableTreeNode node && node.getUserObject() instanceof NodoItem item) {
                setText(item.nombre);
                setIcon(item.esCarpeta ? iconoCarpeta : iconoArchivo);
            }
            return this;
        }

        private Icon crearIconoCarpeta(Color color) {
            return new Icon() {
                @Override
                public void paintIcon(Component c, Graphics g, int x, int y) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(color);
                    g2.fillRoundRect(x, y + 3, 16, 11, 3, 3);
                    g2.fillRoundRect(x, y + 1, 7, 4, 2, 2);
                    g2.dispose();
                }

                @Override
                public int getIconWidth() {
                    return 16;
                }

                @Override
                public int getIconHeight() {
                    return 16;
                }
            };
        }

        private Icon crearIconoArchivo(Color color) {
            return new Icon() {
                @Override
                public void paintIcon(Component c, Graphics g, int x, int y) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(color);
                    g2.fillRoundRect(x + 2, y + 1, 12, 14, 2, 2);
                    g2.setColor(new Color(30, 32, 36));
                    g2.drawLine(x + 5, y + 6, x + 11, y + 6);
                    g2.drawLine(x + 5, y + 9, x + 11, y + 9);
                    g2.dispose();
                }

                @Override
                public int getIconWidth() {
                    return 16;
                }

                @Override
                public int getIconHeight() {
                    return 16;
                }
            };
        }
    }
}
