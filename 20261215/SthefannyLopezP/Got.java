/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maquinaPlenarGots;

/**
 *
 * @author sthef
 */
public class Got {
    //no hi ha main mai!!!
    private String tamanyo;
    private String material; //depende de que material , no seria aconsejable para el robot
    //public int radioBase;
    //private int alto;
    private int mlCapacitatTotal; //robot
    private int mlActual; //robot
    
    public Got()
    {
        mlCapacitatTotal = 200;
        material = "Vidre";
        mlActual = 0;
        //tamany null
        tamanyo = "Grande";
    }
    
    
    public void omplir()
    {
        this.mlActual = mlCapacitatTotal;
    }
    
    public void beure()
    {
        this.mlActual = 0;
    }

    public String getTamanyo() {
        return tamanyo;
    }

    public String getMaterial() {
        return material;
    }

    public int getMlCapacitatTotal() {
        return mlCapacitatTotal;
    }

    public int getMlActual() {
        return mlActual;
    }

    /**
     * 
     * @return true si esta al maximo de su capacidad false en otro caso
     */
    public boolean isLleno()
    {
        return this.mlActual == this.mlCapacitatTotal;
        //if ... return true else return false
    }
    
    /**
     * llena con el liquido, si
     * @param mlAnyadida
     * @return -1 cantidad anyadida era negativa no se ha a?adido
     *         cantidad positiva es el ml vertidos de mas
     *         0 se ha a?adido
     */
    public int omplir(int mlAnyadida)
        {
            //tengo que hacer alguna validacion? 
            if (mlAnyadida<0)
            {
                System.out.println("No permite valores negativos"); //
                // para poner errores, mejor devolver algun valor al main
                return -1;
            }
            else
            {
                this.mlActual += mlAnyadida;//modificar o calcular propiedad
                if (this.mlActual> this.mlCapacitatTotal) //validacion es despues de anyadir que no supere la cantidad
                {
                    int derrame = this.mlActual - this.mlCapacitatTotal;
                    this.mlActual = this.mlCapacitatTotal;//modificar o calcular propiedad
                    //quiero informa a quien me ha llamado que ha sobrado y cuanta
                    return derrame;
                }
                return 0;
            }

        }
    
}

