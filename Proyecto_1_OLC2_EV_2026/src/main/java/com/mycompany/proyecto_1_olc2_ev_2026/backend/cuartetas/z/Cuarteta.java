/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z;

/**
 *
 * @author brandon
 */
public class Cuarteta {

    private String operador;
    private String argumento1;
    private String argumento2;
    private String resultado;

    public Cuarteta(String operador, String argumento1, String argumento2, String resultado) {
        this.operador = operador;
        this.argumento1 = argumento1;
        this.argumento2 = argumento2;
        this.resultado = resultado;
    }

    public String getOperador() {
        return operador;
    }

    public String getArgumento1() {
        return argumento1;
    }

    public String getArgumento2() {
        return argumento2;
    }

    public String getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        return "(" + operador + ", "
                + argumento1 + ", "
                + argumento2 + ", "
                + resultado + ")";
    }
}
