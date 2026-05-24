package com.rrparedes.abstractas;

public abstract class Pc  {
    public String marca;
    public double precion;

    public Pc(String marca, double precion) {
        this.marca = marca;
        this.precion = precion;
    }
    public abstract String Componentes ();
}
