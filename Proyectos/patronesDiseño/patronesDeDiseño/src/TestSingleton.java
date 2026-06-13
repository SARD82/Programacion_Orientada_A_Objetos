public class TestSingleton {

    public static void main(String[] args) {

        // Se crea la instancia
        DocumentacionEnBlanco doc1 = DocumentacionEnBlanco.getInstance();
        doc1.agregarDocumento("Orden de pedido");
        doc1.agregarDocumento("Solicitud de matriculación");

        // Se recupera la misma instancia
        DocumentacionEnBlanco doc2 = DocumentacionEnBlanco.getInstance();

        // Imprimir doc2 para demostrar que comparte los mismos datos
        System.out.println("Documentos en la documentación en blanco:");
        for (String d : doc2.getDocumentos()) {
            System.out.println("- " + d);
        }
    }
}
