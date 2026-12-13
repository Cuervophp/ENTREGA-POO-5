package EJERCICIO01_NOMINA;

import javax.swing.*;
import java.awt.*;

public class VentanaAgregarEmpleado extends JDialog {

    private ListaEmpleados listaEmpleados;

    private JTextField txtNombre = new JTextField();
    private JTextField txtApellidos = new JTextField();
    private JTextField txtSalarioDia = new JTextField();
    private JTextField txtDiasTrabajados = new JTextField();
    private JTextField txtOtrosIngresos = new JTextField("0");
    private JTextField txtPagosSalud = new JTextField("0");
    private JTextField txtAportePensiones = new JTextField("0");

    private JComboBox<TipoCargo> cmbCargo =
        new JComboBox<>(TipoCargo.values());

    private JComboBox<TipoGenero> cmbGenero =
        new JComboBox<>(TipoGenero.values());

    public VentanaAgregarEmpleado(
            JFrame padre, ListaEmpleados listaEmpleados) {

        super(padre, "Agregar empleado", true);
        this.listaEmpleados = listaEmpleados;

        configurarVentana();
    }

    private void configurarVentana() {

        setSize(450, 500);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(9, 2, 8, 8));
        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);

        panel.add(new JLabel("Cargo:"));
        panel.add(cmbCargo);

        panel.add(new JLabel("Genero:"));
        panel.add(cmbGenero);

        panel.add(new JLabel("Salario por dia:"));
        panel.add(txtSalarioDia);

        panel.add(new JLabel("Dias trabajados:"));
        panel.add(txtDiasTrabajados);

        panel.add(new JLabel("Otros ingresos:"));
        panel.add(txtOtrosIngresos);

        panel.add(new JLabel("Pagos de salud:"));
        panel.add(txtPagosSalud);

        panel.add(new JLabel("Aporte a pensiones:"));
        panel.add(txtAportePensiones);

        int resultado = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Datos del empleado",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (resultado == JOptionPane.OK_OPTION) {
            registrarEmpleado();
        }
    }

    private void registrarEmpleado() {

        try {
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();

            if (nombre.isEmpty() || apellidos.isEmpty()) {
                throw new IllegalArgumentException(
                    "Debe ingresar el nombre y los apellidos."
                );
            }

            double salarioDia = Double.parseDouble(
                txtSalarioDia.getText().trim().replace(",", ".")
            );

            int diasTrabajados = Integer.parseInt(
                txtDiasTrabajados.getText().trim()
            );

            double otrosIngresos = Double.parseDouble(
                txtOtrosIngresos.getText().trim().replace(",", ".")
            );

            double pagosSalud = Double.parseDouble(
                txtPagosSalud.getText().trim().replace(",", ".")
            );

            double aportePensiones = Double.parseDouble(
                txtAportePensiones.getText().trim().replace(",", ".")
            );

            if (salarioDia < 0 || diasTrabajados < 0
                    || otrosIngresos < 0 || pagosSalud < 0
                    || aportePensiones < 0) {
                throw new IllegalArgumentException(
                    "Los valores numericos no pueden ser negativos."
                );
            }

            Empleado empleado = new Empleado(
                nombre,
                apellidos,
                (TipoCargo) cmbCargo.getSelectedItem(),
                (TipoGenero) cmbGenero.getSelectedItem(),
                salarioDia,
                diasTrabajados,
                otrosIngresos,
                pagosSalud,
                aportePensiones
            );

            listaEmpleados.agregarEmpleado(empleado);

            JOptionPane.showMessageDialog(
                this,
                "Empleado registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Verifique los campos numericos.",
                "Error en los datos",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Datos incorrectos",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}