/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejerciciobridge;

/**
 *
 * @author Gabriel Hidalgo
 */
public class ControlRemoto {
    protected Dispositivo dispositivo;

    public ControlRemoto(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void encender() {
        dispositivo.encender();
    }

    public void apagar() {
        dispositivo.apagar();
    }

    public void subirVolumen() {
        dispositivo.setVolumen(10);
    }

    public void bajarVolumen() {
        dispositivo.setVolumen(2);
    }
}