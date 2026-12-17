package penals;

import java.util.Random;

public class Porter {

    private String nom;
    private int reflejosMinimos;
    private Direccio direccio;
    private Random rand = new Random();

    // Constructor básico: solo nombre
    public Porter(String nom) {
        this.nom = nom;
        this.reflejosMinimos = 50;
        this.direccio = Direccio.CENTRO;
        System.out.println("Portero creado: " + nom + " (reflejos mín: " + reflejosMinimos + ")");
    }

    // Constructor completo
    public Porter(String nom, int reflejosMinimos, Direccio direccio) {
        this.nom = nom;
        this.direccio = direccio;
        setReflejosMinimos(reflejosMinimos);
        System.out.println("Portero creado: " + nom + " (reflejos mín: " + this.reflejosMinimos + ")");
    }

    public String getNom() {
        return nom;
    }

    public int getReflejosMinimos() {
        return reflejosMinimos;
    }

    public Direccio getDireccio() {
        return direccio;
    }

    // Validado entre 1 y 75
    private void setReflejosMinimos(int reflejos) {
        if (reflejos < 1) {
            reflejos = 1;
        }
        if (reflejos > 75) {
            reflejos = 75;
        }
        this.reflejosMinimos = reflejos;
    }

    public void entrenar() {
        reflejosMinimos += 3;
        if (reflejosMinimos > 75) {
            reflejosMinimos = 75;
        }
        System.out.println(nom + " entrena. Nuevos reflejos mínimos: " + reflejosMinimos);
    }

    public void decidirDireccio() {
        Direccio[] valores = Direccio.values();
        direccio = valores[rand.nextInt(valores.length)];
        System.out.println(nom + " decide lanzarse a " + direccio);
    }

    public int aturar() {
        int fuerza = rand.nextInt(100 - reflejosMinimos + 1) + reflejosMinimos;
        System.out.println(nom + " intenta parar con fuerza " + fuerza);
        return fuerza;
    }
}
