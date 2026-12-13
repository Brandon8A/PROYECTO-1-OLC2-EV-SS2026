package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

public class IdentificadorZ extends ExpresionZ {

    private String nombre;

    public IdentificadorZ(int linea, int columna, String nombre) {
        super(linea, columna);
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}