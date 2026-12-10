/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maquinaPlenarGots;

/**
 *
 * @author smo9104
 */
public class Got {
    //no hi ha main mai!!!
    private String tamanyo;
    private String material; //depende de que material , no seria aconsejable para el robot
    //public int radioBase;
    //private int alto;
    private int mlCapacitatTotal; //robot
    private int mlActual; //robot
    
    public Got()
    {
        mlCapacitatTotal = 200;
        material = "Vidre";
        mlActual = 0;
        //tamany null
        tamanyo = "Grande";
    }
    
    
    public void omplir()
    {
        this.mlActual = mlCapacitatTotal;
    }
    
    public void beure()
    {
        this.mlActual = 0;
    }

    public String getTamanyo() {
        return tamanyo;
    }

    public String getMaterial() {
        return material;
    }

    public int getMlCapacitatTotal() {
        return mlCapacitatTotal;
    }

    public int getMlActual() {
        return mlActual;
    }
    public void afegirLiquid(int ml) {
    if (ml > 0) {
        this.mlActual = this.mlActual + ml;
        if (this.mlActual > this.mlCapacitatTotal) {
            this.mlActual = this.mlCapacitatTotal;
        }
    }
    }
    
    public boolean isPle() {
    if (this.mlActual >= this.mlCapacitatTotal) {
        return true;
    } 
    else {
        return false;
    }
    }
    }

