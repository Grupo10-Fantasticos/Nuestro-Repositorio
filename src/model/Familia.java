package model;

public class Familia {


    private String codigo;
    private int integrantes;
    private String observaciones;

    public Familia(String codigo, int integrantes, String observaciones) {
        this.codigo = codigo;
        this.integrantes = integrantes;
        this.observaciones = observaciones;
    }

    public String getCodigo() { return codigo; }

    @Override
    public String toString() {
        return codigo + ";" + integrantes + ";" + observaciones;
    }

    public static Familia fromString(String linea) {
        String[] p = linea.split(";");
        return new Familia(p[0], Integer.parseInt(p[1]), p[2]);
    }
}