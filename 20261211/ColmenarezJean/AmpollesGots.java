/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jean Piero
 */
public class AmpollesGots {

    public static void main(String[] args) {
        Botella bottle = new Botella();
        Got glass = new Got();

        bottle.omplir();

        while (!bottle.isVacia()) {
            int mlVessats = bottle.verterLiquidoEstandard();
            glass.afegirLiquid(mlVessats);

            System.out.println("Estoy vertiendo " + mlVessats + "ml");
            System.out.println("Ml actual botella: " + bottle.getLiquidActual());

            if (glass.gotPle()) {
                System.out.println("El got esta ple");
            }
        }
    }
}