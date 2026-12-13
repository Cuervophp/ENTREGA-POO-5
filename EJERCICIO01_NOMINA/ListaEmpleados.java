
package EJERCICIO01_NOMINA;

import java.util.Vector;

public class ListaEmpleados {

    private Vector<Empleado> empleados;

    public ListaEmpleados() {
        empleados = new Vector<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public int getCantidadEmpleados() {
        return empleados.size();
    }

    public Empleado getEmpleado(int indice) {
        return empleados.get(indice);
    }

    public double calcularTotalNomina() {

        double total = 0;

        for (Empleado empleado : empleados) {
            total += empleado.calcularNomina();
        }

        return total;
    }

    public Object[][] obtenerDatosTabla() {

        Object[][] datos = new Object[empleados.size()][3];

        for (int i = 0; i < empleados.size(); i++) {

            Empleado empleado = empleados.get(i);

            datos[i][0] = empleado.getNombre();
            datos[i][1] = empleado.getApellidos();
            datos[i][2] = empleado.calcularNomina();
        }

        return datos;
    }

    public String convertirATexto() {

        StringBuilder texto = new StringBuilder();

        texto.append("REPORTE DE NOMINA\n");
        texto.append("==============================\n\n");

        for (Empleado empleado : empleados) {

            texto.append("Nombre: ")
                 .append(empleado.getNombre())
                 .append(" ")
                 .append(empleado.getApellidos())
                 .append("\n");

            texto.append("Cargo: ")
                 .append(empleado.getCargo())
                 .append("\n");

            texto.append("Genero: ")
                 .append(empleado.getGenero())
                 .append("\n");

            texto.append("Salario por dia: ")
                 .append(empleado.getSalarioDia())
                 .append("\n");

            texto.append("Dias trabajados: ")
                 .append(empleado.getDiasTrabajados())
                 .append("\n");

            texto.append("Otros ingresos: ")
                 .append(empleado.getOtrosIngresos())
                 .append("\n");

            texto.append("Pagos de salud: ")
                 .append(empleado.getPagosSalud())
                 .append("\n");

            texto.append("Aporte a pensiones: ")
                 .append(empleado.getAportePensiones())
                 .append("\n");

            texto.append("Total a pagar: ")
                 .append(empleado.calcularNomina())
                 .append("\n");

            texto.append("------------------------------\n");
        }

        texto.append("\nTOTAL DE LA NOMINA: ")
             .append(calcularTotalNomina());

        return texto.toString();
    }
}
