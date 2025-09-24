/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.herenciabasica;

/**
 *
 * @author ferlo
 */
public class HerenciaBasica {

    public static void main(String[] args) {
        Animal a = new Animal("criatura extraña");
        
        a.makeNoise();
        
        Perro p = new Perro("firulais", "Labrador");
        p.makeNoise();
        p.moverCola();
        
        Gato g = new Gato("Michi", "Egipcio");
        g.makeNoise();
        g.ronronear();
        
        Pato pa = new Pato("Lucas", "Pekín");
        pa.makeNoise();
        pa.nadar();
        
        Murcielago M = new Murcielago("Murcio", "Murcielago sudamericano negro");
        M.makeNoise();
        M.volar();
        //Crear clase gato que heredara de animal
        //con metodo propio y raza
        
    }
}
