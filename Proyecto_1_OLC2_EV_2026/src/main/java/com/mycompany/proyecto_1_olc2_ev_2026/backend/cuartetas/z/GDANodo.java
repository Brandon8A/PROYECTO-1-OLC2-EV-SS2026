/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z;

/**
 *
 * @author brandon
 */
public class GDANodo {

    private int numeroValor;
    private String operador;
    private String valor;
    private GDANodo hijoIzquierdo;
    private GDANodo hijoDerecho;

    public GDANodo(int numeroValor, String operador, String valor,
            GDANodo hijoIzquierdo, GDANodo hijoDerecho) {

        this.numeroValor = numeroValor;
        this.operador = operador;
        this.valor = valor;
        this.hijoIzquierdo = hijoIzquierdo;
        this.hijoDerecho = hijoDerecho;
    }

    public int getNumeroValor() {
        return numeroValor;
    }

    public String getOperador() {
        return operador;
    }

    public String getValor() {
        return valor;
    }

    public GDANodo getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public GDANodo getHijoDerecho() {
        return hijoDerecho;
    }

    @Override
    public String toString() {
        return "GDANodo{"
                + "numeroValor=" + numeroValor
                + ", operador='" + operador + '\''
                + ", valor='" + valor + '\''
                + '}';
    }

}
