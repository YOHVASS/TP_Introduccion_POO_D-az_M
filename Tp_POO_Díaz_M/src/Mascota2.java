/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Mascota2 {
    public static void main(String[] args) {
        // 1. Crear un objeto de tipo Mascota
        Mascota miMascota = new Mascota("Boby", "Perro", 2);

        // 2. Mostrar la información inicial
        System.out.println("--- Estado Inicial ---");
        miMascota.mostrarInfo();

        // 3. Simular el paso del tiempo llamando al método cumplirAnios()
        System.out.println("\nSimulando el paso del tiempo...");
        miMascota.cumplirAnios();

        // 4. Mostrar la información final para verificar el cambio
        System.out.println("\n--- Estado Final ---");
        miMascota.mostrarInfo();
    }
    
}
