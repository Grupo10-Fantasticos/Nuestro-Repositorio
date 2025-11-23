package app;

import model.Donacion;
import model.Donante;
import model.Familia;
import service.RegistroService;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RegistroService rs = new RegistroService();

        while (true) {
            System.out.println("\n===== SISTEMA DE DONACIONES - SAN JUAN DE DIOS =====");
            System.out.println("1. Registrar donante");
            System.out.println("2. Registrar familia beneficiada");
            System.out.println("3. Registrar donación");
            System.out.println("4. Listar donaciones");
            System.out.println("5. Listar donantes");
            System.out.println("6. Listar familias");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            int op = sc.nextInt();
            sc.nextLine();

            try {
                switch (op) {
                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();
                        System.out.print("DNI: ");
                        String dni = sc.nextLine();
                        System.out.print("Teléfono: ");
                        String tel = sc.nextLine();
                        rs.registrarDonante(new Donante(nom, dni, tel));
                    }

                    case 2 -> {
                        System.out.print("Código familia: ");
                        String cod = sc.nextLine();
                        System.out.print("Integrantes: ");
                        int inte = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Observaciones: ");
                        String obs = sc.nextLine();
                        rs.registrarFamilia(new Familia(cod, inte, obs));
                    }

                    case 3 -> {
                        System.out.print("ID donación: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Tipo: ");
                        String tipo = sc.nextLine();
                        System.out.print("Descripción: ");
                        String desc = sc.nextLine();
                        System.out.print("Cantidad: ");
                        int cant = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Fecha (dd/mm/aaaa): ");
                        String fecha = sc.nextLine();
                        System.out.print("Código de familia: ");
                        String famCod = sc.nextLine();

                        rs.registrarDonacion(new Donacion(id, tipo, desc, cant, fecha, famCod));
                    }

                    case 4 -> rs.listarDonaciones();
                    case 5 -> rs.listarDonantes();
                    case 6 -> rs.listarFamilias();

                    case 0 -> {
                        System.out.println("👋 Saliendo del sistema...");
                        return;
                    }

                    default -> System.out.println("Opción inválida.");
                }

            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }
    }
}