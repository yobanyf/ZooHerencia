package org.example;

public class Collar {
    private String color;
    private String material;

    public Collar(String color, String material) {
        this.color = color;
        this.material = material;
    }

    @Override
    public String toString() {
        return "Collar de " + material + " color " + color;
    }
}
