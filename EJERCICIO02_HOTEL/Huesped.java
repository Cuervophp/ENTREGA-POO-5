package EJERCICIO02_HOTEL;

import java.time.LocalDate;

public class Huesped {

    private String nombre;
    private String apellidos;
    private String documento;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;

    public Huesped(String nombre, String apellidos,
                   String documento, LocalDate fechaIngreso) {

        this.nombre = nombre;
        this.apellidos = apellidos;
        this.documento = documento;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = null;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDocumento() {
        return documento;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }
}
