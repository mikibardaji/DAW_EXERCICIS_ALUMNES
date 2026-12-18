/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expenaltis;

import java.util.Random;

/**
 *
 * @author andca
 */
public class Jugador {

    private String nom;
    private int potenciaMinima;
    private Direccio direccio;

    public Jugador(String nom) {
        this.nom = nom;
        this.potenciaMinima = 10;
        this.direccio = Direccio.ESQUERRA;
    }

    public Jugador(String nom, int potenciaMinima, Direccio direccio) {
        this.nom = nom;
        if (potenciaMinima >= 1 && potenciaMinima <= 80) {
            this.potenciaMinima = potenciaMinima;
        } else {
            this.potenciaMinima = 10;
        }
        this.direccio = direccio;
    }

    public String getNom() {
        return nom;
    }

    public int getPotenciaMinima() {
        return potenciaMinima;
    }

    public Direccio getDireccio() {
        return direccio;
    }

    public void setPotenciaMinima(int potenciaMinima) {
        if (potenciaMinima >= 1 && potenciaMinima <= 80) {
            this.potenciaMinima = potenciaMinima;
        } else {
            System.out.println("Potència no vàlida!");
        }
    }

    public void setDireccio(Direccio direccio) {
        this.direccio = direccio;
    }

    public void entrenar() {
        System.out.println(nom + " entrena abans de xutar (Potència mín: " + potenciaMinima + ")");
        potenciaMinima += 10;
        if (potenciaMinima > 80) {
            potenciaMinima = 80;
        }
        System.out.println("Nova potència mínima: " + potenciaMinima);
    }

    public int xutar() {
        Random random = new Random();
        int forca = random.nextInt(100 - potenciaMinima + 1) + potenciaMinima;
        System.out.println(nom + " xuta a [" + direccio + "] amb força " + forca);
        return forca;
    }
}
