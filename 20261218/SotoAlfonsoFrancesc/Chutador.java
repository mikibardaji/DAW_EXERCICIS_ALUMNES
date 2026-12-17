/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejpenaltis;

import java.util.Random;

/**
 *
 * @author cescs
 */
public class Chutador {
    
    private String nom;
    private int potencia_min;
    private Direccion direccion;

    public Chutador(String nom) {
        this.nom = nom;
        this.potencia_min = 10;
        this.direccion = Direccion.CENTRO;
    }

    public Chutador(String nom, int potencia_min, Direccion direccion) {
        this.nom = nom;
        if (potencia_min >= 1 && potencia_min <= 80) {
            this.potencia_min = potencia_min;
        } else {
            this.potencia_min = 10;
        }
        this.direccion = direccion;
    }

    public String getNom() {
        return nom;
    }

    public int getPotencia_min() {
        return potencia_min;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setPotencia_min(int potencia_min) {
        if (potencia_min >= 1 && potencia_min <= 80) {
            this.potencia_min = potencia_min;
        } else {
            System.out.println("Potencia incorrecta");
        }
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public void entrenamiento() {
        System.out.println(nom + " entrena antes del chute (Potencia min: " + potencia_min + ")");
        potencia_min += 10;
        if (potencia_min > 80) {
            potencia_min = 80;
        }
        System.out.println("Nueva potenica minima: " + potencia_min);
    }

    public int Chute() {
        Random aleatorio = new Random();
        int fuerza = aleatorio.nextInt(100 - potencia_min + 1) + potencia_min;
        System.out.println(nom + " chuta hacia [" + direccion + "] con fuerza de " + fuerza);
        return fuerza;
    }
    
}
