import java.util.ArrayList;
import java.util.List;

public class DocumentacionEnBlanco {

    // Atributo estático que guarda única instancia
    private static DocumentacionEnBlanco instancia;

    // Colección de documentos de la plantilla
    private List<String> documentos;

    // Constructor privado.
    private DocumentacionEnBlanco() {
        documentos = new ArrayList<>();
    }

    // Método estático crea la instancia si no existe
    public static DocumentacionEnBlanco getInstance() {
        if (instancia == null) {
            instancia = new DocumentacionEnBlanco();
        }
        return instancia;
    }

    // Métodos del objeto
    public void agregarDocumento(String doc) {
        documentos.add(doc);
    }

    public List<String> getDocumentos() {
        return documentos;
    }
}
