/**
 * -------------------------------------------------------
 * Clase abstracta Contenido
 * Representa el modelo base de cualquier tipo de contenido
 * dentro del sistema CMS (artículos, videos, imágenes).
 * -------------------------------------------------------
 */
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Contenido implements IPublicable {
    // Atributos comunes a todos los contenidos
    protected UUID id;
    protected String titulo;
    protected Usuario autor;
    protected LocalDateTime fechaCreacion;

    /**
     * Constructor base para inicializar el contenido.
     */

    public Contenido(String titulo, Usuario autor) {
        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.autor = autor;
        this.fechaCreacion = LocalDateTime.now();
    }
    // Getters básicos
    public UUID getId() { return id; }
    public String getTitulo() { return titulo; }
    public Usuario getAutor() { return autor; }
}
