/**
 * -------------------------------------------------------
 * Clase Imagen
 * Representa un contenido tipo imagen con su ruta.
 * -------------------------------------------------------
 */
public class Imagen extends Contenido {

    private String rutaArchivo;

    public Imagen(String titulo, Usuario autor, String rutaArchivo) {
        super(titulo, autor);
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void publicar() {
        System.out.println("Publicando imagen: " + titulo + " (" + rutaArchivo + ")");
    }

    @Override
    public void previsualizar() {
        System.out.println("Mostrando previsualización de la imagen: " + titulo);
    }
}
