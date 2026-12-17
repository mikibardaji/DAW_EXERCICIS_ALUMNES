/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopenaltis;

import java.util.Random;

/**
 *
 * @author kande
 */



public class Jugador {

    // VARIABLES
    private String nom;
    private int minimaPotencia;
    private Direccion direccioXut;

    // CONSTRUCTOR BASICO
    // Se crea el jugador con nombre, potencia inicial 10 y direccion izquierda
    public Jugador(String nom) {
        this.nom = nom;
        this.minimaPotencia = 10;
        this.direccioXut = Direccion.ESQUERRA;
    }

    // GETTERS
    public String getNom() {
        return nom;
    }

    public int getMinimaPotencia() {
        return minimaPotencia;
    }

    public Direccion getDireccioXut() {
        return direccioXut;
    }

    // SETTER
    public void setDireccioXut(Direccion direccioXut) {
        this.direccioXut = direccioXut;
    }

    // ENTRENAR
    // Aumenta la potencia en 10 sin superar el limite de 80
    public void entrenar() {

        minimaPotencia = minimaPotencia + 10;

        if (minimaPotencia > 80) {
            minimaPotencia = 80;
        }

        System.out.println("Nueva potencia minima: " + minimaPotencia);
    }

    // Chutar
    // Genera una fuerza aleatoria entre la potencia minima y 100
    public int xutar() {

        Random random = new Random();

        int forcaXut = random.nextInt(101 - minimaPotencia) + minimaPotencia;

        System.out.println(nom + " ha chutado con una fuerza de " + forcaXut);

        return forcaXut;
    }
}
