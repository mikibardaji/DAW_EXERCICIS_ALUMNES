package penals;

import java.util.Random;

public class Jugador {

    private String nom;
    private int potenciaMinima;
    private Direccio direccio;
    private Random rand = new Random();

    // Constructor básico: solo nombre
    public Jugador(String nom) {
        this.nom = nom;
        this.potenciaMinima = 10;
        this.direccio = Direccio.ESQUERRA;
        System.out.println("Jugador creat: " + nom + " (potència mín: " + potenciaMinima + ")");
    }

    // Constructor completo
    public Jugador(String nom, int potenciaMinima, Direccio direccio) {
        this.nom = nom;
        this.direccio = direccio;
        setPotenciaMinima(potenciaMinima);
        System.out.println("Jugador creat: " + nom + " (potència mín: " + this.potenciaMinima + ")");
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

    public void setDireccio(Direccio direccio) {
        this.direccio = direccio;
        System.out.println(nom + " tria xutar cap a " + direccio);
    }

    // Validada entre 1 y 80
    private void setPotenciaMinima(int potencia) {
        if (potencia < 1) {
            potencia = 1;
        }
        if (potencia > 80) {
            potencia = 80;
        }
        this.potenciaMinima = potencia;
    }

    public void entrenar() {
        potenciaMinima += 10;
        if (potenciaMinima > 80) {
            potenciaMinima = 80;
        }
        System.out.println(nom + " entrena. Nova potència mínima: " + potenciaMinima);
    }

    public int xutar() {
        int forca = rand.nextInt(100 - potenciaMinima + 1) + potenciaMinima;
        System.out.println(nom + " xuta a " + direccio + " amb força " + forca);
        return forca;
    }
}
