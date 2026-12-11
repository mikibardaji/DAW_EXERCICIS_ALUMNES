/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maquinaPlenarGots;

/**
 *
 * @author slo5996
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
    /**
     * llenarLiquido pone el liquido posible en el vaso
     * 
     * 
     * 
     */
    
    //Añado dos nuevos metodos
    public void llenarLiquido(int ml) {
    mlActual = mlActual + ml;

            if (mlActual > mlCapacitatTotal) {
                mlActual = mlCapacitatTotal;
            }
    }
    
    public boolean isPle() {
        if (mlActual == mlCapacitatTotal) {
            return true;
        } else {
            return false;
        }
    }
    
    
}


