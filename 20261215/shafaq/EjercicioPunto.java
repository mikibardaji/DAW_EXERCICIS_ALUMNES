/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciopunto;

/**
 *
 * @author Usuario
 */
public class EjercicioPunto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Puntos p1 = new Puntos(5, 0);
        Puntos p2 = new Puntos(10, 10);
        Puntos p3 = new Puntos(-3, 7);
        
        System.out.println("--- INICI ---");
        System.out.print("Punto 1: ");
        p1.imprime();
        System.out.print("Punto 2: ");
        p2.imprime();
        System.out.print("Punto 3: ");
        p3.imprime();
        
         System.out.println("--- SET XY ---");
        p1.setXY(1, 1);
        System.out.print("Nuevo Punto 1: ");
        p1.imprime();
        
         System.out.println("--- DESPLAZA ---");
        p1.desplaza(2, 5);
        System.out.print("Punto 1 desplazado (2,5): ");
        p1.imprime();
        
         System.out.println("--- DISTANCIA ---");
        int d = p1.distancia(p2);
        System.out.println("Distancia entre Punto 1 y Punto 2: " + d);
    }
    
}
