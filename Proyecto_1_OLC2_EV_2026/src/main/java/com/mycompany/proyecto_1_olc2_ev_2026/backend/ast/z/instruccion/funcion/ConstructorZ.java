package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.MiembroClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class ConstructorZ extends MiembroClaseZ implements AceptaVisitanteCuartetasZ {

    private String modificadorAcceso;
    private String nombre;
    private List<ParametroZ> parametros;
    private BloqueZ cuerpo;

    public ConstructorZ(
            int linea,
            int columna,
            String modificadorAcceso,
            String nombre,
            List<ParametroZ> parametros,
            BloqueZ cuerpo) {

        super(linea, columna);

        this.modificadorAcceso = modificadorAcceso;
        this.nombre = nombre;
        this.parametros = parametros;
        this.cuerpo = cuerpo;
    }

    public String getModificadorAcceso() {
        return modificadorAcceso;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ParametroZ> getParametros() {
        return parametros;
    }

    public BloqueZ getCuerpo() {
        return cuerpo;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarConstructor(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarConstructor(this);
    }
}
