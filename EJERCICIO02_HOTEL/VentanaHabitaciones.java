package EJERCICIO02_HOTEL;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.text.NumberFormat;
import java.util.Locale;

public class VentanaHabitaciones extends JDialog {

    private Hotel hotel;
    private DefaultTableModel modelo;
    private JTable tabla;

    public VentanaHabitaciones(JFrame padre, Hotel hotel) {
        super(padre, "Consultar habitaciones", true);
        this.hotel = hotel;
        configurarVentana();
        actualizarTabla();
    }

    private void configurarVentana() {
        setSize(750, 450);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        JLabel titulo = new JLabel(
            "DISPONIBILIDAD DE HABITACIONES",
            SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(titulo, BorderLayout.NORTH);

        String[] columnas = {
            "Habitacion", "Precio por dia", "Estado"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane desplazamiento = new JScrollPane(tabla);
        add(desplazamiento, BorderLayout.CENTER);

        JButton btnRegistrar = new JButton("Registrar ingreso");
        JButton btnCerrar = new JButton("Cerrar");

        btnRegistrar.addActionListener(e -> registrarIngreso());
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnCerrar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);

        NumberFormat formatoMoneda =
            NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("es-CO")
            );

        for (Habitacion habitacion : hotel.getHabitaciones()) {
            Object[] fila = {
                habitacion.getNumero(),
                formatoMoneda.format(habitacion.getPrecioPorDia()),
                habitacion.getEstado()
            };

            modelo.addRow(fila);
        }
    }

    private void registrarIngreso() {
        int filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Seleccione una habitacion.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int numero = (int) modelo.getValueAt(filaSeleccionada, 0);
        Habitacion habitacion = hotel.buscarHabitacion(numero);

        if (!habitacion.estaDisponible()) {
            JOptionPane.showMessageDialog(
                this,
                "La habitacion seleccionada esta ocupada.",
                "Habitacion no disponible",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        mostrarFormularioIngreso(numero);
    }

    private void mostrarFormularioIngreso(int numero) {
        JTextField txtNombre = new JTextField();
        JTextField txtApellidos = new JTextField();
        JTextField txtDocumento = new JTextField();
        JTextField txtFecha = new JTextField(LocalDate.now().toString());

        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);

        panel.add(new JLabel("Documento:"));
        panel.add(txtDocumento);

        panel.add(new JLabel("Fecha de ingreso (AAAA-MM-DD):"));
        panel.add(txtFecha);

        int resultado = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Registro del huesped - Habitacion " + numero,
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (resultado != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            String documento = txtDocumento.getText().trim();

            if (nombre.isEmpty() || apellidos.isEmpty()
                    || documento.isEmpty()
                    || txtFecha.getText().trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Todos los campos son obligatorios."
                );
            }

            LocalDate fechaIngreso =
                LocalDate.parse(txtFecha.getText().trim());

            Huesped huesped = new Huesped(
                nombre,
                apellidos,
                documento,
                fechaIngreso
            );

            hotel.registrarIngreso(numero, huesped);

            JOptionPane.showMessageDialog(
                this,
                "Huesped registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
            );

            actualizarTabla();

        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(
                this,
                "La fecha debe tener el formato AAAA-MM-DD.",
                "Fecha incorrecta",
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
}
