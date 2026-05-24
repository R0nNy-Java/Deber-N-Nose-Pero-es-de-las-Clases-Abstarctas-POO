package com.rrparedes.hijas;
import com.rrparedes.abstractas.Fruta;

public class FrutosSecos extends Fruta {
    public String planta;

    public FrutosSecos(String nombre, String sabor, String planta) {
        super(nombre, sabor);
        this.planta = planta;
    }
    public String Complementar(){
        return "Es bueno Para ensaladas de frutas";
    }
    @Override
    public String Textura() {
        return "Estas frutas Son Por lo son secas ";
    }
}
