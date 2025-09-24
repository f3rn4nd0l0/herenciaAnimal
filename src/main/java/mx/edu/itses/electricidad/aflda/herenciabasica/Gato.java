/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.herenciabasica;

/**
 *
 * @author ferlo
 */
public class Gato extends Animal {
    private String raza;
    
    public Gato(String nombre, String raza){
        super(nombre);
        this.raza = raza;
    }
    
    @Override
    
    public void makeNoise(){
        System.out.println(" miau miau");
        
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public void ronronear(){
        System.out.println(super.getNombre() + " Ronronea");
    }
    
}
