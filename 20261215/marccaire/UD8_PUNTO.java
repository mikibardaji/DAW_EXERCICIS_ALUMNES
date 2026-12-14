/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ud8_punto;

/**
 *
 * @author Caire
 */
public class UD8_PUNTO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          

// A y B: crear puntos con coordenadas iniciales
        Punto p1 = new Punto(5, 0);
        Punto p2 = new Punto(10, 10);
        Punto p3 = new Punto(-3, 7);

       
        
// C: getters para consultar las coordenadas
        System.out.println("Punto 1: (" + p1.getX() + ", " + p1.getY() + ")");
        System.out.println("Punto 2: (" + p2.getX() + ", " + p2.getY() + ")");
        System.out.println("Punto 3: (" + p3.getX() + ", " + p3.getY() + ")");

       
        
// C: setters para cambiar coordenadas
        p1.setX(6);
        p1.setY(2);

      
        
// D: imprimir el punto, cambiar ambas coordenadas y desplazarlo
        p1.imprime();
        p1.setXY(1, 1);
        p1.desplaza(2, 5);
        p1.imprime(); // Debe mostrar (3, 6)

       
        
// D: calcular la distancia entre dos puntos
        System.out.println("Distancia entre p1 y p2: " + p1.distancia(p2));
        
    }
    
}
