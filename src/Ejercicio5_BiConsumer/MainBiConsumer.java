package Ejercicio5_BiConsumer;

import java.util.*;
import java.util.function.BiConsumer;

public class MainBiConsumer {
    public static void main(String[] args) {
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", "Bogotá"),
                new Persona("María", "Medellín"),
                new Persona("Andrés", "Cali")
        );

        // BiConsumer recibe dos valores: nombre y ciudad
        BiConsumer<String, String> nombreCiudad = (n, c) ->
                System.out.println(n + " vive en " + c);

        System.out.println("Relación nombre-ciudad:");
        personas.forEach(p -> nombreCiudad.accept(p.getNombre(), p.getCiudad()));
    }
}
