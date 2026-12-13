
package EJERCICIO02_HOTEL;

public class Habitacion {

    private int numero;
    private double precioPorDia;
    private Huesped huesped;

    public Habitacion(int numero, double precioPorDia) {
        this.numero = numero;
        this.precioPorDia = precioPorDia;
        this.huesped = null;
    }

    public int getNumero() {
        return numero;
    }

    public double getPrecioPorDia() {
        return precioPorDia;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public boolean estaDisponible() {
        return huesped == null;
    }

    public void registrarIngreso(Huesped huesped) {
        if (!estaDisponible()) {
            throw new IllegalStateException(
                "La habitacion ya se encuentra ocupada."
            );
        }

        this.huesped = huesped;
    }

    public void registrarSalida() {
        if (estaDisponible()) {
            throw new IllegalStateException(
                "La habitacion ya se encuentra disponible."
            );
        }

        this.huesped = null;
    }

    public String getEstado() {
        return estaDisponible()
            ? "Disponible"
            : "No disponible";
    }
}

