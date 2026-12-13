
package EJERCICIO02_HOTEL;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Hotel {

    private Habitacion[] habitaciones;

    public Hotel() {

        habitaciones = new Habitacion[10];

        for (int i = 0; i < habitaciones.length; i++) {

            int numero = i + 1;

            double precio = (numero <= 5)
                ? 120000
                : 160000;

            habitaciones[i] = new Habitacion(
                numero,
                precio
            );
        }
    }

    public Habitacion[] getHabitaciones() {
        return habitaciones.clone();
    }

    public Habitacion buscarHabitacion(int numero) {

        if (numero < 1 || numero > 10) {
            throw new IllegalArgumentException(
                "El numero de habitacion debe estar entre 1 y 10."
            );
        }

        return habitaciones[numero - 1];
    }

    public void registrarIngreso(
            int numero, Huesped huesped) {

        Habitacion habitacion = buscarHabitacion(numero);

        habitacion.registrarIngreso(huesped);
    }

    public long calcularDiasAlojamiento(
            int numero, LocalDate fechaSalida) {

        Habitacion habitacion = buscarHabitacion(numero);

        if (habitacion.estaDisponible()) {
            throw new IllegalStateException(
                "La habitacion no esta ocupada."
            );
        }

        LocalDate fechaIngreso =
            habitacion.getHuesped().getFechaIngreso();

        if (!fechaSalida.isAfter(fechaIngreso)) {
            throw new IllegalArgumentException(
                "La fecha de salida debe ser posterior "
                + "a la fecha de ingreso."
            );
        }

        return ChronoUnit.DAYS.between(
            fechaIngreso,
            fechaSalida
        );
    }

    public double calcularTotalPagar(
            int numero, LocalDate fechaSalida) {

        Habitacion habitacion = buscarHabitacion(numero);

        long dias = calcularDiasAlojamiento(
            numero, fechaSalida
        );

        return dias * habitacion.getPrecioPorDia();
    }

    public void registrarSalida(
            int numero, LocalDate fechaSalida) {

        Habitacion habitacion = buscarHabitacion(numero);

        calcularDiasAlojamiento(numero, fechaSalida);

        habitacion.getHuesped().setFechaSalida(fechaSalida);

        habitacion.registrarSalida();
    }

    public int contarHabitacionesDisponibles() {

        int disponibles = 0;

        for (Habitacion habitacion : habitaciones) {
            if (habitacion.estaDisponible()) {
                disponibles++;
            }
        }

        return disponibles;
    }
}
