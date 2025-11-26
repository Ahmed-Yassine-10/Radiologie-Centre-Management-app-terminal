package app.Entities;

import java.util.Scanner;

public enum TypeExamen {
    RADIOGRAPHIE(50.0),
    ECHOGRAPHIE(80.0),
    MAMMOGRAPHIE(100.0),
    DOPPLER(120.0),
    SCANNER(200.0),
    IRM(300.0);

    private final double prix; // Prix de l'examen


    TypeExamen(double prix) {
        this.prix = prix;
    }

    public double getPrix() {
        return prix;
    }
}
