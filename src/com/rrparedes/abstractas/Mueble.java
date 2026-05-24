package com.rrparedes.abstractas;

public abstract class Mueble {
    public String TipodeMaterial;
    public String Volumen;

    public Mueble(String tipodeMaterial, String volumen) {
        TipodeMaterial = tipodeMaterial;
        Volumen = volumen;
    }

    public abstract String Uso ();
}
