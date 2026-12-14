/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciosprogramaciónorientadaobjetos;

/**
 *
 * @author kande
 */
public class EJERCICIOSPROGRAMACIÓNORIENTADAOBJETOS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Punto p1 = new Punto(5, 0);
        Punto p2 = new Punto(10, 10);
        Punto p3 = new Punto(-3, 7);

        p1.imprime();
        p2.imprime();
        p3.imprime();

        p1.setX(8);
        p1.setY(p1.getY() + 4);

        p2.setX(p2.getX() - 3);
        p2.setY(p2.getY() * 2);

        p3.setX(p3.getX() + 5);
        p3.setY(p3.getY() - 2);

        p1.imprime();
        p2.imprime();
        p3.imprime();

        p1.setXY(5, 0);
        p2.setXY(10, 10);
        p3.setXY(-3, 7);

        p1.desplaza(2, 5);
        p2.desplaza(-4, 3);
        p3.desplaza(6, -2);

        p1.imprime();
        p2.imprime();
        p3.imprime();

        System.out.println("Coordenada X de p1: " + p1.getX());
        System.out.println("Coordenada Y de p1: " + p1.getY());

        System.out.println("Distancia entre p1 y p2: " + p1.distancia(p2));
        System.out.println("Distancia entre p2 y p3: " + p2.distancia(p3));

        p1.setX(p1.getX() + 10);
        p1.setY(p1.getY() - 3);

        p2.setX(p2.getX() * 2);
        p2.setY(p2.getY() + 1);

        p3.setX(p3.getX() - 4);
        p3.setY(p3.getY() * 2);

        p1.imprime();
        p2.imprime();
        p3.imprime();
    }
}
