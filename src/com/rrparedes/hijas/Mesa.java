package com.rrparedes.hijas;
import com.rrparedes.abstractas.Mueble;

public class Mesa extends Mueble {
    public String TipoMesa;


    public Mesa(String tipodeMaterial, String volumen, String tipoMesa) {
        super(tipodeMaterial, volumen);
        TipoMesa = tipoMesa;
        ;
    }
    public String Soprtar (){
        return "Soporta el peso de Varios Platos o Heraminetas";
    }
    @Override
    public String Uso() {
        return "Las mesas son de uso Familiar/Individual";
    }
}
