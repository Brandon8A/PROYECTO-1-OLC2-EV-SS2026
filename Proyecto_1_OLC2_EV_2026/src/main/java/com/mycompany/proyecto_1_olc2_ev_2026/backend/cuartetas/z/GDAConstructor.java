/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z;

/**
 *
 * @author brandon
 */
public class GDAConstructor {

    private GDAGrafo grafo;

    public GDAConstructor() {
        this.grafo = new GDAGrafo();
    }

    public GDAGrafo getGrafo() {
        return grafo;
    }

    public GDANodo construirHoja(String valor) {
        return grafo.crearNodoHoja(valor);
    }
    
    public GDANodo obtenerOCrearHoja(String valor) {

    for (GDANodo nodo : grafo.getNodos()) {

        if (nodo.getOperador() == null
                && nodo.getValor() != null
                && nodo.getValor().equals(valor)) {

            return nodo;
        }
    }

    return construirHoja(valor);
}

    public GDANodo construirOperacion(String operador, GDANodo hijoIzquierdo, GDANodo hijoDerecho) {
        return grafo.crearNodoOperacion(operador, hijoIzquierdo, hijoDerecho);
    }

    public void reiniciar() {
        this.grafo = new GDAGrafo();
    }
}
