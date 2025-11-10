/**
 * -------------------------------------------------------
 * Clase Main
 * Simula la vista del CMS en consola.
 * Permite probar las funcionalidades del sistema.
 * -------------------------------------------------------
 */
public class Main {
    public static void main(String[] args) {
        Usuario admin = new Usuario("Ana", Rol.ADMIN);
        Usuario editor = new Usuario("Pablo", Rol.EDITOR);

        Articulo art = new Articulo("Introducción a la POO", editor, "La POO es un paradigma basado en objetos...");
        Video vid = new Video("Clase 1", admin, "/videos/clase1.mp4");
        Imagen img = new Imagen("Logo del curso", admin, "/imagenes/logo.png");

        ContenidoController controller = new ContenidoController();
        controller.crearContenido(art);
        controller.crearContenido(vid);
        controller.crearContenido(img);

        controller.listarContenidos();

        System.out.println("\nIntentando publicar como editor:");
        controller.publicarContenido(art, editor);

        System.out.println("\nPublicando como admin:");
        controller.publicarContenido(vid, admin);
    }
}
