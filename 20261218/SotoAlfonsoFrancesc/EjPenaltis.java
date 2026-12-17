/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejpenaltis;

import java.util.Scanner;

/**
 *
 * @author cescs
 */
public class EjPenaltis {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int goles = 0;
        Scanner teclado = new Scanner(System.in);

        Chutador chutador = new Chutador("Xavier Foster", 40, Direccion.CENTRO);
        Portero portero = new Portero("Mark Evans", 50, Direccion.DERECHA);

        

        System.out.println("=== COMIENZA LA TANDA DE PENALTIS ===");

        for (int i = 1; i <= 5; i++) {

            System.out.println("\n--- Penalti " + i + " ---");

            chutador.entrenamiento();

            System.out.print("Donde quieres chutar? (izquierda / centro / derecha): ");
            String respuesta = teclado.nextLine().toUpperCase();

            while (!respuesta.equals("IZQUIERDA") && !respuesta.equals("CENTRO") && !respuesta.equals("DERECHA")) {
                System.out.print("Direccion erronea, vuelve a ponerla: ");
                respuesta = teclado.nextLine().toUpperCase();
            }

            Direccion direccion_chute = Direccion.valueOf(respuesta);
            chutador.setDireccion(direccion_chute);

            int fuerza_chute = chutador.Chute();

            portero.decidir_direccion();

            int fuerza_parada = portero.parar();

            if (chutador.getDireccion() != portero.getDireccion() || fuerza_chute > fuerza_parada) {
                goles++;
                System.out.println("GOOOOOOOOOOOOOOOOOOOOOOOOOOOOOL!");
                portero.entrenamiento();
            } else {
                System.out.println("Parada de " + portero.getNom() + "! como la ha parado no necesita entrenamiento.");
            }
        }

        System.out.println("=== FIN DE LA TANDA ===");
        System.out.println("Resultado final: " + goles + " goles de 5 penaltis.");
        
    }
    
}
