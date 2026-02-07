import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class SistemaPeliculas {

    static class Pelicula {
        String titulo;
        int anio;
        String genero;

        public Pelicula(String titulo, int anio, String genero) {
            this.titulo = titulo;
            this.anio = anio;
            this.genero = genero;
        }
    }

    static ArrayList<Pelicula> peliculas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE PELÍCULAS ---");
            System.out.println("1. Agregar película");
            System.out.println("2. Ordenar por año");
            System.out.println("3. Mostrar películas");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    agregarPelicula();
                    break;
                case 2:
                    ordenarPorAnio();
                    break;
                case 3:
                    mostrarPeliculas();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 4);
    }

    public static void agregarPelicula() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();

        System.out.print("Año: ");
        int anio = sc.nextInt();
        sc.nextLine();

        System.out.print("Género: ");
        String genero = sc.nextLine();

        peliculas.add(new Pelicula(titulo, anio, genero));
        System.out.println("Película agregada.");
    }

    public static void ordenarPorAnio() {
        Collections.sort(peliculas, Comparator.comparingInt(p -> p.anio));
        System.out.println("Películas ordenadas por año.");
    }

    public static void mostrarPeliculas() {
        if (peliculas.isEmpty()) {
            System.out.println("No hay películas.");
            return;
        }

        System.out.println("\n--- LISTA DE PELÍCULAS ---");
        for (Pelicula p : peliculas) {
            System.out.println(
                "Título: " + p.titulo +
                " | Año: " + p.anio +
                " | Género: " + p.genero
            );
        }
    }
}

