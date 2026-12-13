package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

public class LiteralZ extends ExpresionZ {

    private Object valor;
    private String tipo;

    public LiteralZ(int linea, int columna, Object valor, String tipo) {
        super(linea, columna);
        this.valor = valor;
        this.tipo = tipo;
    }

    public Object getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }
}