/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package metodogot;

/**
 *
 * @author Jean Piero
 */
public class MetodoGot {

    /**
     * @param args the command line arguments
     */
 public class Got {

    private String material;
    private String tamany;
    private final int capacitatTotal;
    private int mlActual;

    public Got() {
        capacitatTotal = 200;
        material = "Vidre";
        mlActual = 0;
        tamany = "Grande";
    }

    public String getTamany() {
        return tamany;
    }

    public String getMaterial() {
        return material;
    }

    public int getCapacitatTotal() {
        return capacitatTotal;
    }

    public int getMlActual() {
        return mlActual;
    }

    // Método para llenar: la cantidad entra como parámetro
    public int afegirLiquid(int ml) {
        this.mlActual += ml;
        if (this.mlActual > capacitatTotal) {
            this.mlActual = capacitatTotal;
        }
        return this.mlActual;
    }

    // Método de comprobación: devuelve true si está lleno
    public boolean gotPle() {
        return this.mlActual >= capacitatTotal;
    }
}
}
