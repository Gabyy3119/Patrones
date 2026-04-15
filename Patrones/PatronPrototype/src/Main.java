/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Guerrero g1 = new Guerrero("Thor", 100, 20, "Martillo");
        Guerrero g2 = (Guerrero) g1.clonar();

        System.out.println("Guerrero original:");
        g1.mostrar();

        System.out.println("\nGuerrero clonado:");
        g2.mostrar();
    }
    
}
