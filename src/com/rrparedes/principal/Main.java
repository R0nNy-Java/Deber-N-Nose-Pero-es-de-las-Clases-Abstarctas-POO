package com.rrparedes.principal;

import com.rrparedes.hijas.*;

public class Main {
    static void main() {
        Plantas Girasol = new Plantas("Girasol", "Campos","Tierra");
        System.out.println(Girasol.Reporducirse());
        System.out.println(Girasol.Respirar());
        System.out.println(" ");
        Laptop Asus = new Laptop("TufGaming", 1100, 17);
        System.out.println(Asus.Conectarse());
        System.out.println(Asus.Componentes());
        System.out.println(" ");
        Mesa Comedor = new Mesa("Madera", "4mx6m","Familiar");
        System.out.println(Comedor.Soprtar());
        System.out.println(Comedor.Uso());
        System.out.println(" ");
        FrutosSecos Pasas = new FrutosSecos("Pasas","Amrgo", "Mata");
        System.out.println(Pasas.Complementar());
        System.out.println(Pasas.Textura());
        System.out.println(" ");
        RutaTerreste SimonBolivar = new RutaTerreste("Caretarra", "Vhiculos", 58);
        System.out.println(SimonBolivar.Mantenimeintos());
        System.out.println(SimonBolivar.recorrer());
    }
}
