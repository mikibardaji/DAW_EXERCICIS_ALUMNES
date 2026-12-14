public class UD8_ProgramaPunto {

    public static void main(String[] args) {
        Punto p1 = new Punto(5, 0);
        Punto p2 = new Punto(10, 10);
        Punto p3 = new Punto(-3, 7);

        System.out.println("Punts inicials:");
        p1.imprime();
        p2.imprime();
        p3.imprime();

        // Modificació amb getters i setters
        p1.setX(p1.getX() + 2);
        p1.setY(-5);
        p2.setX(p2.getX() * 3);
        p2.setY(p2.getY() - 4);
        p3.setX(8);
        p3.setY(p3.getY() / 2);

        System.out.println("Després dels setters:");
        p1.imprime();
        p2.imprime();
        p3.imprime();

        // Prova de setXY
        p1.setXY(1, 1);
        System.out.println("p1 després de setXY(1, 1):");
        p1.imprime();

        // Prova de desplaza
        p1.desplaza(2, 5);
        System.out.println("p1 després de desplaza(2, 5):");
        p1.imprime();

        // Prova de distancia
        System.out.println("Distància entre p1 i p2: " + p1.distancia(p2));
    }
}
