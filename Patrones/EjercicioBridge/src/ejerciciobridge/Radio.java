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
public class Radio implements Dispositivo {
    private int volumen;
    private boolean encendido;

    @Override
    public void encender() {
        encendido = true;
        System.out.println("Radio encendida");
    }

    @Override
    public void apagar() {
        encendido = false;
        System.out.println("Radio apagada");
    }

    @Override
    public void setVolumen(int volumen) {
        this.volumen = volumen;
        System.out.println("Volumen Radio: " + volumen);
    }
}
