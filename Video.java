/**
 * -------------------------------------------------------
 * Clase Video
 * Representa un contenido multimedia (video).
 * Ejemplo de polimorfismo: redefine el método publicar()
 * -------------------------------------------------------
 */
public class Video extends Contenido {

    private String url;

    public Video(String titulo, Usuario autor, String url) {
        super(titulo, autor);
        this.url = url;
    }

    @Override
    public void publicar() {
        System.out.println("Publicando video: " + titulo + " desde " + url);
    }

    @Override
    public void previsualizar() {
        System.out.println("Previsualizando video: " + titulo);
    }
}
