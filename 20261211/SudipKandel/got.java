/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maquinadeplanargots;

/**
 *
 * @author ska0870
 */

public class got {
    //no hi ha main mai!!!

    //material
    private String material;

    //capacidad
    private int Micapacidadtotal;

    //tamaño
    private String tamanyo;

    //liquidoactual
    private int liquidoactual;

    public void omplir()
    {
        this.liquidoactual = Micapacidadtotal;
    }

    public void beure()
    {
        liquidoactual = 0;
    }

    public got()
    {
        material = "cristal";
        Micapacidadtotal = 200;
        liquidoactual = 0;
        //tamano null
        tamanyo = "Grande";
    }

    public got(int mlCapacitat, String material)
    {
        this.material = material;
        this.Micapacidadtotal = mlCapacitat;
        liquidoactual = 0;
        tamanyo = "Grande";
    }

    public String getMaterial() {
        return material;
    }

    public int getMicapacidadtotal() {
        return Micapacidadtotal;
    }

    public String getTamanyo() {
        return tamanyo;
    }

    public int getLiquidoactual() {
        return liquidoactual;
    }

    // Añadir liquido al got
    public void afegirLiquid(int ml)
    {
        if (liquidoactual + ml > Micapacidadtotal)
        {
            liquidoactual = Micapacidadtotal;
        }
        else
        {
            liquidoactual = liquidoactual + ml;
        }
    }

    // Comprobar si el got esta lleno
    public boolean gotPle()
    {
        return (liquidoactual >= Micapacidadtotal);
    }
}
