package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.expresion;

public class OperacionUnariaZ extends ExpresionZ {

    private String operador;
    private ExpresionZ expresion;

    public OperacionUnariaZ(
            int linea,
            int columna,
            String operador,
            ExpresionZ expresion
    ) {
        super(linea, columna);
        this.operador = operador;
        this.expresion = expresion;
    }

    public String getOperador() {
        return operador;
    }

    public ExpresionZ getExpresion() {
        return expresion;
    }
}