/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package EjPenals;

import java.util.Scanner;

/**
 *
 * @author gurleen
 */


public class Main {

    public static void main(String[] args) {

        Scanner teclat = new Scanner(System.in);

        Jugador jugador = new Jugador("Lamine", 42, Direccio.ESQUERRA);

        Porter porter = new Porter("Joan Garcia");

        int gols = 0;

        System.out.println("COMENÇA LA TANDA DE 5 PENALS ");

        for (int i = 1; i <= 5; i++) {

            System.out.println(" Penal " + i + " ");

            jugador.entrenar();

            System.out.println("Cap a on vols xutar?" + "(esquerra / centre / dreta): ");

            String resposta = teclat.nextLine().toUpperCase();

            Direccio direccio = Direccio.valueOf(resposta);

            jugador.setDireccioXut(direccio);

            int forcaXut = jugador.xutar();

            porter.decidirDireccio();

            int forcaParada = porter.aturar();

            if (jugador.getDireccioXut() == porter.getdireccioLlancament( && forcaParada >= forcaXut) {

                System.out.println("ATURADA de " + porter.getNom() + "!");

                System.out.println("Com que l'ha parat, " + "no necessita entrenar.");

            } 
          else 
          {

                System.out.println("GOOOOL!");

                gols++;

                porter.entrenar();
            }
        }

        System.out.println("FINAL DE LA TANDA ");

        System.out.println("Resultat final: "+ gols + " gols de 5 penals.");

    }
}
