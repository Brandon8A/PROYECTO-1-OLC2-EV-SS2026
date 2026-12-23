/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brandon
 */
public class GeneradorCuartetasZ {

    private List<Cuarteta> cuartetas;
    private GDAGrafo grafo;

    public GeneradorCuartetasZ() {
        this.cuartetas = new ArrayList<>();
    }

    public List<Cuarteta> getCuartetas() {
        return cuartetas;
    }

    public void agregarCuarteta(Cuarteta cuarteta) {
        if (cuarteta != null) {
            cuartetas.add(cuarteta);
        }
    }

    public void reiniciar() {
        cuartetas.clear();
    }

    public void setGrafo(GDAGrafo grafo) {
        this.grafo = grafo;
    }

    public GDAGrafo getGrafo() {
        return grafo;
    }
}
