/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tandapenals;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class TandaPenals {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        Jugador jugador = new Jugador("Lamine");
        Porter porter = new Porter("Joan Garcia");

        int goles = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.println("\n--- Penal " + i + " ---");

            // Player trains
            jugador.entrenar();

            // Choose direction
            System.out.println("Cap a on vols xutar?");
            System.out.println("1. ESQUERRA");
            System.out.println("2. CENTRE");
            System.out.println("3. DRETA");

            int opcion = sc.nextInt();

            if (opcion == 1) {

                jugador.setDireccio(Direccio.ESQUERRA);

            } else if (opcion == 2) {

                jugador.setDireccio(Direccio.CENTRE);

            } else {

                jugador.setDireccio(Direccio.DRETA);

            }

            // Player shoots
            int fuerzaXut = jugador.xutar();

            // Goalkeeper chooses direction
            porter.decidirDireccio();

            // Goalkeeper tries to stop
            int fuerzaParada = porter.aturar();

            // Check goal or save
            if (jugador.getDireccio() != porter.getDireccio()) {

                System.out.println("GOOOOL!");
                goles++;

                porter.entrenar();

            } else if (fuerzaXut > fuerzaParada) {

                System.out.println("GOOOOL!");
                goles++;

                porter.entrenar();

            } else {

                System.out.println("ATURADA!");

            }

        }

        // Final result
        System.out.println("=== FINAL DE LA TANDA ===");
        System.out.println("Resultat final: " + goles + " gols de 5 penals.");

        sc.close();
    }

}