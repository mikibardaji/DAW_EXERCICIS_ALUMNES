/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classe.punto;

/**
 *
 * @author gurleen
 */
public class Punto {
   private int x;
    private int y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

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

    public void imprime() {
        System.out.println("(" + x + ", " + y + ")");
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void desplaza(int dx, int dy) {
        x = x + dx;
        y = y + dy;
    }

    public int distancia(Punto p) {
        int dx = x - p.x;
        int dy = y - p.y;

        return (int) Math.sqrt(dx * dx + dy * dy);
    }
}
