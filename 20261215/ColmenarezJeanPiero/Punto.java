public class Punto {

    private int x;
    private int y;

    // B1: constructor amb paràmetres
    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // C1: getters i setters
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

    // D1: mètodes útils
    public void imprime() {
        System.out.println("(" + x + ", " + y + ")");
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void desplaza(int dx, int dy) {
        x += dx;
        y += dy;
    }

    // Distància euclidiana, arrodonida perquè l'enunciat demana un int
    public int distancia(Punto p) {
        int dx = p.x - x;
        //int dx = this.getX() - p.getX();
        int dy = p.y - y;
        //int dy = this.getY() - p.getY();        
        //dx= dxX * dx;
        //dx= dxY = dy
        return (int) Math.round(Math.sqrt(dx * dx + dy * dy));
    }
}
