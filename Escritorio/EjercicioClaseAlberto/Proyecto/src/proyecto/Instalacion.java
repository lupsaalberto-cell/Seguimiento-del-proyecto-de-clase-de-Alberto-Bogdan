/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author usumaniana
 */
// FASE 1 INSTALACION
public class Instalacion {
// FASE 3 ENCAPSULAMIENTO
    private String nombre;
    private int precio;
    private boolean disponibilidad;
    private Categoria tipo;
   // FASE 2 AÑADIR
    private static final double IVA = 0.21;
    private static int numeroInstalaciones = 0;
// FASE 4 LOS 3 CONSTRUCTORES
    public Instalacion(String nombre, Categoria tipo, int precio) {
        this(nombre, tipo, precio, true);
    }

    public Instalacion(String nombre, Categoria tipo, int precio, boolean disponibilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        setPrecio(precio);
        this.disponibilidad = disponibilidad;
        numeroInstalaciones++;
    }

    public Instalacion(Instalacion otra) {
        this(otra.nombre, otra.tipo, otra.precio, otra.disponibilidad);
    }
// TODOS LOS GET Y SETTER SON DE LA FASE 3
    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public Categoria getTipo() {
        return tipo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(int precio) {
        if (precio < 0) {
            System.out.println("Error: el precio no puede ser negativo.");
            return;
        }
        this.precio = precio;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
 // FASE 2 AÑADIR
    public void mostrarInformacion() {
        System.out.println(" Informacion de la instalacion ");
        System.out.println(" Nombre " + nombre);
        System.out.println(" Precio " + precio);
        System.out.println(" Tipo " + tipo);
        System.out.println(" Disponiblidad " + disponibilidad);
    }
 // FASE 2 AÑADIR
    public double calcularPrecio(int horas) {
        if (horas <= 0) {
            return 0.0;
        }
        double subtotal = this.precio * horas;
        return subtotal * (1 + IVA);
    }
 // FASE 2 AÑADIR
    public void cambiarDisponibilidad(boolean disponible) {
        this.disponibilidad = disponible;
    }
 // FASE 2 AÑADIR
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }
}
