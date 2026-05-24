package com.rrparedes.hijas;

import com.rrparedes.abstractas.RutaDeTransporte;

public class RutaTerreste extends RutaDeTransporte {
    public int distancia;

    public RutaTerreste(String tipoDeRuta, String transporte, int distancia) {
        super(tipoDeRuta, transporte);
        this.distancia = distancia;
    }
    public String Mantenimeintos (){
        return ("Tiene mantimiento cada año");
    }
    @Override
    public String recorrer() {
        return "Aproximadamente  75.000 al dia";
    }
}
