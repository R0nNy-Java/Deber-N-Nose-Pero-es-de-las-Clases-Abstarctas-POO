package com.rrparedes.abstractas;

public abstract class RutaDeTransporte {
    public String TipoDeRuta;
    public String Transporte;

    public RutaDeTransporte(String tipoDeRuta, String transporte) {
        TipoDeRuta = tipoDeRuta;
        Transporte = transporte;
    }

    public abstract String recorrer ();
}
