import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerArchivo {
    public static void main(String[] args) {
        try {
            // Abrir el archivo datos.txt para lectura
            BufferedReader lector = new BufferedReader(new FileReader("datos.txt"));
            
            String linea;
            System.out.println("Contenido del archivo:");
            
            // Leer línea por línea hasta llegar al final
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }

            lector.close(); // Cerrar el archivo
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}