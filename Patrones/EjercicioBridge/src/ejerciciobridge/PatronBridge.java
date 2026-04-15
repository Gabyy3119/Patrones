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
public class PatronBridge {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Dispositivo tv = new Televisor();
        ControlRemoto control = new ControlRemoto(tv);

        control.encender();
        control.subirVolumen();

        Dispositivo radio = new Radio();
        ControlRemoto control2 = new ControlRemoto(radio);

        control2.encender();
        control2.bajarVolumen();
        
    }
    
}
