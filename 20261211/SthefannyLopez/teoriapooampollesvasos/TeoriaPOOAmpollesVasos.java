/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriapooampollesvasos;

import maquinaPlenarGots.Botella;
import maquinaPlenarGots.Got;

/**
 *
 * @author slo5996
 */
public class TeoriaPOOAmpollesVasos {
    public static void main(String[] args) {
        int nume;
        boolean cierto;
        Botella bottle = new Botella();
        Got glass = new Got();
        Botella plasticBottle = new Botella(1500, "Plastic");

        //pruebas(bottle, glass, plasticBottle);
        //tirar liquido hasta vaciar la botella
        bottle.omplir();
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        
            /*while (!bottle.isVacia())
            {
            System.out.println("Estoy vertiendo... " + bottle.verterLiquidoEstandard());
            System.out.println("mlActual botella " + bottle.getLiquidActual());
            }*/
            
            // Lleno el vaso hasta vaciar la botella
            //hago nuevo codigo
            
            while (!bottle.isVacia())
            {
                int vertidos = bottle.verterLiquidoEstandard();

                glass.llenarLiquido(vertidos);

                if (glass.isPle()) {
                    System.out.println("El vaso esta lleno");
                }

                System.out.println("mlActual got " + glass.getMlActual());
                System.out.println("mlActual botella " + bottle.getLiquidActual());
            }
    }

    private static void pruebas(Botella bottle, Got glass, Botella plasticBottle) {
        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("material botella " + bottle.getMaterial());
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        System.out.println("tapon " + bottle.isTapon());
        
        bottle.setLiquidActual(800);
        System.out.println("Le pongo 800 ml");
        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("material botella " + bottle.getMaterial());
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        System.out.println("tapon " + bottle.isTapon());
        
        System.out.println("Plastic botle");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("material botella " + plasticBottle.getMaterial());
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        System.out.println("tapon " + plasticBottle.isTapon());
        
        plasticBottle.setLiquidActual(800);
        System.out.println("Le pongo 800 ml");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("material botella " + plasticBottle.getMaterial());
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        System.out.println("tapon " + plasticBottle.isTapon());    
        plasticBottle.omplir();
        System.out.println("omplo la botella");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());        
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        
       
        System.out.println("Got creat");
        System.out.println("tamanyo " + glass.getTamanyo());
        System.out.println("Material " + glass.getMaterial());
        System.out.println("CapacitatTotal " + glass.getMlCapacitatTotal());
        System.out.println("getMlActual " + glass.getMlActual());
        System.out.println("omplo el got");
        glass.omplir();
        System.out.println("getMlActual " + glass.getMlActual());
        System.out.println("me'l bec");
        glass.beure();
        System.out.println("getMlActual " + glass.getMlActual());
    }
    
}


