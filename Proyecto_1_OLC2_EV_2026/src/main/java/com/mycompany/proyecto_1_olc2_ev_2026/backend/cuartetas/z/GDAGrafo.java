/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brandon
 */
public class GDAGrafo {

    private List<GDANodo> nodos;
    private int siguienteNumeroValor;//Cada nodo tendra un id tipo int

    public GDAGrafo() {
        this.nodos = new ArrayList<>();
        this.siguienteNumeroValor = 1;
    }

    public void agregarNodo(GDANodo nodo) {
        if (nodo != null) {
            nodos.add(nodo);
        }
    }

    public List<GDANodo> getNodos() {
        return nodos;
    }

    /**
     * Este metodo recorre todos los nodos existentes, ignora los nodos hojas
     * porque no representan ninguna operacion
     *
     * @param operador
     * @param hijoIzquierdo
     * @param hijoDerecho
     * @return
     */
    public GDANodo buscarNodo(String operador, GDANodo hijoIzquierdo, GDANodo hijoDerecho) {
        for (GDANodo nodo : nodos) {
            if (nodo.getOperador() == null) {//Verifica si operador es nulo
                continue;//continua con el siguiente nodo
            }
            if (nodo.getOperador().equals(operador) && nodo.getHijoIzquierdo() == hijoIzquierdo && nodo.getHijoDerecho() == hijoDerecho) {
                return nodo;
            }
        }
        return null;
    }

    public int obtenerSiguienteNumeroValor() {
        return siguienteNumeroValor++;
    }

    /**
     * Los nodos hojas representan valores que no necesitan evaluarse
     *
     * @param valor
     * @return
     */
    public GDANodo crearNodoHoja(String valor) {
        GDANodo nodo = new GDANodo(
                obtenerSiguienteNumeroValor(),
                null,
                valor,
                null,
                null
        );
        agregarNodo(nodo);
        return nodo;
    }

    /**
     * Metodo que construye nodos interiores del GDA, Este metodo tambien
     * detectará si una operacion ya existe para reutilizar su resultado
     *
     * @param operador
     * @param hijoIzquierdo
     * @param hijoDerecho
     * @return
     */
    public GDANodo crearNodoOperacion(String operador, GDANodo hijoIzquierdo, GDANodo hijoDerecho) {
        GDANodo existente = buscarNodo(operador, hijoIzquierdo, hijoDerecho);
        if (existente != null) {
            return existente;
        }
        GDANodo nodo = new GDANodo(
                obtenerSiguienteNumeroValor(),
                operador,
                null,
                hijoIzquierdo,
                hijoDerecho
        );
        agregarNodo(nodo);
        return nodo;
    }

    /**
     * Funcion que permite recuperar un nodo especifico por medio de su valor
     *
     * @param numeroValor
     * @return
     */
    public GDANodo buscarPorNumeroValor(int numeroValor) {

        for (GDANodo nodo : nodos) {

            if (nodo.getNumeroValor() == numeroValor) {
                return nodo;
            }
        }

        return null;
    }

    public int getCantidadNodos() {
        return nodos.size();
    }
}
