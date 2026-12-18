/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.errores;

/**
 *
 * @author brandon
 */
public class ErrorSemanticoZ {
    private final int linea;
    private final int columna;
    private final String mensaje;

    public ErrorSemanticoZ(
            int linea,
            int columna,
            String mensaje) {

        this.linea = linea;
        this.columna = columna;
        this.mensaje = mensaje;
    }

    public int getLinea() {
        return linea;
    }

    public int getColumna() {
        return columna;
    }

    public String getMensaje() {
        return mensaje;
    }

    @Override
    public String toString() {

        return "Error semantico ["
                + linea + ":"
                + columna + "] "
                + mensaje;
    }
}
