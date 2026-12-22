/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z;

import java.nio.file.Path;

/**
 *
 * @author brandon
 */
public class ContextoArchivoZ {
    private final Path rutaArchivo;
    private final Path raizProyecto;

    public ContextoArchivoZ(Path rutaArchivo, Path raizProyecto) {
        this.rutaArchivo = rutaArchivo.toAbsolutePath().normalize();
        this.raizProyecto = raizProyecto.toAbsolutePath().normalize();
    }

    public Path getRutaArchivo() {
        return rutaArchivo;
    }

    public Path getRaizProyecto() {
        return raizProyecto;
    }
}
