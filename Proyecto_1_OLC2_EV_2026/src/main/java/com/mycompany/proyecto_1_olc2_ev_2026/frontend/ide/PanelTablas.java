/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.frontend.ide;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TablaTiposZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ;
import java.awt.*;
import java.util.EnumMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author brandon
 */
public class PanelTablas extends JPanel {

    private static final java.util.List<String> TIPOS_DEFECTO_ZETARIANO = java.util.List.of(
            "String", "int", "char", "boolean", "double"
    );

    private static final java.util.List<String> TIPOS_DEFECTO_Y = java.util.List.of(
            "entero", "cadena", "flotante", "caracter", "bool"
    );

    private static final java.util.List<String> TIPOS_DEFECTO_PIG_LATIN = java.util.List.of(
            "numerus", "bool", "textum", "decimalis", "littera"
    );

    public enum TipoVista {
        SIMBOLOS("Tabla de Símbolos"),
        TIPOS("Tabla de Tipos");

        private final String titulo;

        TipoVista(String titulo) {
            this.titulo = titulo;
        }

        public String getTitulo() {
            return titulo;
        }
    }

    public enum Lenguaje {
        ZETARIANO("Zetariano"),
        Y("Y"),
        PIG_LATIN("Pig Latin");

        private final String nombre;

        Lenguaje(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }
    }

    private static final String[] COLUMNAS_TIPOS = {
        "Tipo Base",
        "Tipo Completo",
        "Categoría",
        "Dimensiones",
        "Arreglo"
    };

    private static final String[] COLUMNAS_SIMBOLOS_BASE = {
        "Identificador",
        "Tipo",
        "Ámbito",
        "Valor / Detalle"
    };

    private final JLabel lblEncabezado;
    private final JTable tabla;
    private final JButton btnSeleccionarVista;

    private final Map<Lenguaje, DefaultTableModel> modelosTipos = new EnumMap<>(Lenguaje.class);
    private final Map<Lenguaje, DefaultTableModel> modelosSimbolos = new EnumMap<>(Lenguaje.class);

    private TipoVista vistaActual = TipoVista.TIPOS;
    private Lenguaje lenguajeActual = Lenguaje.ZETARIANO;

    public PanelTablas() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        inicializarModelos();

        lblEncabezado = new JLabel();
        lblEncabezado.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblEncabezado.setForeground(new Color(35, 38, 42));

        btnSeleccionarVista = new JButton("Seleccionar tabla ▾");
        btnSeleccionarVista.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnSeleccionarVista.setFocusPainted(false);
        btnSeleccionarVista.addActionListener(e
                -> mostrarMenuEnPestana(btnSeleccionarVista, 0, btnSeleccionarVista.getHeight())
        );

        tabla = new JTable();
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setRowHeight(24);
        tabla.setFillsViewportHeight(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabla.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder());
        scrollTabla.getViewport().setBackground(Color.WHITE);

        add(crearBarraSuperior(), BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);

