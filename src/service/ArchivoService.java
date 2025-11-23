package service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoService {

	public static void guardarLinea(String archivo, String texto) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true));
        bw.write(texto);
        bw.newLine();
        bw.close();
    }

    public static List<String> leerArchivo(String archivo) throws IOException {
        List<String> lineas = new ArrayList<>();
        File f = new File(archivo);

        if (!f.exists()) return lineas;

        BufferedReader br = new BufferedReader(new FileReader(f));
        String linea;

        while ((linea = br.readLine()) != null) {
            lineas.add(linea);
        }
        br.close();

        return lineas;
    }

    public static void sobrescribir(String archivo, List<String> contenido) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
        for (String linea : contenido) {
            bw.write(linea);
            bw.newLine();
        }
        bw.close();
    }
}