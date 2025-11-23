package model;

public class Donante {

	private String nombre;
    private String dni;
    private String telefono;

    public Donante(String nombre, String dni, String telefono) {
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
    }

    public String getDni() { return dni; }

    @Override
    public String toString() {
        return nombre + ";" + dni + ";" + telefono;
    }

    public static Donante fromString(String linea) {
        String[] p = linea.split(";");
        return new Donante(p[0], p[1], p[2]);
    }
}