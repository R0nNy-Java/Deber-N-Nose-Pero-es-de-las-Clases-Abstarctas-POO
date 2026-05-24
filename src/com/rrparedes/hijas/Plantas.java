package com.rrparedes.hijas;
import com.rrparedes.abstractas.SerVivo;

public class Plantas extends SerVivo {
    public String Ambiente;

    public Plantas(String nombre, String hibitat, String ambiente) {
        super(nombre, hibitat);
        this.Ambiente = ambiente;
    }
    public String Reporducirse (){
        return "Se reproducen por semillas";
    }

    @Override
    public String Respirar() {
        return "Este Ser Vivo hace Fotosintesis";
    }
}
