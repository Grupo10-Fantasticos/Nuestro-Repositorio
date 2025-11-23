package service;

import model.Donacion;
import model.Donante;
import model.Familia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RegistroService {

	 private final String ARCH_DONACIONES = "donaciones.txt";
	    private final String ARCH_DONANTES = "donantes.txt";
	    private final String ARCH_FAMILIAS = "familias.txt";

	    public void registrarDonante(Donante d) throws IOException {
	        // validar DNI repetido
	        for (String linea : ArchivoService.leerArchivo(ARCH_DONANTES)) {
	            Donante exist = Donante.fromString(linea);
	            if (exist.getDni().equals(d.getDni())) {
	                System.out.println("❌ DNI ya registrado.");
	                return;
	            }
	        }
	        ArchivoService.guardarLinea(ARCH_DONANTES, d.toString());
	        System.out.println("✔ Donante registrado.");
	    }

	    public void registrarFamilia(Familia f) throws IOException {
	        for (String linea : ArchivoService.leerArchivo(ARCH_FAMILIAS)) {
	            Familia exist = Familia.fromString(linea);
	            if (exist.getCodigo().equals(f.getCodigo())) {
	                System.out.println("❌ Código ya existe.");
	                return;
	            }
	        }
	        ArchivoService.guardarLinea(ARCH_FAMILIAS, f.toString());
	        System.out.println("✔ Familia registrada.");
	    }

	    public void registrarDonacion(Donacion d) throws IOException {
	        ArchivoService.guardarLinea(ARCH_DONACIONES, d.toString());
	        System.out.println("✔ Donación registrada.");
	    }

	    public void listarDonaciones() throws IOException {
	        List<String> lineas = ArchivoService.leerArchivo(ARCH_DONACIONES);
	        System.out.println("📌 DONACIONES:");
	        for (String linea : lineas) {
	            System.out.println(linea);
	        }
	    }

	    public void listarDonantes() throws IOException {
	        System.out.println("📌 DONANTES:");
	        for (String linea : ArchivoService.leerArchivo(ARCH_DONANTES)) {
	            System.out.println(linea);
	        }
	    }

	    public void listarFamilias() throws IOException {
	        System.out.println("📌 FAMILIAS:");
	        for (String linea : ArchivoService.leerArchivo(ARCH_FAMILIAS)) {
	            System.out.println(linea);
	        }
	    }
	}