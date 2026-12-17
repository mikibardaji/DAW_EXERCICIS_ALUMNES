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
        this.direccio = Direccio.IZQUIERDA;
        System.out.println("Jugador creado: " + nom + " (potencia mín: " + potenciaMinima + ")");
    }

    // Constructor completo
    public Jugador(String nom, int potenciaMinima, Direccio direccio) {
        this.nom = nom;
        this.direccio = direccio;
        setPotenciaMinima(potenciaMinima);
        System.out.println("Jugador creado: " + nom + " (potencia mín: " + this.potenciaMinima + ")");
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
        System.out.println(nom + " elige chutar hacia " + direccio);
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
        System.out.println(nom + " entrena. Nueva potencia mínima: " + potenciaMinima);
    }

    public int xutar() {
        int fuerza = rand.nextInt(100 - potenciaMinima + 1) + potenciaMinima;
        System.out.println(nom + " chuta a " + direccio + " con fuerza " + fuerza);
        return fuerza;
    }
}
