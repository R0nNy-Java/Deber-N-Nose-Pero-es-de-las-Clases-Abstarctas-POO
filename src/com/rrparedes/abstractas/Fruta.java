package com.rrparedes.abstractas;

public abstract class Fruta {
    public String nombre;
    public String sabor;

    public Fruta(String nombre, String sabor) {
        this.nombre = nombre;
        this.sabor = sabor;
    }

    public abstract String Textura();
}
