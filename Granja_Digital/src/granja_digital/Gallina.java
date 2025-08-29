/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package granja_digital;

/**
 *
 * @author admin
 */
public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;

    // Constructor
    public Gallina(int idGallina) {
        this.idGallina = idGallina;
        this.edad = 0;
        this.huevosPuestos = 0;
    }

    // Método para poner un huevo
    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("🥚 Gallina " + idGallina + " ha puesto un huevo.");
    }
    // Método para envejecer
    public void envejecer() {
        edad++;
        System.out.println("🕰️ Gallina " + idGallina + " ha envejecido. Edad actual: " + edad);
    }

    // Método para mostrar el estado
    public void mostrarEstado() {
        System.out.println("📋 Estado de la Gallina " + idGallina + ": Edad = " + edad + ", Huevos puestos = " + huevosPuestos);
    }
}
    

