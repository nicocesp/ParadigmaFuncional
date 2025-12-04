package Ejercicio3_Function;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MainFunction {
    public static void main(String[] args) {
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "juan@example.com"),
                new Persona("María", 18, "maria@gmail.com"),
                new Persona("Andrés", 25, "andres@hotmail.com")
        );

        // Function para transformar Persona → String (solo correo)
        Function<Persona, String> obtenerCorreo = Persona::getCorreo;

        List<String> correos = personas.stream()
                .map(obtenerCorreo)
                .collect(Collectors.toList());

        System.out.println("Correos de las personas:");
        correos.forEach(System.out::println);
    }
}
