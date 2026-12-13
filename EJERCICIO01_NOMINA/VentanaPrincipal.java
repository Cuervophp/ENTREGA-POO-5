package EJERCICIO01_NOMINA;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class VentanaPrincipal extends JFrame {

    private ListaEmpleados listaEmpleados;

    public VentanaPrincipal() {
        listaEmpleados = new ListaEmpleados();
        configurarVentana();
        crearMenu();
    }

    private void configurarVentana() {

        setTitle("Sistema de Nomina - Cuadros de Dialogo");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JLabel titulo = new JLabel(
            "SISTEMA DE GESTION DE NOMINA",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel descripcion = new JLabel(
            "Seleccione una opcion del menu para continuar",
            SwingConstants.CENTER
        );

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(100, 30, 100, 30)
        );

        panel.add(titulo);
        panel.add(descripcion);

        add(panel, BorderLayout.CENTER);
    }

    private void crearMenu() {

        JMenuBar barraMenu = new JMenuBar();
        JMenu menuNomina = new JMenu("Nomina");

        JMenuItem agregarEmpleado =
            new JMenuItem("Agregar empleado");

        JMenuItem calcularNomina =
            new JMenuItem("Calcular nomina");

        JMenuItem guardarArchivo =
            new JMenuItem("Guardar archivo");

        agregarEmpleado.addActionListener(e -> {
            VentanaAgregarEmpleado ventana =
                new VentanaAgregarEmpleado(this, listaEmpleados);

            ventana.setVisible(true);
        });

        calcularNomina.addActionListener(e -> {

            if (listaEmpleados.getCantidadEmpleados() == 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "No hay empleados registrados.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            VentanaNomina ventana =
                new VentanaNomina(this, listaEmpleados);

            ventana.setVisible(true);
        });

        guardarArchivo.addActionListener(e -> guardarNomina());

        menuNomina.add(agregarEmpleado);
        menuNomina.add(calcularNomina);
        menuNomina.addSeparator();
        menuNomina.add(guardarArchivo);

        barraMenu.add(menuNomina);
        setJMenuBar(barraMenu);
    }

    private void guardarNomina() {

        if (listaEmpleados.getCantidadEmpleados() == 0) {
            JOptionPane.showMessageDialog(
                this,
                "No hay empleados para guardar.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        JFileChooser selector = new JFileChooser();
        selector.setSelectedFile(new File("Nomina.txt"));

        int resultado = selector.showSaveDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {

            File archivo = selector.getSelectedFile();

            try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(archivo))) {

                escritor.write(listaEmpleados.convertirATexto());

                JOptionPane.showMessageDialog(
                    this,
                    "La nomina se guardo correctamente.",
                    "Operacion exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Error al guardar: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}