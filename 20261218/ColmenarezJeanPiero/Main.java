package penals;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Jugador jugador = new Jugador("Lamine");
        Porter porter = new Porter("Joan Garcia");
        int goles = 0;

        System.out.println("\n=== COMIENZA LA TANDA DE 5 PENALTIS ===");

        for (int i = 1; i <= 5; i++) {
            System.out.println("\n--- Penalti " + i + " ---");

            // 1. El jugador entrena justo antes de chutar
            jugador.entrenar();

            // 2. El usuario elige la dirección (repite hasta que sea válida)
            Direccio elegida = null;
            do {
                System.out.print("¿Hacia dónde quieres chutar? (izquierda / centro / derecha): ");
                String texto = sc.nextLine();
                try {
                    elegida = Direccio.valueOf(texto.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Dirección no válida, inténtalo de nuevo.");
                }
            } while (elegida == null);
            jugador.setDireccio(elegida);

            // 3. El portero elige al azar
            porter.decidirDireccio();

            // 4. Fuerzas del tiro y de la parada
            int fuerzaTiro = jugador.xutar();
            int fuerzaParada = porter.aturar();

            // 5. Resultado
            boolean mismaDireccion = jugador.getDireccio() == porter.getDireccio();

            if (!mismaDireccion || fuerzaTiro > fuerzaParada) {
                System.out.println("¡¡¡GOOOOL!!!");
                goles++;
                porter.entrenar();
            } else {
                System.out.println("¡PARADA de " + porter.getNom()
                        + "! Como la ha parado, no necesita entrenar.");
            }
        }

        System.out.println("\n=== FINAL DE LA TANDA ===");
        System.out.println("Resultado final: " + goles + " goles de 5 penaltis.");

        sc.close();
    }
}
