package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Creación de objetos
        Animal animal1 = new Animal("Genérico");
        Perro perro1 = new Perro("Rocky", new Collar("rojo", "cuero"));
        Gato gato1 = new Gato("Michi");

        // Prueba de herencia y polimorfismo
        animal1.sonido(); // Sonido genérico
        perro1.sonido();  // Sonido de perro
        gato1.sonido();   // Sonido de gato

        // Prueba de composición
        Veterinaria vet = new Veterinaria(new Consultorio(5, "Planta baja"));
        vet.atender(perro1);
        vet.atender(gato1);

        // Prueba de genéricos
        Caja<Perro> cajaPerro = new Caja<>(perro1);
        System.out.println(cajaPerro);

        Caja<String> cajaString = new Caja<>("Hueso para perro");
        System.out.println(cajaString);

        // Prueba de casting
        Animal a = new Perro("Max");
        a.sonido(); // Llama al método sobrescrito

        if (a instanceof Perro) {
            Perro p = (Perro) a;
            p.moverCola(); // Método específico de Perro
        }
    }
}