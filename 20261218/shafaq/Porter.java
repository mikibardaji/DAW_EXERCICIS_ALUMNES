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
public class Porter {
    // Atributs
    private String nom;
    private int reflexosMinims;
    private Direccio direccio;

    // Constructor basic
    public Porter(String nom) {

        this.nom = nom;
        this.reflexosMinims = 50;
        this.direccio = Direccio.CENTRE;

        System.out.println("Porter creat: " + nom);
    }

    // Constructor complet
    public Porter(String nom, int reflexosMinims, Direccio direccio) {

        this.nom = nom;

        if (reflexosMinims >= 1 && reflexosMinims <= 75) {
            this.reflexosMinims = reflexosMinims;
        } else {
            this.reflexosMinims = 50;
        }

        this.direccio = direccio;

        System.out.println("Porter creat: " + nom);
    }

    // Getter del nom
    public String getNom() {
        return nom;
    }

    // Getter dels reflexos
    public int getReflexosMinims() {
        return reflexosMinims;
    }

    // Getter de la direccio
    public Direccio getDireccio() {
        return direccio;
    }

    // Metodo entrenar
    public void entrenar() {

        if (reflexosMinims < 75) {
            reflexosMinims = reflexosMinims + 3;
        }

        if (reflexosMinims > 75) {
            reflexosMinims = 75;
        }

        System.out.println(nom + " entrena els reflexos.");
        System.out.println("Reflexos minims: " + reflexosMinims);
    }

    // Metodo decidir direccio
    public void decidirDireccio() {

        Random random = new Random();

        int numero = random.nextInt(3);

        if (numero == 0) {
            direccio = Direccio.ESQUERRA;
        } else if (numero == 1) {
            direccio = Direccio.CENTRE;
        } else {
            direccio = Direccio.DRETA;
        }

        System.out.println(nom + " es llança a: " + direccio);
    }

    // Metodo aturar
    public int aturar() {

        Random random = new Random();

        int fuerza = random.nextInt(101 - reflexosMinims)
                + reflexosMinims;

        System.out.println(nom + " intenta aturar amb força: " + fuerza);

        return fuerza;
    }

}