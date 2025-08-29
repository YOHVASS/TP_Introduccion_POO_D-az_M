/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estudiante_s;

/**
 *
 * @author admin
 */
public class Estudiante_s {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        // 1. Instanciar a un estudiante.
        // Aquí creamos un objeto 'estudiante1' usando la clase Estudiante.
        Estudiante estudiante1 = new Estudiante("Carlos", "Pérez", "Historia", 75.5);

        // 2. Mostrar su información inicial.
        System.out.println(">>> Estado inicial del estudiante:");
        estudiante1.mostrarInfo();
       
        // 3. Aumentar su calificación.
        System.out.println("\n>>> Aumentando la calificación...");
        estudiante1.subirCalificacion(10.0);
        estudiante1.mostrarInfo();

        // 4. Disminuir su calificación.
        System.out.println("\n>>> Disminuyendo la calificación...");
        estudiante1.bajarCalificacion(5.5);
        estudiante1.mostrarInfo();
        
        // 5. Intentar una acción inválida (opcional).
        System.out.println("\n>>> Intentando bajar la calificación con un valor negativo:");
        estudiante1.bajarCalificacion(-2.0);
    }
        
}
        
