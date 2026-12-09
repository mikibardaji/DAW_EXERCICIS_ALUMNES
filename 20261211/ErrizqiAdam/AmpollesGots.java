/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ampollesgots;

import MaquinaPlenarGots.Botella; 
import MaquinaPlenarGots.Got;
import java.util.Scanner;

/**
 *
 * @author aer5219
 */
public class AmpollesGots {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int nume;
        boolean cierto;
        Botella bottle = new Botella();
        Got glass = new Got();
        Botella plasticBottle = new Botella(1500, "Plastic");
        pruebas(bottle, glass, plasticBottle);
        
        bottle.omplir();
        
        while(!bottle.isVacia()){
            int mlVessats = bottle.verterLiquidoEstandard();
            
            glass.afegirLiquid(mlVessats);
            
            System.out.println("Estoy vertiendo " + bottle.verterLiquidoEstandard() + "ml");
            System.out.println("Ml actual " + bottle.getLiquidActual());
        
            if(glass.gotPle()){
                System.out.println("El got esta ple");
            }
        }
    
    }
    private static void pruebas(Botella bottle, Got glass, Botella plasticBottle) {
        System.out.println("Capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("Material botella " + bottle.getMaterial());
        System.out.println("Ml Actual botella " + bottle.getLiquidActual());
        System.out.println("Tapon botella " + bottle.isTapon());

        bottle.setLiquidActual(800);

        System.out.println("+800ml");
        System.out.println("Capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("Material botella " + bottle.getMaterial());
        System.out.println("Ml Actual botella " + bottle.getLiquidActual());
        System.out.println("Tapon botella " + bottle.isTapon());

        System.out.println("Plastic bottle");
        System.out.println("Capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("Material botella " + plasticBottle.getMaterial());
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());
        System.out.println("Tapon botella " + plasticBottle.isTapon());

        plasticBottle.setLiquidActual(800);

        System.out.println("+800ml");
        System.out.println("Capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("Material botella " + plasticBottle.getMaterial());
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());
        System.out.println("Tapon botella " + plasticBottle.isTapon());

        plasticBottle.omplir();
        System.out.println("omplo botella");
        System.out.println("Capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());

        System.out.println("GOT");
        System.out.println("Material got " + glass.getMaterial());
        System.out.println("Capacitat got " + glass.getCapacitatTotal());
        System.out.println("Tamany got " + glass.getTamany());
        System.out.println("Ml Actual got " + glass.getMlActual());

        glass.omplir();
        System.out.println("*Got omplit");
        System.out.println("Ml Actual got " + glass.getMlActual());

        glass.beure();
        System.out.println("*Got begut");
        System.out.println("Ml Actual got " + glass.getMlActual());

        System.out.println("Antes de vertir");
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());
        System.out.println("Botella vacia " + plasticBottle.isVacia());

        plasticBottle.verterLiquidoEstandard();
        System.out.println("Liquido vertido (-75ml)");
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());
        System.out.println("Botella vacia " + plasticBottle.isVacia());

        System.out.println("Antes de vertir");
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());
        System.out.println("Botella vacia " + plasticBottle.isVacia());

        plasticBottle.vertiendoLiquido(190);
        System.out.println("Liquido vertido (cantidad personalizada)");
        System.out.println("Ml Actual botella " + plasticBottle.getLiquidActual());
        System.out.println("Botella vacia " + plasticBottle.isVacia());

    }
}

