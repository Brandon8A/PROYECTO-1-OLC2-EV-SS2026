/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.entorno;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.SimboloZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.TablaSimbolosZ;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author brandon
 */
public class EntornoZ {

    private final String nombre;
    private final String identificador;
    private final EntornoZ padre;

    private final TablaSimbolosZ tablaSimbolos;

    private final List<SimboloZ> simbolosLocales;

    public EntornoZ(
            String nombre,
            String identificador,
            EntornoZ padre,
            TablaSimbolosZ tablaSimbolos) {

        this.nombre = nombre;
        this.identificador = identificador;
        this.padre = padre;
        this.tablaSimbolos = tablaSimbolos;

        this.simbolosLocales = new ArrayList<>();
    }

    // CREAR UN AMBITO HIJO
    public EntornoZ crearHijo(String nombre) {

        String nuevoIdentificador = identificador + "." + nombre;

        return new EntornoZ(
                nombre,
                nuevoIdentificador,
                this,
                tablaSimbolos
        );
    }

    // REGISTRAR UN SIMBOLO EN EL AMBITO ACTUAL
    public boolean registrarSimbolo(SimboloZ simbolo) {

        if (simbolo == null) {
            return false;
        }

        if (!Objects.equals(
                simbolo.getAmbito(),
                identificador)) {

            return false;
        }

        if (!tablaSimbolos.registrarSimbolo(simbolo)) {
            return false;
        }

        simbolosLocales.add(simbolo);

        return true;
    }

    // BUSCAR UN SIMBOLO EN EL AMBITO ACTUAL
    public List<SimboloZ> buscarLocal(String nombre) {

        List<SimboloZ> resultado = new ArrayList<>();

        for (SimboloZ simbolo : simbolosLocales) {

            if (simbolo.getNombre().equals(nombre)) {
                resultado.add(simbolo);
            }
        }

        return resultado;
    }

    // BUSCAR EN EL AMBITO ACTUAL Y EN LOS PADRES
    public SimboloZ buscar(String nombre) {

        EntornoZ actual = this;

        while (actual != null) {

            List<SimboloZ> encontrados
                    = actual.buscarLocal(nombre);

            if (!encontrados.isEmpty()) {
                return encontrados.get(0);
            }

            actual = actual.padre;
        }

        return null;
    }

    // BUSCAR TODOS LOS SIMBOLOS CON UN NOMBRE
    // INCLUYENDO SOBRECARGAS
    public List<SimboloZ> buscarTodos(String nombre) {

        EntornoZ actual = this;

        while (actual != null) {

            List<SimboloZ> encontrados = actual.buscarLocal(nombre);

            if (!encontrados.isEmpty()) {
                return encontrados;
            }

            actual = actual.padre;
        }

        return new ArrayList<>();
    }

    // BUSCAR UN SIMBOLO LOCAL POR CATEGORIA
    public List<SimboloZ> buscarLocalPorCategoria(String nombre, SimboloZ.Categoria categoria) {

        List<SimboloZ> resultado = new ArrayList<>();

        for (SimboloZ simbolo : simbolosLocales) {

            if (simbolo.getNombre().equals(nombre) && simbolo.getCategoria() == categoria) {

                resultado.add(simbolo);
            }
        }

        return resultado;
    }

    // OBTENER LOS SIMBOLOS DEL AMBITO ACTUAL
    public List<SimboloZ> getSimbolosLocales() {

        return new ArrayList<>(simbolosLocales);
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificador() {
        return identificador;
    }

    public EntornoZ getPadre() {
        return padre;
    }

    public TablaSimbolosZ getTablaSimbolos() {
        return tablaSimbolos;
    }
}
