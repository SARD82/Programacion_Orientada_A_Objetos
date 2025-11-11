import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class LeerArchivoUsuario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del archivo (sin extensión): ");
        String nombre = sc.nextLine();
        
        try (BufferedReader lector = new BufferedReader(new FileReader(nombre + ".txt"))) {
            System.out.println("\nContenido del archivo " + nombre + ".txt:\n");
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}