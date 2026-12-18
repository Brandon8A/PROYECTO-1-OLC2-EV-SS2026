/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos;

/**
 *
 * @author brandon
 */
public class TipoSemanticoZ {

    private String nombre;
    private boolean primitivo;
    private int dimensiones;

    public TipoSemanticoZ(
            String nombre,
            boolean primitivo,
            int dimensiones) {

        this.nombre = nombre;
        this.primitivo = primitivo;
        this.dimensiones = dimensiones;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isPrimitivo() {
        return primitivo;
    }

    public int getDimensiones() {
        return dimensiones;
    }

    public boolean esArreglo() {
        return dimensiones > 0;
    }

    public String getNombreCompleto() {

        StringBuilder resultado = new StringBuilder(nombre);

        for (int i = 0; i < dimensiones; i++) {
            resultado.append("[]");
        }

        return resultado.toString();
    }

    @Override
    public String toString() {
        return getNombreCompleto();
    }

    @Override
    public boolean equals(Object objeto) {

        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof TipoSemanticoZ otro)) {
            return false;
        }

        return nombre.equals(otro.nombre)
                && primitivo == otro.primitivo
                && dimensiones == otro.dimensiones;
    }

    @Override
    public int hashCode() {

        int resultado = nombre.hashCode();

        resultado = 31 * resultado
                + Boolean.hashCode(primitivo);

        resultado = 31 * resultado
                + Integer.hashCode(dimensiones);

        return resultado;
    }
}
