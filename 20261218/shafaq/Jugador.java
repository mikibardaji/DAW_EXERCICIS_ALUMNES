/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tandapenals;

import java.util.Random;

/**
 *
 * @author Usuario
 */
public class Jugador {
   private String nom;
    private int potenciaMinima;
    private Direccio direccio;

    // Constructor basic
    public Jugador(String nom) {
        this.nom = nom;
        this.potenciaMinima = 10;
        this.direccio = Direccio.ESQUERRA;
    }

    // Constructor complet
    public Jugador(String nom, int potenciaMinima, Direccio direccio) {
        this.nom = nom;

        if (potenciaMinima >= 1 && potenciaMinima <= 80) {
            this.potenciaMinima = potenciaMinima;
        } else {
            this.potenciaMinima = 10;
        }

        this.direccio = direccio;
    }

    // Getter del nom
    public String getNom() {
        return nom;
    }

    // Getter de la potencia minima
    public int getPotenciaMinima() {
        return potenciaMinima;
    }

    // Getter de la direccio
    public Direccio getDireccio() {
        return direccio;
    }

    // Setter de la direccio
    public void setDireccio(Direccio direccio) {
        this.direccio = direccio;
    }

    // Metodo entrenar
    public void entrenar() {

        if (potenciaMinima < 80) {
            potenciaMinima = potenciaMinima + 10;
        }

        if (potenciaMinima > 80) {
            potenciaMinima = 80;
        }

        System.out.println("El jugador entrena.");
        System.out.println("Potencia minima: " + potenciaMinima);
    }

    // Metodo xutar
    public int xutar() {

        Random random = new Random();

        int fuerza = random.nextInt(101 - potenciaMinima)
                + potenciaMinima;

        System.out.println(nom + " xuta amb força: " + fuerza);

        return fuerza;
    }
}




