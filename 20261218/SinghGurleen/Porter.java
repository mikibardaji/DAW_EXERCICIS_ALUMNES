/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package EjPenals;

import java.util.Random;

/**
 *
 * @author gurleen
 */

public class Porter {

    private String nom;
    private int reflexosMinims;
    private Direccio direccioLlançament;

    // Constructor basic
    public Porter(String nom) {
        this.nom = nom;
        this.reflexosMinims = 50;
        this.direccioLlançament = Direccio.CENTRE;
    }

    public Porter(String nom, int reflexosMinims, Direccio direccioLlancament) {

        this.nom = nom;
        setReflexosMinims(reflexosMinims);
        this.direccioLlancament = direccioLlancament;
    }

    public void entrenar() {

        reflexosMinims += 3;

        if (reflexosMinims > 75) {
            reflexosMinims = 75;
        }

        System.out.println(no + " entrena els reflexos. Nou minim: "+ reflexosMinims);
    }

    public void decidirDireccio() {

        Random random = new Random();

        Direccio[] direccions = Direccio.values();

        int posicio = random.nextInt(direccions.length);

        direccioLlancament = direccions[posicio];

        System.out.println(nom + " es llença a [" + direccioLlancament + "]");
    }

    public int aturar() {

        Random random = new Random();

        int forca = random.nextInt(101 - reflexosMinims + reflexosMinims;

        System.out.println(nom + " intenta aturar amb força " + forca);

        return forca;
    }

    public String getNom() {
        return nom;
    }

    public int getReflexosMinims() {
        return reflexosMinims;
    }

    public Direccio getDireccioLlançament() {
        return direccioLlancament;
    }

    public void setReflexosMinims(int reflexosMinims) {

        if (reflexosMinims >= 1 && reflexosMinims <= 75) {
            this.reflexosMinims = reflexosMinims;
        } else {
            throw new IllegalArgumentException("Els reflexos han d'estar entre 1 i 75");
        }
    }

    public void setDireccioLlançament(Direccio direccio) {
        this.direccioLlancament = direccio;
    }
}

