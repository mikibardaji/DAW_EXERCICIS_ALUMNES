/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package EjPenals;

import java.util.Random;

/**
 *
 * @author gurleen
 */

public class Jugador {

    private String nom;
    private int potenciaMinima;
    private Direccio direccioXut;

    public Jugador(String nom) {
        this.nom = nom;
        this.potenciaMinima = 10;
        this.direccioXut = Direccio.ESQUERRA;
    }

    public Jugador(String nom, int potenciaMinima,
                   Direccio direccioXut) {

        this.nom = nom;
        setPotenciaMinima(potenciaMinima);
        this.direccioXut = direccioXut;
    }

    public void entrenar() {

        potenciaMinima += 10;

        if (potenciaMinima > 80) {
            potenciaMinima = 80;
        }

        System.out.println(nom + " entrena. Potencia minima: "
                + potenciaMinima);
    }

    public int xutar() {

        Random random = new Random();

        int forca = random.nextInt(101 - potenciaMinima)
                + potenciaMinima;

        System.out.println(nom + " xuta a [" + direccioXut
                + "] amb força " + forca);

        return forca;
    }

    public String getNom() {
        return nom;
    }

    public int getPotenciaMinima() {
        return potenciaMinima;
    }

    public Direccio getDireccioXut() {
        return direccioXut;
    }

    public void setPotenciaMinima(int potenciaMinima) {

        if (potenciaMinima >= 1 && potenciaMinima <= 80) {
            this.potenciaMinima = potenciaMinima;
        } else {
            throw new IllegalArgumentException(
                    "La potencia ha d'estar entre 1 i 80");
        }
    }

    public void setDireccioXut(Direccio direccioXut) {
        this.direccioXut = direccioXut;
    }
}