        mostrarVista(TipoVista.TIPOS, Lenguaje.ZETARIANO);
    }

    private void inicializarModelos() {
        for (Lenguaje lang : Lenguaje.values()) {
            DefaultTableModel modeloTipo = new DefaultTableModel(COLUMNAS_TIPOS, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            modelosTipos.put(lang, modeloTipo);

            modelosSimbolos.put(lang, new DefaultTableModel(COLUMNAS_SIMBOLOS_BASE, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            });
        }

        cargarTiposPorDefecto(Lenguaje.ZETARIANO, TIPOS_DEFECTO_ZETARIANO);
        cargarTiposPorDefecto(Lenguaje.Y, TIPOS_DEFECTO_Y);
        cargarTiposPorDefecto(Lenguaje.PIG_LATIN, TIPOS_DEFECTO_PIG_LATIN);
    }

    public void cargarTiposPorDefecto(Lenguaje lenguaje, java.util.List<String> tiposBase) {
        DefaultTableModel modelo = modelosTipos.get(lenguaje);
        if (modelo == null || tiposBase == null) {
            return;
        }
        modelo.setRowCount(0);
        for (String nombreTipo : tiposBase) {
            modelo.addRow(new Object[]{
                nombreTipo,
                nombreTipo,
                "Primitivo",
                0,
                "No"
            });
        }
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new BorderLayout(8, 0));
        barra.setBackground(new Color(248, 249, 250));
        barra.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 224, 228)),
                new EmptyBorder(6, 10, 6, 10)
        ));

        barra.add(lblEncabezado, BorderLayout.WEST);
        barra.add(btnSeleccionarVista, BorderLayout.EAST);
        return barra;
    }

    /**
     * Despliega el menú principal con "Ver tabla de símbolos" y "Ver tabla de
     * tipos", cada uno con sus submenús para Zetariano, Y y Pig Latin.
     */
    public void mostrarMenuEnPestana(Component invocador, int x, int y) {
        JPopupMenu menuPrincipal = new JPopupMenu();

        JMenu menuSimbolos = crearSubmenuLenguajes(TipoVista.SIMBOLOS, "Ver tabla de símbolos");
        JMenu menuTipos = crearSubmenuLenguajes(TipoVista.TIPOS, "Ver tabla de tipos");

        menuPrincipal.add(menuSimbolos);
        menuPrincipal.add(menuTipos);

        menuPrincipal.show(invocador, x, y);
    }

    private JMenu crearSubmenuLenguajes(TipoVista tipoVista, String textoMenu) {
        JMenu submenu = new JMenu(textoMenu);
        submenu.setFont(new Font("SansSerif", Font.PLAIN, 12));

        for (Lenguaje lang : Lenguaje.values()) {
            JMenuItem item = new JMenuItem(lang.getNombre());
            if (tipoVista == vistaActual && lang == lenguajeActual) {
                item.setFont(item.getFont().deriveFont(Font.BOLD));
            }
            item.addActionListener(e -> mostrarVista(tipoVista, lang));
            submenu.add(item);
        }

        return submenu;
    }

    public void mostrarVista(TipoVista tipoVista, Lenguaje lenguaje) {
        this.vistaActual = tipoVista;
        this.lenguajeActual = lenguaje;

        lblEncabezado.setText(tipoVista.getTitulo() + " — " + lenguaje.getNombre());

        DefaultTableModel modelo = (tipoVista == TipoVista.TIPOS)
                ? modelosTipos.get(lenguaje)
                : modelosSimbolos.get(lenguaje);

        tabla.setModel(modelo);
    }

    /**
     * Carga los tipos registrados en TablaTiposZ dentro de la tabla de tipos de
     * Zetariano.
     */
    public void cargarTablaTiposZetariano(TablaTiposZ tablaTipos) {
        DefaultTableModel modelo = modelosTipos.get(Lenguaje.ZETARIANO);
        modelo.setRowCount(0);

        if (tablaTipos == null) {
            return;
        }

        for (TipoSemanticoZ tipo : tablaTipos.getTipos().values()) {
            modelo.addRow(new Object[]{
                tipo.getNombre(),
                tipo.getNombreCompleto(),
                tipo.isPrimitivo() ? "Primitivo" : "Compuesto",
                tipo.getDimensiones(),
                tipo.esArreglo() ? "Sí" : "No"
            });
        }

        if (vistaActual == TipoVista.TIPOS && lenguajeActual == Lenguaje.ZETARIANO) {
            tabla.setModel(modelo);
        }
    }

    public DefaultTableModel getModeloSimbolos(Lenguaje lenguaje) {
        return modelosSimbolos.get(lenguaje);
    }

    public DefaultTableModel getModeloTipos(Lenguaje lenguaje) {
        return modelosTipos.get(lenguaje);
    }
}
