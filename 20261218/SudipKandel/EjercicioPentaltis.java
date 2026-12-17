package ejerciciopenaltis;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */




/**
 *
 * @author kande
 */


    /**
     * @param args the command line arguments
     */
    


public class EjercicioPenaltis {
 
 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // VARIABLES
        int goles = 0;
        int fuerzaXut;
        int fuerzaParada;
        String respuesta;
        Direccion direccion;

        // CREAR JUGADOR Y PORTERO
        Jugador jugador = new Jugador("Lamine");
        Portero portero = new Portero("Joan Garcia");

        // EMPIEZA EL PARTIDO
        for (int i = 1; i <= 5; i++) {

            System.out.println(" Penalti numero " + i);

            // ENTRENAR
            jugador.entrenar();

            // PEDIR DIRECCION
            System.out.println("Elige direccion: ESQUERRA, CENTRE o DRETA");
            respuesta = sc.nextLine();

            // COMPROBAR DIRECCION
            direccion = Direccion.valueOf(respuesta.toUpperCase());

            jugador.setDireccioXut(direccion);

            // CALCULAR FUERZA DEL DISPARO
            fuerzaXut = jugador.xutar();

            // EL PORTERO ELIGE DIRECCION
            portero.decidirDireccio();

            // CALCULAR FUERZA DE PARADA
            fuerzaParada = portero.aturar();

            // COMPROBAR SI ES GOL
            if (jugador.getDireccioXut() == portero.getDireccionSalto()
                    && fuerzaParada >= fuerzaXut) {

                System.out.println(" PARADA  ");

            } else {

                System.out.println(" GOOOOOOOOOOOOOOOOL");
                goles++;

                portero.entrenar();
            }
        }

        // RESULTADO FINAL
        System.out.println(" Goles conseguidos: " + goles + " de 5");
    }
}
