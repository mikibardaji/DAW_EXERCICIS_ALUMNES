/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MaquinaPlenarGots;

/**
 *
 * @author aer5219
 */
public class Got {

    // material
    private String material;
    // tamany
    private String tamany;
    // capacitatTotal
    private final int capacitatTotal;
    // liquidActual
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

    public void omplir() {
        this.mlActual = capacitatTotal;
    }

    public int afegirLiquid(int ml) {
        this.mlActual += ml;

        if (this.mlActual > capacitatTotal) {
            this.mlActual = capacitatTotal;
        }

        return this.mlActual;
    }

    public boolean gotPle() {
        return this.mlActual >= capacitatTotal;
    }

    public void beure() {
        this.mlActual = 0;
    }
}
