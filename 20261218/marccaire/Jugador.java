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
public class Jugador {
    
    //El jugador té un nom, una potència mínima de xut (validada entre 1 i 80) i una direcció de xut (utilitzant l'enum)
    
    
    private String nom;
    private int potenciaMinima;
    private Direccio direccio; // SERA ESQUERRA, CENTRE O DRETA
    
    
    // Es pot crear (només nom, amb una potència mínima inicial per exemple de 10, i direcció esquerra)
    public Jugador (String nom)
    {
       this.nom = nom;
       this.potenciaMinima = 10;
       this.direccio = Direccio.ESQUERRA;
    
    }
    
    
    // A tots els objectes hi ha d'haver-hi els seus getters- A TOTS ELS METODES,
    
    public String getnom() 
    {
        return nom;
    }
    
    public int getpotenciaMinima()
    {
        return potenciaMinima;
    }
    
    public Direccio getDireccio()
    {
    return direccio;
    }
    
    // set
    public void setDireccio(Direccio direccio)
    {
    
        this.direccio = direccio;
        
    }
    
    // Té un mètode per entrenar (sense paràmetres) que sempre augmenta la seva potència mínima en 10 punts, sense poder superar mai el topall de 80
    
    public void entrenar()
    {
    potenciaMinima = potenciaMinima + 10;
    
    if(potenciaMinima > 80)
    {
    potenciaMinima = 80;
    }
    
    }
    
    // També té un mètode per xutar, que retorna una força aleatòria entre el seu mínim actual i 100
    
    public int xutar()
    {
       Random random = new Random();
       
       int forca = random.nextInt(101 - potenciaMinima) + potenciaMinima;
       
        System.out.println("xuta amb una forca de " + forca);
        
        return forca;
    }

    
    
}
