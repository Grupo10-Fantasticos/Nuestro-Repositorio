package model;

// creacion de clase donacion 

public class Donacion {

	 private int id;
	    private String tipo;
	    private String descripcion;
	    private int cantidad;
	    private String fecha;
	    private String familiaCodigo;

	    public Donacion(int id, String tipo, String descripcion, int cantidad, String fecha, String familiaCodigo) {
	        this.id = id;
	        this.tipo = tipo;
	        this.descripcion = descripcion;
	        this.cantidad = cantidad;
	        this.fecha = fecha;
	        this.familiaCodigo = familiaCodigo;
	    }

	    public int getId() { return id; }
	    public String getTipo() { return tipo; }
	    public String getDescripcion() { return descripcion; }
	    public int getCantidad() { return cantidad; }
	    public String getFecha() { return fecha; }
	    public String getFamiliaCodigo() { return familiaCodigo; }

	    @Override
	    public String toString() {
	        return id + ";" + tipo + ";" + descripcion + ";" + cantidad + ";" + fecha + ";" + familiaCodigo;
	    }

	    public static Donacion fromString(String linea) {
	        String[] p = linea.split(";");
	        return new Donacion(
	                Integer.parseInt(p[0]), p[1], p[2],
	                Integer.parseInt(p[3]), p[4], p[5]
	        );
	    }
	}