/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jean Piero
 */
public class Botella {

    private int mlCapacitatTotal;
    private String material;
    private int liquidActual;
    private boolean tapon;

    public Botella() {
        mlCapacitatTotal = 1000;
        material = "Vidre";
        liquidActual = 0;
        tapon = true;
    }

    public int getLiquidActual() {
        return liquidActual;
    }

    public boolean isVacia() {
        return liquidActual <= 0;
    }

    public void omplir() {
        liquidActual = mlCapacitatTotal;
    }

    // Vierte 75 ml (o lo que quede) y devuelve cuántos ml han salido
    public int verterLiquidoEstandard() {
        int vertido = 75;
        if (vertido > liquidActual) {
            vertido = liquidActual;
        }
        liquidActual -= vertido;
        return vertido;
    }
}