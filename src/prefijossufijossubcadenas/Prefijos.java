/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prefijossufijossubcadenas;

/**
 *
 * @author Gerardo Arias
 */
public class Prefijos {
    
    private int tam;
    
    Prefijos(){
    }
    
    public void prefijo1(String cadena){
        this.tam=cadena.length();
        for(int i = 0; i < tam-1; i++) {
            System.out.println(cadena.substring(0, i));
    }
    }
    
}
