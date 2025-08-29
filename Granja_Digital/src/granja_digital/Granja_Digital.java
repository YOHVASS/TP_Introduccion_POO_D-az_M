/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package granja_digital;

/**
 *
 * @author admin
 */
public class Granja_Digital {

    /**
     * @param args the command line arguments
     */
  

    public static void main(String[] args) {
        // Crear dos gallinas
        Gallina gallina1 = new Gallina(1);
        Gallina gallina2 = new Gallina(2);

        // Simular acciones
        gallina1.envejecer();
        gallina1.ponerHuevo();
        gallina1.ponerHuevo();

        gallina2.envejecer();
        gallina2.envejecer();
        gallina2.ponerHuevo();

        // Mostrar estado final
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }

}        

