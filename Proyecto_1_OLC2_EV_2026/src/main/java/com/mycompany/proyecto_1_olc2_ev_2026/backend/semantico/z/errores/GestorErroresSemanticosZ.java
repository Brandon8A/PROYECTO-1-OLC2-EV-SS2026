/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.errores;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brandon
 */
public class GestorErroresSemanticosZ {
    private final List<ErrorSemanticoZ> errores;

    public GestorErroresSemanticosZ() {
        this.errores = new ArrayList<>();
    }

    public void agregarError(
            int linea,
            int columna,
            String mensaje) {

        errores.add(
                new ErrorSemanticoZ(
                        linea,
                        columna,
                        mensaje
                )
        );
    }

    public List<ErrorSemanticoZ> getErrores() {
        return new ArrayList<>(errores);
    }

    public boolean hayErrores() {
        return !errores.isEmpty();
    }

    public int cantidadErrores() {
        return errores.size();
    }

    public void limpiar() {
        errores.clear();
    }

    public void imprimirErrores() {

        for (ErrorSemanticoZ error : errores) {
            System.out.println(error);
        }
    }
}
