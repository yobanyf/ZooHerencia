package org.example;

public class Perro extends Animal {
    private Collar collar;

    public Perro(String nombre) {
        super(nombre);
    }

    public Perro(String nombre, Collar collar) {
        super(nombre);
        this.collar = collar;
    }

    @Override
    public void sonido() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }

    public void moverCola() {
        System.out.println(nombre + " está moviendo la cola de felicidad");
    }

    public Collar getCollar() {
        return collar;
    }

    public void setCollar(Collar collar) {
        this.collar = collar;
    }
}
