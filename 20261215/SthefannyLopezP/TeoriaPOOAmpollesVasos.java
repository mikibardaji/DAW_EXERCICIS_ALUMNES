/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriapooampollesvasos;

import java.util.Scanner;
import maquinaPlenarGots.Botella;
import maquinaPlenarGots.Got;
/**
 *
 * @author sthef
 */
public class TeoriaPOOAmpollesVasos {
    public static void main(String[] args) {
        int nume;
        boolean cierto;
        Botella bottle = new Botella();
        Got glass1 = new Got();
        Got glass2 = new Got();
        Got glass3 = new Got();
        Got glass4 = new Got();
        int liquidoBotella;
        Botella plasticBottle = new Botella(1500, "Plastic");
        Scanner sc = new Scanner(System.in);
        //pruebas(bottle, glass, plasticBottle);
        //tirar liquido hasta vaciar la botella
        bottle.omplir(); //deja la botella abierta
        bottle.tancar();
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        bottle.obrir();
        while (!bottle.isVacia())
        {
         //   opcion 1 ir paso a paso  
         //     liquidoBotella = bottle.verterLiquidoEstandard();
         //     System.out.println("Estoy llenando vaso... " + glass.omplir(liquidoBotella));
         //opcion 2, aprovechar el int de verter y ponerlo en iomplir
           /* if (!glass1.isLleno())
            {
                System.out.println("Estoy llenando vaso1 se derrama... " + glass1.omplir(bottle.verterLiquidoEstandard()));
            }*/
            
             if (!glass1.isLleno())   
             {
                liquidoBotella = bottle.verterLiquidoEstandard();

                int derrame = glass1.omplir(liquidoBotella);

                if (derrame > 0)
                {
                    glass2.omplir(derrame);
                }
             }
             /*else if (!glass2.isLleno())
             {
                 System.out.println("Estoy llenando vaso2 se derrama... " + glass2.omplir(bottle.verterLiquidoEstandard()));
                 //System.out.println("Sigo vaciando la botella... " + bottle.verterLiquidoEstandard());
             }*/
             else if (!glass2.isLleno())
            {
                liquidoBotella = bottle.verterLiquidoEstandard();

                int derrame = glass2.omplir(liquidoBotella);

                if (derrame > 0)
                {
                    glass3.omplir(derrame);
                }
            }
             /*else if (!glass3.isLleno())
            {
                 System.out.println("Estoy llenando vaso3 se derrama... " + glass3.omplir(bottle.verterLiquidoEstandard()));
                 //System.out.println("Sigo vaciando la botella... " + bottle.verterLiquidoEstandard());
            }*/
             else if (!glass3.isLleno())
            {
                liquidoBotella = bottle.verterLiquidoEstandard();

                int derrame = glass3.omplir(liquidoBotella);

                if (derrame > 0)
                {
                    glass4.omplir(derrame);
                }
            }
            
             /*else if (!glass4.isLleno())
             {
                 System.out.println("Estoy llenando vaso4 se derrama... " + glass4.omplir(bottle.verterLiquidoEstandard()));
                 //System.out.println("Sigo vaciando la botella... " + bottle.verterLiquidoEstandard());
             }  */
             else if (!glass4.isLleno())
            {
                liquidoBotella = bottle.verterLiquidoEstandard();

                glass4.omplir(liquidoBotella);
            }
             
            System.out.println("El vaso1 esta a " + glass1.getMlActual());
            System.out.println("El vaso2 esta a " + glass2.getMlActual());
            System.out.println("El vaso3 esta a " + glass3.getMlActual());
            System.out.println("El vaso4 esta a " + glass4.getMlActual());
            
            System.out.println("mlActual botella " + bottle.getLiquidActual());
            System.out.print("aprieta enter para continuar... ");
            sc.nextLine(); //pausa 
        }
    }

    private static void pruebas(Botella bottle, Got glass, Botella plasticBottle) {
        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("material botella " + bottle.getMaterial());
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        System.out.println("tapon " + bottle.isCerrada());
        
        bottle.setLiquidActual(800);
        System.out.println("Le pongo 800 ml");
        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("material botella " + bottle.getMaterial());
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        System.out.println("tapon " + bottle.isCerrada());
        
        System.out.println("Plastic botle");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("material botella " + plasticBottle.getMaterial());
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        System.out.println("tapon " + plasticBottle.isCerrada());
        
        plasticBottle.setLiquidActual(800);
        System.out.println("Le pongo 800 ml");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("material botella " + plasticBottle.getMaterial());
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        System.out.println("tapon " + plasticBottle.isCerrada());    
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
