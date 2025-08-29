/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Mascota {
    String nombre;
    String especie;
    int edad;
    // Constructor de la clase Mascota
    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }
     // Método para mostrar la información de la mascota
    public void mostrarInfo() {
        System.out.println("--- Información de la Mascota ---");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Especie: " + this.especie);
        System.out.println("Edad: " + this.edad + " años");
        System.out.println("----------------------------------");
    }
    // Método para simular el paso del tiempo
    public void cumplirAnios() {
        this.edad += 1; // Incrementa la edad en 1
        System.out.println("¡Feliz cumpleaños, " + this.nombre + "! Ahora tiene " + this.edad + " años.");
    }
    
    
    
}
