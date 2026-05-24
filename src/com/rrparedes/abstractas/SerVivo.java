package com.rrparedes.abstractas;

public abstract class SerVivo {
    public String Nombre;
    public String Hibitat;

    public SerVivo(String nombre, String hibitat) {
        Nombre = nombre;
        Hibitat = hibitat;
    }

    public abstract  String Respirar ();
}
