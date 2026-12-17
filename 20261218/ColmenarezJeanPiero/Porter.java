package penals;

import java.util.Random;

public class Porter {

    private String nom;
    private int reflexosMinims;
    private Direccio direccio;
    private Random rand = new Random();

    // Constructor básico: solo nombre
    public Porter(String nom) {
        this.nom = nom;
        this.reflexosMinims = 50;
        this.direccio = Direccio.CENTRE;
        System.out.println("Porter creat: " + nom + " (reflexos mín: " + reflexosMinims + ")");
    }

    // Constructor completo
    public Porter(String nom, int reflexosMinims, Direccio direccio) {
        this.nom = nom;
        this.direccio = direccio;
        setReflexosMinims(reflexosMinims);
        System.out.println("Porter creat: " + nom + " (reflexos mín: " + this.reflexosMinims + ")");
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

    // Validado entre 1 y 75
    private void setReflexosMinims(int reflexos) {
        if (reflexos < 1) {
            reflexos = 1;
        }
        if (reflexos > 75) {
            reflexos = 75;
        }
        this.reflexosMinims = reflexos;
    }

    public void entrenar() {
        reflexosMinims += 3;
        if (reflexosMinims > 75) {
            reflexosMinims = 75;
        }
        System.out.println(nom + " entrena. Nous reflexos mínims: " + reflexosMinims);
    }

    public void decidirDireccio() {
        Direccio[] valors = Direccio.values();
        direccio = valors[rand.nextInt(valors.length)];
        System.out.println(nom + " decideix llançar-se a " + direccio);
    }

    public int aturar() {
        int forca = rand.nextInt(100 - reflexosMinims + 1) + reflexosMinims;
        System.out.println(nom + " intenta aturar amb força " + forca);
        return forca;
    }
}
