/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public abstract class Personaje implements Cloneable {
    protected String nombre;
    protected int vida;
    protected int ataque;

    public Personaje(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public abstract Personaje clonar();

    public void mostrar() {
        System.out.println("Nombre: " + nombre + " | Vida: " + vida + " | Ataque: " + ataque);
    }
}