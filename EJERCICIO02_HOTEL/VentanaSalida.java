package EJERCICIO02_HOTEL;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.text.NumberFormat;
import java.util.Locale;

public class VentanaSalida extends JDialog {

    private Hotel hotel;

    private JTextField txtHabitacion;
    private JTextField txtFechaSalida;

    private JLabel lblHuesped;
    private JLabel lblFechaIngreso;
    private JLabel lblDias;
    private JLabel lblTotal;

    private JButton btnCalcular;
    private JButton btnRegistrar;

    private LocalDate fechaCalculada;

    public VentanaSalida(JFrame padre, Hotel hotel) {
        super(padre, "Salida de huespedes", true);
        this.hotel = hotel;
        configurarVentana();
    }

    private void configurarVentana() {
        setSize(500, 400);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        txtHabitacion = new JTextField();
        txtFechaSalida = new JTextField();

        lblHuesped = new JLabel("-");
        lblFechaIngreso = new JLabel("-");
        lblDias = new JLabel("-");
        lblTotal = new JLabel("-");

        btnCalcular = new JButton("Calcular pago");
        btnRegistrar = new JButton("Registrar salida");

        btnRegistrar.setEnabled(false);

        panel.add(new JLabel("Numero de habitacion:"));
        panel.add(txtHabitacion);

        panel.add(new JLabel("Huesped:"));
        panel.add(lblHuesped);

        panel.add(new JLabel("Fecha de ingreso:"));
        panel.add(lblFechaIngreso);

        panel.add(new JLabel("Fecha de salida (AAAA-MM-DD):"));
        panel.add(txtFechaSalida);

        panel.add(new JLabel("Dias de alojamiento:"));
        panel.add(lblDias);

        panel.add(new JLabel("Total a pagar:"));
        panel.add(lblTotal);

        panel.add(btnCalcular);
        panel.add(btnRegistrar);

        add(panel);

        txtHabitacion.addActionListener(
            e -> consultarHabitacion()
        );

        btnCalcular.addActionListener(
            e -> calcularPago()
        );

        btnRegistrar.addActionListener(
            e -> registrarSalida()
        );
    }

    private void consultarHabitacion() {
        btnRegistrar.setEnabled(false);
        lblHuesped.setText("-");
        lblFechaIngreso.setText("-");
        lblDias.setText("-");
        lblTotal.setText("-");
        fechaCalculada = null;

        try {
            int numero = Integer.parseInt(
                txtHabitacion.getText().trim()
            );

            Habitacion habitacion =
                hotel.buscarHabitacion(numero);

            if (habitacion.estaDisponible()) {
                throw new IllegalStateException(
                    "La habitacion no esta ocupada."
                );
            }

            Huesped huesped = habitacion.getHuesped();

            lblHuesped.setText(huesped.getNombreCompleto());
            lblFechaIngreso.setText(
                huesped.getFechaIngreso().toString()
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Ingrese un numero de habitacion valido.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void calcularPago() {
        try {
            int numero = Integer.parseInt(
                txtHabitacion.getText().trim()
            );

            Habitacion habitacion =
                hotel.buscarHabitacion(numero);

            if (habitacion.estaDisponible()) {
                throw new IllegalStateException(
                    "La habitacion no esta ocupada."
                );
            }

            LocalDate fechaSalida = LocalDate.parse(
                txtFechaSalida.getText().trim()
            );

            long dias = hotel.calcularDiasAlojamiento(
                numero, fechaSalida
            );

            double total = hotel.calcularTotalPagar(
                numero, fechaSalida
            );

            fechaCalculada = fechaSalida;

            NumberFormat formatoMoneda =
                NumberFormat.getCurrencyInstance(
                    Locale.forLanguageTag("es-CO")
                );

            lblDias.setText(String.valueOf(dias));
            lblTotal.setText(formatoMoneda.format(total));

            btnRegistrar.setEnabled(true);

        } catch (DateTimeParseException ex) {
            fechaCalculada = null;
            btnRegistrar.setEnabled(false);

            JOptionPane.showMessageDialog(
                this,
                "Ingrese la fecha con formato AAAA-MM-DD.",
                "Fecha incorrecta",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (NumberFormatException ex) {
            fechaCalculada = null;
            btnRegistrar.setEnabled(false);

            JOptionPane.showMessageDialog(
                this,
                "Ingrese un numero de habitacion valido.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {
            fechaCalculada = null;
            btnRegistrar.setEnabled(false);

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void registrarSalida() {
        try {
            int numero = Integer.parseInt(
                txtHabitacion.getText().trim()
            );

            if (fechaCalculada == null) {
                throw new IllegalStateException(
                    "Primero debe calcular el pago."
                );
            }

            hotel.registrarSalida(numero, fechaCalculada);

            JOptionPane.showMessageDialog(
                this,
                "Salida registrada correctamente.\n"
                + "Habitacion " + numero
                + " nuevamente disponible.",
                "Operacion exitosa",
                JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
