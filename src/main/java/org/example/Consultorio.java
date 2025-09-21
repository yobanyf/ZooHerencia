package org.example;

public class Consultorio {
    private int numero;
    private String ubicacion;

    public Consultorio(int numero, String ubicacion) {
        this.numero = numero;
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Consultorio #" + numero + " ubicado en " + ubicacion;
    }
}
