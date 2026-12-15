/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package a3_poo_extra;

//import clasesConAtributos.A1Punto;
import constructores.B1Punto;



/**
 *
 * @author sthef
 */
public class MainPunto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
        //A1 clasesConAtributos
        A1Punto p1 = new A1Punto();
        A1Punto p2 = new A1Punto();
        A1Punto p3 = new A1Punto();
        
            p1.x = 5;
            p1.y = 0;

            p2.x = 10;
            p2.y = 10;

            p3.x = -3;
            p3.y = 7;
            
         System.out.println("Punto 1: " + p1.x + ", " + p1.y);
         System.out.println("Punto 2: " + p2.x + ", " + p2.y);
         System.out.println("Punto 3: " + p3.x + ", " + p3.y);
         
            // Modificado

            p1.x = p1.x + 2;
            p1.y = p1.y + 3;

            p2.x = p2.x - 4;
            p2.y = p2.y - 2;

            p3.x = p3.x + 5;
            p3.y = p3.y - 1;
            
        System.out.println("Coordenadas modificadas:");

        System.out.println("Punto 1: " + p1.x + ", " + p1.y);
        System.out.println("Punto 2: " + p2.x + ", " + p2.y);
        System.out.println("Punto 3: " + p3.x + ", " + p3.y);
        */
        
        
        //B1 constructores
        
        B1Punto p1 = new B1Punto(5, 0);
        B1Punto p2 = new B1Punto(10, 10);
        B1Punto p3 = new B1Punto(-3, 7);

        System.out.println("Punto 1: " + p1.x + ", " + p1.y);
        System.out.println("Punto 2: " + p2.x + ", " + p2.y);
        System.out.println("Punto 3: " + p3.x + ", " + p3.y);
        
        
    }
    
}

        
   
