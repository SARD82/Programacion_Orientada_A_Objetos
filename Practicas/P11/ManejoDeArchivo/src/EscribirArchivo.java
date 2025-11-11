import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class EscribirArchivo {
    public static void main(String[] args) {
        try {
            // FileWriter abre el archivo en modo escritura
            // Si el archivo no existe, se crea automáticamente
            FileWriter fw = new FileWriter("datos.txt", true); // true = modo append (agregar texto)
            PrintWriter escritor = new PrintWriter(fw);

            escritor.println("Nueva línea agregada al archivo.");
            escritor.println("Esto es un ejemplo de escritura en Java.");
            escritor.println("Fin del texto.");

            escritor.close();
            fw.close();

            System.out.println("Se escribió en datos.txt");

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
}