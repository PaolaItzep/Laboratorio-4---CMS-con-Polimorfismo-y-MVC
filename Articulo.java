public class Articulo extends Contenido {

    private String contenido;

    public Articulo(String titulo, Usuario autor, String contenido) {
        super(titulo, autor);
        this.contenido = contenido;
    }

    @Override
    public void publicar() {
        System.out.println("Publicando artículo: " + titulo);
    }

    @Override
    public void previsualizar() {
        System.out.println("Vista previa del artículo: " +
            contenido.substring(0, Math.min(30, contenido.length())) + "...");
    }
}
