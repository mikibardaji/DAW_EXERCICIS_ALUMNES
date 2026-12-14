package ud8_punto;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Caire
 */
public class Punto {
    
     private int x;
    private int y;

    
    
    // Apartado B: constructor
    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    
    
    // Apartado C: getters y setters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    
    
    // Apartado D: métodos útiles
    public void imprime() {
        System.out.println("(" + x + ", " + y + ")");
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void desplaza(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public int distancia(Punto p) {
        double distancia = Math.sqrt(
            Math.pow(this.x - p.x, 2) + Math.pow(this.y - p.y, 2)
        );
        return (int) Math.round(distancia);
    }
}

