package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion.acceso;

public class AccesoPropiedadZ extends AccesoZ {

    private String nombre;

    public AccesoPropiedadZ(int linea, int columna, String nombre) {
        super(linea, columna);
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}