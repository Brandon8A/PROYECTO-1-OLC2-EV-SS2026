/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.funcion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.ASTNodo;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.Bloque;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.y.funcion.Parametro;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brandon
 */
public class Funcion extends ASTNodo{
    
    private String nombre;
    private String tipoRetorno;
    private Bloque cuerpo;
    private List<Parametro> parametros;
    
    public Funcion(int linea, int columna, String nombre, String tipoRetorno, Bloque cuerpo) {
        super(linea, columna);
        this.nombre = nombre;
        this.tipoRetorno = tipoRetorno;
        this.cuerpo = cuerpo;
        this.parametros = new ArrayList<>();
    }

    public Funcion(String nombre, String tipoRetorno, Bloque cuerpo, List<Parametro> parametros, int linea, int columna) {
        super(linea, columna);
        this.nombre = nombre;
        this.tipoRetorno = tipoRetorno;
        this.cuerpo = cuerpo;
        this.parametros = parametros;
    }
    
    

    public String getNombre() {
        return nombre;
    }

    public String getTipoRetorno() {
        return tipoRetorno;
    }

    public Bloque getCuerpo() {
        return cuerpo;
    }

    public List<Parametro> getParametros() {
        return parametros;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
