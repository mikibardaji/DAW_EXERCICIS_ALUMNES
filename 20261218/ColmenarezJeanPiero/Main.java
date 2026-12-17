package penals;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Jugador jugador = new Jugador("Lamine");
        Porter porter = new Porter("Joan Garcia");
        int gols = 0;

        System.out.println("\n=== COMENÇA LA TANDA DE 5 PENALS ===");

        for (int i = 1; i <= 5; i++) {
            System.out.println("\n--- Penal " + i + " ---");

            // 1. El jugador entrena justo antes de xutar
            jugador.entrenar();

            // 2. El usuario elige la dirección (repite hasta que sea válida)
            Direccio triada = null;
            do {
                System.out.print("Cap a on vols xutar? (esquerra / centre / dreta): ");
                String text = sc.nextLine();
                try {
                    triada = Direccio.valueOf(text.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Direcció no vàlida, torna-ho a provar.");
                }
            } while (triada == null);
            jugador.setDireccio(triada);

            // 3. El portero elige al azar
            porter.decidirDireccio();

            // 4. Fuerzas del tiro y de la parada
            int forcaXut = jugador.xutar();
            int forcaParada = porter.aturar();

            // 5. Resultado
            boolean mateixaDireccio = jugador.getDireccio() == porter.getDireccio();

            if (!mateixaDireccio || forcaXut > forcaParada) {
                System.out.println("GOOOOL!");
                gols++;
                porter.entrenar();
            } else {
                System.out.println("ATURADA de " + porter.getNom()
                        + "! Com que l'ha parat, no necessita entrenar.");
            }
        }

        System.out.println("\n=== FINAL DE LA TANDA ===");
        System.out.println("Resultat final: " + gols + " gols de 5 penals.");

        sc.close();
    }
}
