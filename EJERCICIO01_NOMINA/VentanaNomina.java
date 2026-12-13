
package EJERCICIO01_NOMINA;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class VentanaNomina extends JDialog {

    private ListaEmpleados listaEmpleados;

    public VentanaNomina(
            JFrame padre, ListaEmpleados listaEmpleados) {

        super(padre, "Calculo de nomina", true);

        this.listaEmpleados = listaEmpleados;

        configurarVentana();
    }

    private void configurarVentana() {

        setSize(650, 400);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
            "REPORTE DE NOMINA",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        add(titulo, BorderLayout.NORTH);

        String[] columnas = {
            "Nombre",
            "Apellidos",
            "Total a pagar"
        };

        DefaultTableModel modelo = new DefaultTableModel(
            columnas, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

     NumberFormat formatoMoneda =
    NumberFormat.getCurrencyInstance(
        Locale.forLanguageTag("es-CO")
    );

        for (int i = 0;
                i < listaEmpleados.getCantidadEmpleados(); i++) {

            Empleado empleado = listaEmpleados.getEmpleado(i);

            Object[] fila = {
                empleado.getNombre(),
                empleado.getApellidos(),
                formatoMoneda.format(
                    empleado.calcularNomina()
                )
            };

            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(25);
        tabla.getTableHeader().setReorderingAllowed(false);

        JScrollPane desplazamiento =
            new JScrollPane(tabla);

        add(desplazamiento, BorderLayout.CENTER);

        JLabel total = new JLabel(
            "TOTAL DE LA NOMINA: "
            + formatoMoneda.format(
                listaEmpleados.calcularTotalNomina()
            ),
            SwingConstants.CENTER
        );

        total.setFont(new Font("Arial", Font.BOLD, 17));

        add(total, BorderLayout.SOUTH);

        JButton btnCerrar = new JButton("Cerrar");

        btnCerrar.addActionListener(e -> dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnCerrar);

        add(panelBoton, BorderLayout.PAGE_END);

        setVisible(false);
    }
}
