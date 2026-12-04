/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.time.LocalDate;
import java.time.LocalTime;
import proyecto.Categoria;
import proyecto.Instalacion;
import proyecto.Reserva;

/**
 *
 * @author usumaniana
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Instalacion pistaPadel = new Instalacion("Pista 1", Categoria.Padel, 18, true);
        Instalacion pistaTenis = new Instalacion("Pista 2", Categoria.Tenis, 15, false);
        Instalacion campoFutbol = new Instalacion("Campo Grande", Categoria.Futbol, 65, true);

        pistaPadel.mostrarInformacion();
        pistaTenis.mostrarInformacion();
        campoFutbol.mostrarInformacion();

        pistaPadel.setPrecio(-15);

        Reserva reserva = new Reserva("ABC1", "Pepe", campoFutbol, LocalDate.of(2026, 12, 15), LocalTime.of(18, 0), 2);

        reserva.mostrarInformacion();
        reserva.generarDescripcion();
    }
}
