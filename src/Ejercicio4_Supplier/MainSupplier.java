package Ejercicio4_Supplier;

import java.util.function.Supplier;

public class MainSupplier {
    public static void main(String[] args) {
        // Supplier que genera una persona aleatoria
        Supplier<Persona> generarPersona = Persona::generarAleatoria;

        System.out.println("Persona generada aleatoriamente:");
        System.out.println(generarPersona.get());
    }
}
