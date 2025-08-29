/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package encapsular;

/**
 *
 * @author admin
 */
public class Encapsular {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear el libro
        libro miLibro = new libro("Cien años de soledad", "Gabriel García Márquez", 1967);

        // Intentar modificar el año con un valor inválido
        miLibro.setAñoPublicacion(-100); // Esto mostrará un mensaje de error

        // Modificar el año con un valor válido
        miLibro.setAñoPublicacion(1985);

        // Mostrar la información final
        System.out.println("📚 Información del libro:");
        System.out.println("Título: " + miLibro.getTitulo());
        System.out.println("Autor: " + miLibro.getAutor());
        System.out.println("Año de publicación: " + miLibro.getAñoPublicacion());
    }
}
    

    
    

