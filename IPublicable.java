/**
 * -------------------------------------------------------
 * Universidad del Valle de Guatemala
 * Programación Orientada a Objetos - Laboratorio 4
 * Tema: Polimorfismo y MVC
 * Archivo: IPublicable.java
 * Descripción: Interfaz que define el comportamiento
 *              de cualquier contenido publicable.
 * Autor: [Tu nombre]
 * Fecha: [Fecha actual]
 * -------------------------------------------------------
 */
public interface IPublicable {
    /**
     * Publica el contenido según su tipo.
     */
    void publicar();
    /**
     * Muestra una vista previa del contenido.
     */
    void previsualizar();
}
