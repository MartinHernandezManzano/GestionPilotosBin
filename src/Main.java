import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Piloto> pilotos = new ArrayList<>();
        String archivo = "pilotos.dat";

        // 1. INTENTAR LEER ARCHIVO BINARIO
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            pilotos = (ArrayList<Piloto>) ois.readObject();
            System.out.println("Archivo leído correctamente.");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado. Se crearán pilotos por defecto.");
            // Crear pilotos iniciales
            pilotos.add(new Piloto("Alonso", "Aston Martin", 260));
            pilotos.add(new Piloto("Hamilton", "Mercedes", 310));
            pilotos.add(new Piloto("Verstappen", "Red Bull", 395));
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        // 2. MOSTRAR PILOTOS
        System.out.println("\n=== LISTA DE PILOTOS ===");
        for (Piloto p : pilotos) {
            System.out.println(p);
        }

        // 3. MENÚ DE OPCIONES (opcional, para probar métodos)
        Scanner sc = new Scanner(System.in);
        System.out.println("\n¿Qué deseas hacer?");
        System.out.println("1. Añadir piloto (Alonso)");
        System.out.println("2. Buscar piloto");
        System.out.println("3. Salir");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        switch (opcion) {
            case 1:
                añadirPiloto(pilotos);
                break;
            case 2:
                buscarPiloto(pilotos);
                break;
            case 3:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opción no válida");
        }

        // 4. GUARDAR CAMBIOS EN ARCHIVO BINARIO
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(pilotos);
            System.out.println("Cambios guardados en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // Añadir piloto (evita duplicados)
    public static void añadirPiloto(ArrayList<Piloto> pilotos) {
        String nombre = "Alonso";
        String escuderia = "Aston Martin";
        int puntos = 260;
        boolean repetido = false;

        for (Piloto p : pilotos) {
            if (p.getNombre().equals(nombre)) {
                System.out.println("El piloto " + nombre + " ya existe.");
                repetido = true;
                break;
            }
        }
        if (!repetido) {
            pilotos.add(new Piloto(nombre, escuderia, puntos));
            System.out.println("Piloto añadido: " + nombre);
        }
    }

    // Buscar piloto por nombre
    public static void buscarPiloto(ArrayList<Piloto> pilotos) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca el nombre del piloto: ");
        String nombre = sc.nextLine();
        boolean encontrado = false;

        for (Piloto p : pilotos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Piloto encontrado: " + p);
                encontrado = true;
                break; // Salir del bucle al encontrarlo
            }
        }
        if (!encontrado) {
            System.out.println("Piloto no encontrado.");
        }
    }
}