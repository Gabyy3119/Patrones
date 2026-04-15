/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public class Guerrero extends Personaje {
    private String arma;

    public Guerrero(String nombre, int vida, int ataque, String arma) {
        super(nombre, vida, ataque);
        this.arma = arma;
    }

    @Override
    public Personaje clonar() {
        return new Guerrero(nombre, vida, ataque, arma);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Arma: " + arma);
    }
}
