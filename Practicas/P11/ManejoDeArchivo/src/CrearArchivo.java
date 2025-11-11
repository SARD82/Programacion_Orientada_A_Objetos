import java.io.File;
import java.io.IOException;

public class CrearArchivo {
    public static void main(String[] args) {
        try {
            // Crear File en la ruta del archivo que el programa
            File archivo = new File("datos.txt");

            // Verificar si el archivo ya existe
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado: " + archivo.getName());
            } else {
                System.out.println("El archivo ya existe.");
            }

        } catch (IOException e) {
            System.out.println("Error creando el archivo: " + e.getMessage());
        }
    }
}