/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teoriapooampollesvasos;

import maquinaPlenarGots.Botella;
import maquinaPlenarGots.got;

/**
 *
 * @author Caire
 */
public class TeoriaPOOAmpollesVasos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int nume;
        boolean cierto;

        Botella bottle = new Botella();
        got glass = new got();
        Botella plasticBotlle = new Botella(1500, "plastic");

        // pruebas(bottle,glass,plasticBotlle);

        // Tirar liquido hasta vaciar la botella
        bottle.omplir();

        System.out.println("ml actual botella " + bottle.getLiquidActual());

        while (!bottle.botellavacia())
        {
            int mlVessats = bottle.verterLiquidoEstandar();

            glass.afegirLiquid(mlVessats);

            System.out.println("Estoy vertiendo " + mlVessats + " ml");
            System.out.println("ml actual botella " + bottle.getLiquidActual());
            System.out.println("ml actual got " + glass.getLiquidoactual());

            if (glass.gotPle())
            {
                System.out.println("El got esta ple!");
            }
        }

        System.out.println("La botella esta vacia.");
    }

    private static void pruebas(Botella bottle, got glass, Botella plasticBotlle) {

        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("capacitat botella " + bottle.getLiquidActual());
        System.out.println("capacitat botella " + bottle.getMaterial());
        System.out.println("capacitat botella " + bottle.isTapon());

        bottle.setliquidactual(800);

        System.out.println("le Pongo ml " + bottle.getMlCapacitatTotal());
        System.out.println("capacitat botella " + bottle.getLiquidActual());
        System.out.println("Material botella " + bottle.getMaterial());
        System.out.println("Tapon botella " + bottle.isTapon());

        System.out.println("Plastic botle");
        System.out.println("capacitat botella " + plasticBotlle.getMlCapacitatTotal());
        System.out.println("capacitat botella " + plasticBotlle.getLiquidActual());
        System.out.println("capacitat botella " + plasticBotlle.getMaterial());
        System.out.println("capacitat botella " + plasticBotlle.isTapon());

        plasticBotlle.setliquidactual(800);

        System.out.println("Le Pongo ml " + plasticBotlle.getMlCapacitatTotal());
        System.out.println("capacitat botella " + plasticBotlle.getLiquidActual());
        System.out.println("Material botella " + plasticBotlle.getMaterial());
        System.out.println("Tapon botella " + plasticBotlle.isTapon());

        plasticBotlle.omplir();
        System.out.println("Omplo la botella");
        System.out.println("Le Pongo ml " + plasticBotlle.getMlCapacitatTotal());
        System.out.println("capacitat botella " + plasticBotlle.getLiquidActual());

        System.out.println("Gotcreat");
        System.out.println("tamanyo " + glass.getTamanyo());
        System.out.println("Material " + glass.getMaterial());
        System.out.println("Liquidoactual " + glass.getLiquidoactual());
        System.out.println("Capacidad total " + glass.getMicapacidadtotal());

        glass.omplir();
        System.out.println("getliquidoactual " + glass.getLiquidoactual());

        System.out.println("me'l bec");
        glass.beure();
        System.out.println("getliquidoactual " + glass.getLiquidoactual());
    }
}
