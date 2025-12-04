package Ejercicio2_Predicate;

import java.util.*;
import java.util.function.Predicate;

public class MainPredicate {
    public static void main(String[] args) {
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22),
                new Persona("María", 17),
                new Persona("Andrés", 30),
                new Persona("Sofía", 15),
                new Persona("Laura", 19)
        );

        // Predicate para saber si una persona es mayor de edad
        Predicate<Persona> esMayor = p -> p.getEdad() >= 18;

        System.out.println("Personas mayores de edad:");
        personas.stream()
                .filter(esMayor)
                .forEach(p -> System.out.println(p.getNombre() + " tiene " + p.getEdad() + " años"));
    }
}
