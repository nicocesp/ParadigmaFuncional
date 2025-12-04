package Ejercicio1_Consumer;

import java.util.*;
import java.util.function.Consumer;

public class MainConsumer {
    public static void main(String[] args) {
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "Bogotá"),
                new Persona("María", 17, "Medellín"),
                new Persona("Andrés", 30, "Cali")
        );

        Consumer<Persona> mostrarNombre = p -> System.out.println(p.getNombre());
        System.out.println("Nombres de todas las personas:");
        personas.forEach(mostrarNombre);
    }
}