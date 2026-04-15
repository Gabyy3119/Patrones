/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public class Mago extends Personaje {
    private int mana;

    public Mago(String nombre, int vida, int ataque, int mana) {
        super(nombre, vida, ataque);
        this.mana = mana;
    }

    @Override
    public Personaje clonar() {
        return new Mago(nombre, vida, ataque, mana);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Mana: " + mana);
    }
}