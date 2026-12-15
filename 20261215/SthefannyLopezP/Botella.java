/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maquinaPlenarGots;

/**
 *
 * @author sthef
 */
public class Botella {
     //Atributs objecte
    //capacitatTotal
    private final int mlCapacitatTotal; //per ara sempre private que vol dir que ningu PER FORA LI POT CANVIAR EL VALOR
    //TipusLiquid
    //material
    private String material; //para la maquina de servir no es importante, pero para el objeto botella SI
    //liquidActual
    private int liquidActual;
    //tapon
    private boolean tapon;
    //marca
    
    /**
     * constructor buit crea botellaqs de 500 ml i vidre
     */
    public Botella()
    {
        material = "Cristal";
        mlCapacitatTotal = 500; //ja no es pot modificar m?s el seu valor
        liquidActual = 0;
        tapon = true;         
    }
    
    public Botella(int mlCapacitat, String material)
    {
        this.material = material;
        this.mlCapacitatTotal = mlCapacitat;
        liquidActual = 0;
        tapon = true;
    }
    
    
    //metodes que son funcions/metodes que faran canviar el nostre objecte
    //o que mostraran coses del nostre objecte.
    
    //setter 
    public void setLiquidActual(int ml)
    {// validacions perque el objecte no tingui valors raros
        if (ml< 0)
        {
            System.out.println("has pasado un valor negativo no valido");
            //liquidActual = liquidActual
        }
        else if (ml> mlCapacitatTotal)
        {
            liquidActual = mlCapacitatTotal;
        }
        else
        {
         liquidActual = ml;   
        }
        
    }
    
    //getter
    public int getLiquidActual()
    {
        return liquidActual;
    }
    
    public int getMlCapacitatTotal()
    {
        return mlCapacitatTotal;
    }

    public String getMaterial() {
        return material;
    }

    public boolean isCerrada() {
        return tapon;
    }

    public void setTapon(boolean tapon) {
        this.tapon = tapon;
    }
    
    public void obrir()
    {
        tapon = false;
    }
    
    public void tancar()
    {
        tapon = true;
    }
    
    public void omplir()
    {
       this.obrir(); //quito el tapon
       this.liquidActual = mlCapacitatTotal;
    }

    /**
     * Vierte siempre 75 ml fuera de la botella
     * o los ml que pueda
     * @return ml vertidos si deveulve -1 esta tapada
     */
    public int verterLiquidoEstandard()
    {
        final int MLVERTIDOS = 75;
        int vertidosReales;
        if (this.isCerrada()) //tapado no vierte liquido
        {
            return -1; //que es el aviso de que esta cerrada y por tanto no vierto nada
        }
        else
        {
            if (this.liquidActual>= MLVERTIDOS)
            {
                this.liquidActual -= MLVERTIDOS;
                vertidosReales = MLVERTIDOS;
            }
            else
                {
                  vertidosReales = this.liquidActual;
                  this.liquidActual = 0;
                }
            return vertidosReales;
        }
        
    }
    /**
     * Vierte los ml indicados o los que pueda
     * @param mlVerter
     * @return ml vertidos
     */
    public int verterLiquido(int mlVerter)
    {
        int vertidosReales;
        if (this.isCerrada()) //tapado no vierte liquido
        {
            return -1; //que es el aviso de que esta cerrada y por tanto no vierto nada
        }
        else
        {
            if (this.liquidActual>= mlVerter)
            {
                this.liquidActual -= mlVerter;
                vertidosReales = mlVerter;

            }
            else
                {
                  vertidosReales = this.liquidActual;
                  this.liquidActual = 0;
                }
            return vertidosReales;
        }
    }
    
    public boolean isVacia()
    {
//        if (this.liquidActual==0)
//            return true;
//        else
//            return false; 
        return (this.liquidActual==0);
    }
}

 
