/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author brandon
 */
public class TablaTiposZ {

    private final Map<String, TipoSemanticoZ> tipos;

    public TablaTiposZ() {

        this.tipos = new LinkedHashMap<>();

        registrarTiposPrimitivos();
    }

    private void registrarTiposPrimitivos() {

        registrarTipo("String", true);
        registrarTipo("int", true);
        registrarTipo("char", true);
        registrarTipo("boolean", true);
        registrarTipo("double", true);
    }

    public boolean registrarTipo(String nombre, boolean primitivo) {

        if (tipos.containsKey(nombre)) {
            return false;
        }

        TipoSemanticoZ tipo = new TipoSemanticoZ(
                nombre,
                primitivo,
                0
        );

        tipos.put(nombre, tipo);

        return true;
    }

    public TipoSemanticoZ obtenerTipo(String nombre) {

        return tipos.get(nombre);
    }

    public boolean existeTipo(String nombre) {

        return tipos.containsKey(nombre);
    }

    public TipoSemanticoZ obtenerTipoArreglo(String nombre, int dimensiones) {

        TipoSemanticoZ tipoBase = obtenerTipo(nombre);

        if (tipoBase == null || dimensiones <= 0) {
            return null;
        }

        return new TipoSemanticoZ(
                tipoBase.getNombre(),
                tipoBase.isPrimitivo(),
                dimensiones
        );
    }

    public Map<String, TipoSemanticoZ> getTipos() {

        return new LinkedHashMap<>(tipos);
    }
    
    
}
