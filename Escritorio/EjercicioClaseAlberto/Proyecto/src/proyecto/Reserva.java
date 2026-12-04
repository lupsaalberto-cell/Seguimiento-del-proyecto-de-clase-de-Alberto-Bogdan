/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author usumaniana
 */
public class Reserva {
// FASE 5 

    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;

    }

    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        LocalTime.of(9, 0);
        this.duracion = duracion;
    }

    public double calcularPrecio() {
        if (instalacion == null || duracion <= 0) {
            return 0.0;
        }
        return instalacion.calcularPrecio(duracion);
    }

    public void mostrarInformacion() {
        StringBuilder info = new StringBuilder();
        System.out.println(" Informacion de la reserva ");
        System.out.println(" Nombre " + codigo);
        System.out.println(" Precio " + nombreCliente);
        System.out.println(" Fecha " + fecha);
        System.out.println(" Duracion " + duracion);
        System.out.println(info.toString());
    }
// FASE 6

    public boolean buscarCliente(String texto) {
        if (nombreCliente == null || texto == null) {
            return false;
        }
        return nombreCliente.toLowerCase().contains(texto);
    }
// FASE 6

    public String getNombreClienteMayusculas() {
        return nombreCliente.toUpperCase();
    }
// FASE 6 

    public String generarDescripcion() {
        StringBuilder informacion2 = new StringBuilder();
        informacion2.append("Reserva: ").append(codigo).append("Cliente: ").append(nombreCliente).append("Instalacion: ").append(instalacion).append("Fecha: ").append(fecha).append("Horario").append(horaInicio).append(duracion).append("Precio:").append(String.format("Total: %.2f EUR", calcularPrecio()));;

        return informacion2.toString();
    }
    // FASE 7 Mostrar la fecha con formato dd/MM/yyyy.

    public void cambiarFormato() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Fecha formateada: " + fecha.format(formato));
    }
// FASE 7 Mostrar la hora con formato HH:mm.

    public void cambiarHora() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm a");
        System.out.println("Hora en formato 12 horas: " + horaInicio.format(formato));

    }
// FASE 7 Calcular la hora de finalización sumando la duración a la hora de inicio.

    public LocalTime getHoraFin() {
        if (horaInicio == null) {
            return null;
        }
        return horaInicio.plusHours(duracion);
    }

    @Override
    public String toString() {
        return "Reserva{" + "codigo=" + codigo + ", nombreCliente=" + nombreCliente + ", instalacion=" + instalacion + ", fecha=" + fecha + ", horaInicio=" + horaInicio + ", duracion=" + duracion + '}';
    }

}
