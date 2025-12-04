package Ejercicio6_BiFunction;

import java.util.*;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

public class MainBiFunction {
    public static void main(String[] args) {
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "Bogotá"),
                new Persona("María", 19, "Medellín"),
                new Persona("Andrés", 25, "Cali")
        );

        // BiFunction combina nombre y edad → String
        BiFunction<String, Integer, String> crearMensaje =
                (n, e) -> "Hola " + n + ", tienes " + e + " años";

        // Mapeamos a mensajes más completos
        List<String> mensajes = personas.stream()
                .map(p -> crearMensaje.apply(p.getNombre(), p.getEdad()) + " y vives en " + p.getCiudad())
                .collect(Collectors.toList());

        System.out.println("Mensajes personalizados:");
        mensajes.forEach(System.out::println);
    }
}
