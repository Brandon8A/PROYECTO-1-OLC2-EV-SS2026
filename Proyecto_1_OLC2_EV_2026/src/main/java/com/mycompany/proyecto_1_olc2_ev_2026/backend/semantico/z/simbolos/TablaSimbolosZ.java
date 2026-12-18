/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos.SimboloZ.Categoria;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author brandon
 */
public class TablaSimbolosZ {

    private final List<SimboloZ> simbolos;

    public TablaSimbolosZ() {
        this.simbolos = new ArrayList<>();
    }

    // REGISTRAR UN SIMBOLO
    public boolean registrarSimbolo(SimboloZ nuevo) {

        if (nuevo == null) {
            return false;
        }

        for (SimboloZ existente : simbolos) {

            if (mismoAmbitoYNombre(existente, nuevo)
                    && esDeclaracionDuplicada(existente, nuevo)) {

                return false;
            }
        }

        simbolos.add(nuevo);

        return true;
    }

    // COMPROBAR SI DOS SIMBOLOS PERTENECEN AL MISMO AMBITO
    // Y TIENEN EL MISMO NOMBRE
    private boolean mismoAmbitoYNombre(
            SimboloZ primero,
            SimboloZ segundo) {

        return Objects.equals(primero.getAmbito(), segundo.getAmbito())
                && Objects.equals(primero.getNombre(), segundo.getNombre());
    }

    // DETERMINAR SI UNA DECLARACION ES DUPLICADA
    private boolean esDeclaracionDuplicada(SimboloZ existente, SimboloZ nuevo) {

        Categoria categoriaExistente = existente.getCategoria();
        Categoria categoriaNueva = nuevo.getCategoria();

        // Las clases no pueden duplicarse en el mismo ámbito.
        if (categoriaNueva == Categoria.CLASE
                && categoriaExistente == Categoria.CLASE) {
            return true;
        }

        // Los atributos no pueden duplicarse en la misma clase.
        if (categoriaNueva == Categoria.ATRIBUTO
                && categoriaExistente == Categoria.ATRIBUTO) {
            return true;
        }

        // Las variables y parámetros comparten el espacio
        // de nombres dentro de un mismo ámbito.
        if (esVariableOPArametro(categoriaNueva)
                && esVariableOPArametro(categoriaExistente)) {
            return true;
        }

        // Los métodos pueden sobrecargarse, pero no pueden
        // repetir exactamente la misma firma.
        if (categoriaNueva == Categoria.METODO
                && categoriaExistente == Categoria.METODO) {

            return existente.getParametros().equals(
                    nuevo.getParametros()
            );
        }

        // Los constructores también pueden sobrecargarse.
        if (categoriaNueva == Categoria.CONSTRUCTOR
                && categoriaExistente == Categoria.CONSTRUCTOR) {

            return existente.getParametros().equals(
                    nuevo.getParametros()
            );
        }

        return false;
    }

    private boolean esVariableOPArametro(Categoria categoria) {

        return categoria == Categoria.VARIABLE
                || categoria == Categoria.PARAMETRO;
    }

    // BUSCAR TODOS LOS SIMBOLOS CON UN NOMBRE
    public List<SimboloZ> buscarPorNombre(String nombre) {

        List<SimboloZ> resultado = new ArrayList<>();

        for (SimboloZ simbolo : simbolos) {

            if (simbolo.getNombre().equals(nombre)) {
                resultado.add(simbolo);
            }
        }

        return resultado;
    }

    // BUSCAR SIMBOLOS POR NOMBRE Y AMBITO
    public List<SimboloZ> buscarEnAmbito(
            String nombre,
            String ambito) {

        List<SimboloZ> resultado = new ArrayList<>();

        for (SimboloZ simbolo : simbolos) {

            if (simbolo.getNombre().equals(nombre)
                    && Objects.equals(simbolo.getAmbito(), ambito)) {

                resultado.add(simbolo);
            }
        }

        return resultado;
    }

    // BUSCAR UN SIMBOLO POR NOMBRE, AMBITO Y CATEGORIA
    public List<SimboloZ> buscarPorCategoria(
            String nombre,
            String ambito,
            Categoria categoria) {

        List<SimboloZ> resultado = new ArrayList<>();

        for (SimboloZ simbolo : simbolos) {

            if (simbolo.getNombre().equals(nombre)
                    && Objects.equals(simbolo.getAmbito(), ambito)
                    && simbolo.getCategoria() == categoria) {

                resultado.add(simbolo);
            }
        }

        return resultado;
    }

    // BUSCAR UN METODO O CONSTRUCTOR POR SU FIRMA
    public SimboloZ buscarPorFirma(
            String nombre,
            String ambito,
            Categoria categoria,
            List<com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ> parametros) {

        for (SimboloZ simbolo : simbolos) {

            if (simbolo.getNombre().equals(nombre)
                    && Objects.equals(simbolo.getAmbito(), ambito)
                    && simbolo.getCategoria() == categoria
                    && simbolo.getParametros().equals(parametros)) {

                return simbolo;
            }
        }

        return null;
    }

    // OBTENER TODOS LOS SIMBOLOS
    public List<SimboloZ> getSimbolos() {
        return new ArrayList<>(simbolos);
    }

    // OBTENER LOS SIMBOLOS DE UNA CATEGORIA
    public List<SimboloZ> obtenerPorCategoria(Categoria categoria) {

        List<SimboloZ> resultado = new ArrayList<>();

        for (SimboloZ simbolo : simbolos) {

            if (simbolo.getCategoria() == categoria) {
                resultado.add(simbolo);
            }
        }

        return resultado;
    }

    // LIMPIAR LA TABLA
    public void limpiar() {
        simbolos.clear();
    }
}
