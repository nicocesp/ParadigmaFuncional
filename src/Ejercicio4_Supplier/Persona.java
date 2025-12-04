package Ejercicio4_Supplier;

import java.util.Random;

public class Persona {
    private String nombre;
    private int edad;
    private String ciudad;

    private static final String[] NOMBRES = {"Carlos", "Ana", "Luis", "Marta", "Felipe"};
    private static final String[] CIUDADES = {"Bogotá", "Cali", "Medellín", "Pereira", "Barranquilla"};

    public Persona(String nombre, int edad, String ciudad) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
    }

    public static Persona generarAleatoria() {
        Random r = new Random();
        String nombre = NOMBRES[r.nextInt(NOMBRES.length)];
        String ciudad = CIUDADES[r.nextInt(CIUDADES.length)];
        int edad = 10 + r.nextInt(60);
        return new Persona(nombre, edad, ciudad);
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años) de " + ciudad;
    }
}