/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public class Detenido implements EstadoReproductor {

    @Override
    public void play(Reproductor r) {
        System.out.println("Iniciando reproducción...");
        r.setEstado(new Reproduciendo());
    }

    @Override
    public void pause(Reproductor r) {
        System.out.println("No se puede pausar, está detenido");
    }

    @Override
    public void stop(Reproductor r) {
        System.out.println("Ya está detenido");
    }
}