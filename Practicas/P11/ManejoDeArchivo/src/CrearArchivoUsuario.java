import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class CrearArchivoUsuario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del archivo (sin extensión): ");
        String nombre = sc.nextLine();
        File archivo = new File(nombre + ".txt");

        try {
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado: " + archivo.getAbsolutePath());
            } else {
                System.out.println("El archivo ya existe.");
            }
        } catch (IOException e) {
            System.out.println("Error creando el archivo: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}