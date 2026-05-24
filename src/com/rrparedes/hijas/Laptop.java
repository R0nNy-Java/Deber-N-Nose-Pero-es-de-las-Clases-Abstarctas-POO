package com.rrparedes.hijas;
import com.rrparedes.abstractas.Pc;

public class Laptop extends Pc {
    public double TamañoP;

    public Laptop(String marca, double precion, double tamañoP) {
        super(marca, precion);
        TamañoP = tamañoP;
    }
    public String Conectarse (){
        return "Se Puede Conectar a Internet";
    }
    @Override
    public String Componentes() {
        return "Este Tipo de PC/Laptops tiene COmponentes mas Pequeños y Soldados";
    }
}
