/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.simbolos;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.z.tipos.TipoSemanticoZ;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brandon
 */
public class SimboloZ {

    public enum Categoria {
        CLASE,
        ATRIBUTO,
        METODO,
        CONSTRUCTOR,
        VARIABLE,
        PARAMETRO
    }

    private String nombre;
    private Categoria categoria;
    private TipoSemanticoZ tipo;
    private String ambito;
    private String modificadorAcceso;
    private String clasePadre;
    private List<TipoSemanticoZ> parametros;
    private boolean sobrescribe;
    private boolean esVoid;

    public SimboloZ(
            String nombre,
            Categoria categoria,
            TipoSemanticoZ tipo,
            String ambito,
            String modificadorAcceso) {

        this.nombre = nombre;
        this.categoria = categoria;
        this.tipo = tipo;
        this.ambito = ambito;
        this.modificadorAcceso = modificadorAcceso;

        this.parametros = new ArrayList<>();
        this.sobrescribe = false;
        this.esVoid = false;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public TipoSemanticoZ getTipo() {
        return tipo;
    }

    public String getAmbito() {
        return ambito;
    }

    public String getModificadorAcceso() {
        return modificadorAcceso;
    }

    public String getClasePadre() {
        return clasePadre;
    }

    public List<TipoSemanticoZ> getParametros() {
        return new ArrayList<>(parametros);
    }

    public boolean isSobrescribe() {
        return sobrescribe;
    }

    public boolean isVoid() {
        return esVoid;
    }

    public void setClasePadre(String clasePadre) {
        this.clasePadre = clasePadre;
    }

    public void setParametros(List<TipoSemanticoZ> parametros) {
        this.parametros = new ArrayList<>(parametros);
    }

    public void setSobrescribe(boolean sobrescribe) {
        this.sobrescribe = sobrescribe;
    }

    public void setVoid(boolean esVoid) {
        this.esVoid = esVoid;
    }

    public String getFirma() {

        if (categoria != Categoria.METODO && categoria != Categoria.CONSTRUCTOR) {
            return nombre;
        }

        StringBuilder firma = new StringBuilder(nombre);
        firma.append("(");

        for (int i = 0; i < parametros.size(); i++) {

            firma.append(parametros.get(i).getNombreCompleto());

            if (i < parametros.size() - 1) {
                firma.append(", ");
            }
        }

        firma.append(")");

        return firma.toString();
    }

    @Override
    public String toString() {

        return "SimboloZ{"
                + "nombre='" + nombre + '\''
                + ", categoria=" + categoria
                + ", tipo=" + tipo
                + ", ambito='" + ambito + '\''
                + ", firma='" + getFirma() + '\''
                + '}';
    }
}
