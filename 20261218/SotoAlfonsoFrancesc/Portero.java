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
public class Portero {
    
    private String nom;
    private int reflejos_min;
    private Direccion direccion;

    public Portero(String nom) {
        this.nom = nom;
        this.reflejos_min = 50;
        this.direccion = Direccion.IZQUIERDA;
    }

    public Portero(String nom, int reflejos_min, Direccion direccion) {
        this.nom = nom;
        if (reflejos_min >= 1 && reflejos_min <= 75) {
            this.reflejos_min = reflejos_min;
        } else {
            this.reflejos_min = 50;
        }
        this.direccion = direccion;
    }

    public String getNom() {
        return nom;
    }

    public int getReflejos_min() {
        return reflejos_min;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setReflejos_min(int reflejos_min) {
        if (reflejos_min >= 1 && reflejos_min <= 75) {
            this.reflejos_min = reflejos_min;
        } else {
            System.out.println("Reflejos incorrectos");
        }
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public void entrenamiento() {
        System.out.println(nom + " entrenamiento de reflejos (Actuales: " + reflejos_min + ")");
        reflejos_min += 3;
        if (reflejos_min > 75) {
            reflejos_min = 75;
        }
        System.out.println("Nuevos reflejos minimos: " + reflejos_min);
    }

    public void decidir_direccion() {
        Random aleatorio = new Random();
        Direccion[] direccions = Direccion.values();
        direccion = direccions[aleatorio.nextInt(direccions.length)];
        System.out.println(nom + " se lanza a [" + direccion + "]");
    }

    public int parar() {
        Random aleatorio = new Random();
        int fuerza = aleatorio.nextInt(100 - reflejos_min + 1) + reflejos_min;
        System.out.println(nom + " intenta parar con una fuerza de " + fuerza);
        return fuerza;
    }
    
}
