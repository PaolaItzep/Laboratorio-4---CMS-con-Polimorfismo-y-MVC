/**
 * -------------------------------------------------------
 * Clase ContenidoController
 * Controlador encargado de coordinar las acciones del CMS:
 * crear, listar y publicar contenidos.
 * -------------------------------------------------------
 */
import java.util.ArrayList;
import java.util.List;

public class ContenidoController {
    private List<Contenido> contenidos = new ArrayList<>();

    public void crearContenido(Contenido c) {
        contenidos.add(c);
        System.out.println("Contenido creado: " + c.getTitulo());
    }

    public void listarContenidos() {
        System.out.println("=== Lista de Contenidos ===");
        for (Contenido c : contenidos) {
            System.out.println("- " + c.getTitulo() + " (" + c.getClass().getSimpleName() + ")");
        }
    }

    public void publicarContenido(Contenido c, Usuario u) {
        if (u.getRol() == Rol.ADMIN) {
            c.publicar();
        } else {
            System.out.println("El usuario " + u.getNombre() + " no tiene permiso para publicar.");
        }
    }
}
