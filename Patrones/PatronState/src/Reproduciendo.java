/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public class Reproduciendo implements EstadoReproductor {

    @Override
    public void play(Reproductor r) {
        System.out.println("Ya está reproduciendo");
    }

    @Override
    public void pause(Reproductor r) {
        System.out.println("Pausando...");
        r.setEstado(new Pausado());
    }

    @Override
    public void stop(Reproductor r) {
        System.out.println("Deteniendo...");
        r.setEstado(new Detenido());
    }
}