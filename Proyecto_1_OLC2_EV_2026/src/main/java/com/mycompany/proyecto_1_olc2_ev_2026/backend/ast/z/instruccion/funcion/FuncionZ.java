package com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.instruccion.funcion;

import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.BloqueZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.MiembroClaseZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.ast.z.estructura.TipoDatoZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.AceptaVisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.cuartetas.z.VisitanteCuartetasZ;
import com.mycompany.proyecto_1_olc2_ev_2026.backend.semantico.visitante.VisitanteSemanticoZ;
import java.util.List;

public class FuncionZ extends MiembroClaseZ implements AceptaVisitanteCuartetasZ {

    private String modificadorAcceso;
    private boolean sobrescribe;
    private TipoDatoZ tipoRetorno;
    private String nombre;
    private List<ParametroZ> parametros;
    private BloqueZ cuerpo;
    private boolean esVoid;

    public FuncionZ(
            int linea,
            int columna,
            String modificadorAcceso,
            boolean sobrescribe,
            TipoDatoZ tipoRetorno,
            String nombre,
            List<ParametroZ> parametros,
            BloqueZ cuerpo,
            boolean esVoid) {

        super(linea, columna);

        this.modificadorAcceso = modificadorAcceso;
        this.sobrescribe = sobrescribe;
        this.tipoRetorno = tipoRetorno;
        this.nombre = nombre;
        this.parametros = parametros;
        this.cuerpo = cuerpo;
        this.esVoid = esVoid;
    }

    public String getModificadorAcceso() {
        return modificadorAcceso;
    }

    public boolean isSobrescribe() {
        return sobrescribe;
    }

    public TipoDatoZ getTipoRetorno() {
        return tipoRetorno;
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

    public boolean isVoid() {
        return esVoid;
    }

    @Override
    public void accept(VisitanteSemanticoZ visitante) {
        visitante.visitarFuncion(this);
    }

    @Override
    public void accept(VisitanteCuartetasZ visitante) {
        visitante.visitarFuncion(this);
    }
}
