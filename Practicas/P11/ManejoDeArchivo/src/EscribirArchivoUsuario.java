import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class EscribirArchivoUsuario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del archivo (sin extensión): ");
        String nombre = sc.nextLine();

        try (PrintWriter escritor = new PrintWriter(new FileWriter(nombre + ".txt", true))) {
            System.out.println("Escriba el texto que desea guardar (escriba 'salir' para terminar):");
            String linea;
            while (true) {
                linea = sc.nextLine();
                if (linea.equalsIgnoreCase("salir")) break;
                escritor.println(linea);
            }
            System.out.println("Texto guardado en " + nombre + ".txt");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}