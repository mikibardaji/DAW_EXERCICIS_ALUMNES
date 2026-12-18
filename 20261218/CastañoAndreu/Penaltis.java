/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package expenaltis;

import java.util.Scanner;

/**
 *
 * @author andca
 */
public class ExPenaltis {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner teclat = new Scanner(System.in);

        Jugador jugador = new Jugador("Lamine", 32, Direccio.ESQUERRA);
        Porter porter = new Porter("Joan Garcia", 50, Direccio.CENTRE);

        int gols = 0;

        System.out.println("\n=== COMENÇA LA TANDA DE 5 PENALS ===");

        for (int i = 1; i <= 5; i++) {

            System.out.println("\n--- Penal " + i + " ---");

            jugador.entrenar();

            System.out.print("Cap a on vols xutar? (esquerra / centre / dreta): ");
            String resposta = teclat.nextLine().toUpperCase();

            while (!resposta.equals("ESQUERRA") && !resposta.equals("CENTRE") && !resposta.equals("DRETA")) {
                System.out.print("Direcció incorrecta! Torna-ho a provar: ");
                resposta = teclat.nextLine().toUpperCase();
            }

            Direccio direccioXut = Direccio.valueOf(resposta);
            jugador.setDireccio(direccioXut);

            int forcaXut = jugador.xutar();

            porter.decidirDireccio();

            int forcaParada = porter.aturar();

            if (jugador.getDireccio() != porter.getDireccio() || forcaXut > forcaParada) {
                gols++;
                System.out.println("GOOOOL!");
                porter.entrenar();
            } else {
                System.out.println("ATURADA de " + porter.getNom() + "! Com que l'ha parat, no necessita entrenar.");
            }
        }

        System.out.println("\n=== FINAL DE LA TANDA ===");
        System.out.println("Resultat final: " + gols + " gols de 5 penals.");


    }
    
}
