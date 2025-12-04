package Ejercicio5_BiConsumer;

public class Persona {
    private String nombre;
    private String ciudad;

    public Persona(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }

    @Override
    public String toString() {
        return nombre + " vive en " + ciudad;
    }
}
