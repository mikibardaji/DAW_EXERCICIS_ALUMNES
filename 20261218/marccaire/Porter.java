/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package penals;

import java.util.Random;

/**
 *
 * @author Caire
 */
public class Porter {
    
    // El porter té un nom, un nivell mínim de reflexos (validat entre 1 i 75) i una direcció on es llançarà (també amb l'enum)
    private String nom;
    private int reflejosMinimos;
    private Direccio direccio;
   
    

// Si es crea un porter bàsic (només nom), comença per defecte amb 50 de reflexos mínims.

    public Porter(String nom)
    {
        this.nom = nom;
        this.reflejosMinimos = 50;
        this.direccio = Direccio.CENTRE;
    
    }
    
    // A tots els objectes hi ha d'haver-hi els seus getters- A TOTS ELS METODES,
    
    public String getnom()
    {
    return nom;
    
    }
    
    public int getreflejosMinimos()
    {
    return reflejosMinimos;
    }
    
    public Direccio getDireccio()
    {
    return direccio;
    }
    
    // Té un mètode per entrenar (sense paràmetres) que augmenta els seus reflexos mínims de 3 en 3, sense superar mai el topall de 75
    
    public void entrenar ()
    {
        reflejosMinimos = reflejosMinimos + 3;
        
        if(reflejosMinimos >75)
        {
            reflejosMinimos = 75;
        }
        
       // para comprobar
       
        System.out.println( nom + "entrena Reflexos minims" + direccio);
    }  
     // A més, té un mètode per decidir cap a on es tira (assigna aleatòriament un valor de l'enum) i un mètode per aturar, que retorna la força de la parada (un valor aleatori entre els seus reflexos mínims i 100)
     // en este apartado he usado:
     // el 0 para la ESQUERRA
     // el 1 para CENTRE
     // si no DRETA
     
     
     public void decidirDireccio()
     {
         Random random = new Random();
         int numero = random.nextInt(3);
         
         
         if (numero == 0)
         {
             direccio = Direccio.ESQUERRA;
         }
         else if (numero == 1)
         {
             direccio = Direccio.CENTRE;
         
         }
         
         else {
             direccio = Direccio.DRETA;
         
         }
         
         System.out.println(nom + "es llanca: " + direccio);
     
     
     }
     
     // un mètode per aturar, que retorna la força de la parada (un valor aleatori entre els seus reflexos mínims i 100
     
     
     public int aturar()
     {
     Random random = new Random();
     
     int forca = random.nextInt(101 - reflejosMinimos) + reflejosMinimos;
     
         System.out.println(nom + "atura amb una forca de: " + forca);
         
         System.out.println(nom + "intenta aturar amb forca" + forca);
         
         return forca;
     
     
     }
     
    
    }
