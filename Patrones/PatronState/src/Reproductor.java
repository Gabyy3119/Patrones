/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Gabriel Hidalgo
 */
public class Reproductor {
    private EstadoReproductor estado;

    public Reproductor() {
        estado = new Detenido();
    }

    public void setEstado(EstadoReproductor estado) {
        this.estado = estado;
    }

    public void play() {
        estado.play(this);
    }

    public void pause() {
        estado.pause(this);
    }

    public void stop() {
        estado.stop(this);
    }
}