/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopenaltis;

import java.util.Random;

/**
 *
 * @author kande
 */


public class Portero {

    // DATOS DEL PORTERO
    private String nombre;
    private int minimosReflejos;
    private Direccion direccionSalto;

    // Constructor, Creamos el portero con sus valores iniciales
    public Portero(String nombre) {
        this.nombre = nombre;
        this.minimosReflejos = 50;
        this.direccionSalto = Direccion.CENTRE;
    }

    // Geterrs
    public String getNombre() {
        return nombre;
    }

    public int getMinimosReflejos() {
        return minimosReflejos;
    }

    public Direccion getDireccionSalto() {
        return direccionSalto;
    }

    // MEJORAR LOS REFLEJOS
    // Cada entrenamiento suma 3 puntos, con un maximo de 75
    public void entrenar() {

        minimosReflejos = minimosReflejos + 3;

        if (minimosReflejos > 75) {
            minimosReflejos = 75;
        }

        System.out.println(nombre + " ha mejorado sus reflejos: " + minimosReflejos);
    }

    // Elige donde se va tirar de lado
    // Se selecciona una de las tres direcciones al azar
    public void decidirDireccio() {

        Random random = new Random();
        int numero = random.nextInt(3);

        if (numero == 0) {
            direccionSalto = Direccion.ESQUERRA;
        } else if (numero == 1) {
            direccionSalto = Direccion.CENTRE;
        } else {
            direccionSalto = Direccion.DRETA;
        }

        System.out.println(nombre + " se lanza hacia: " + direccionSalto);
    }

     // Intetnta parar 
    // Genera una fuerza aleatoria teniendo en cuenta sus reflejos
    public int aturar() {

        Random random = new Random();

        int fuerzaParada = random.nextInt(101 - minimosReflejos) + minimosReflejos;

        System.out.println(nombre + " intenta parar con una fuerza de: " + fuerzaParada);

        return fuerzaParada;
    }
}
