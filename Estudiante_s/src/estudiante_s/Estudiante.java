/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estudiante_s;

/**
 *
 * @author admin
 */
    
    public class Estudiante {
    // 1. Atributos: Los datos que definen a cada estudiante.
    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion;
    
 // 2. Constructor: Un método especial que se llama al crear un nuevo objeto.
    // Sirve para inicializar los atributos del estudiante.
    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }
    
// 3. Métodos requeridos: Las acciones que el estudiante puede realizar.

    // Método para mostrar toda la información del estudiante.
    public void mostrarInfo() {
        System.out.println("--- Información del Estudiante ---");
        System.out.println("Nombre: " + this.nombre + " " + this.apellido);
        System.out.println("Curso: " + this.curso);
        System.out.println("Calificación: " + this.calificacion);
        System.out.println("---------------------------------");
    }

 // Método para aumentar la calificación.
    public void subirCalificacion(double puntos) {
        if (puntos > 0) {
            this.calificacion += puntos;
            System.out.println(this.nombre + " " + this.apellido + " ha subido su calificación en " + puntos + " puntos.");
            // Opcional: Evitar que la calificación supere 100.
            if (this.calificacion > 100) {
                this.calificacion = 100;
            }
        } else {
            System.out.println("Error: Los puntos para subir la calificación deben ser un valor positivo.");
        }
    }
    
 // Método para disminuir la calificación.
    public void bajarCalificacion(double puntos) {
        if (puntos > 0) {
            this.calificacion -= puntos;
            System.out.println(this.nombre + " " + this.apellido + " ha bajado su calificación en " + puntos + " puntos.");
            // Opcional: Evitar que la calificación sea menor a 0.
            if (this.calificacion < 0) {
                this.calificacion = 0;
            }
        } else {
            System.out.println("Error: Los puntos para bajar la calificación deben ser un valor positivo.");
        }
    }
}
