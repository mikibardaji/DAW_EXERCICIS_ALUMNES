/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package penals;

import java.util.Scanner;

/**
 *
 * @author Caire
 */
public class PENALS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          Scanner teclado = new Scanner(System.in);

        Jugador jugador = new Jugador("Lamine");
        Porter porter = new Porter("Joan Garcia");
        int gols = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.println("--- Penal " + i + " ---");

            jugador.entrenar();

            System.out.print("Elige una direccion: 1=ESQUERRA, 2=CENTRE, 3=DRETA: ");
            int opcion = teclado.nextInt();

            if (opcion == 1) {
                jugador.setDireccio(Direccio.ESQUERRA);
            } else if (opcion == 2) {
                jugador.setDireccio(Direccio.CENTRE);
            } else {
                jugador.setDireccio(Direccio.DRETA);
            }

            porter.decidirDireccio();

            int fuerzaXut = jugador.xutar();
            int fuerzaParada = porter.aturar();

            if (jugador.getDireccio() == porter.getDireccio()
                    && fuerzaParada >= fuerzaXut) {
                System.out.println("¡Paradaaaaa!");
            } else {
                System.out.println("¡Gollllllll!");
                gols++;
                porter.entrenar();
            }
        }

        System.out.println("Goles: " + gols + " de 5 penaltis.");
    }
    
}
