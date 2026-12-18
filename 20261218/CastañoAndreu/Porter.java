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
public class Porter {
   private String nom;
    private int reflexosMinims;
    private Direccio direccio;

    public Porter(String nom) {
        this.nom = nom;
        this.reflexosMinims = 50;
        this.direccio = Direccio.CENTRE;
    }

    public Porter(String nom, int reflexosMinims, Direccio direccio) {
        this.nom = nom;
        if (reflexosMinims >= 1 && reflexosMinims <= 75) {
            this.reflexosMinims = reflexosMinims;
        } else {
            this.reflexosMinims = 50;
        }
        this.direccio = direccio;
    }

    public String getNom() {
        return nom;
    }

    public int getReflexosMinims() {
        return reflexosMinims;
    }

    public Direccio getDireccio() {
        return direccio;
    }

    public void setReflexosMinims(int reflexosMinims) {
        if (reflexosMinims >= 1 && reflexosMinims <= 75) {
            this.reflexosMinims = reflexosMinims;
        } else {
            System.out.println("Reflexos no vàlids!");
        }
    }

    public void setDireccio(Direccio direccio) {
        this.direccio = direccio;
    }

    public void entrenar() {
        System.out.println(nom + " entrena reflexos (Actuals: " + reflexosMinims + ")");
        reflexosMinims += 3;
        if (reflexosMinims > 75) {
            reflexosMinims = 75;
        }
        System.out.println("Nous reflexos mínims: " + reflexosMinims);
    }

    public void decidirDireccio() {
        Random random = new Random();
        Direccio[] direccions = Direccio.values();
        direccio = direccions[random.nextInt(direccions.length)];
        System.out.println(nom + " es llança a [" + direccio + "]");
    }

    public int aturar() {
        Random random = new Random();
        int forca = random.nextInt(100 - reflexosMinims + 1) + reflexosMinims;
        System.out.println(nom + " intenta aturar amb força " + forca);
        return forca;
    } 
}
