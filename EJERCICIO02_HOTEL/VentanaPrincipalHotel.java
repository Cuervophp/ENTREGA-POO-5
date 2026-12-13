package EJERCICIO02_HOTEL;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipalHotel extends JFrame {

    private Hotel hotel;

    public VentanaPrincipalHotel() {
        hotel = new Hotel();
        configurarVentana();
        crearMenu();
    }

    private void configurarVentana() {
        setTitle("Sistema de Gestion Hotelera");
        setSize(650, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JLabel titulo = new JLabel(
            "SISTEMA DE GESTION HOTELERA",
            SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel descripcion = new JLabel(
            "Administracion de habitaciones y huespedes",
            SwingConstants.CENTER
        );
        descripcion.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel habitaciones = new JLabel(
            "Total de habitaciones: 10",
            SwingConstants.CENTER
        );
        habitaciones.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(100, 40, 100, 40)
        );

        panel.add(titulo);
        panel.add(descripcion);
        panel.add(habitaciones);

        add(panel, BorderLayout.CENTER);
    }

    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();
        JMenu menuHotel = new JMenu("Hotel");

        JMenuItem consultarHabitaciones =
            new JMenuItem("Consultar habitaciones");

        JMenuItem salidaHuespedes =
            new JMenuItem("Salida de huespedes");

        JMenuItem salir = new JMenuItem("Salir");

        consultarHabitaciones.addActionListener(e -> {
            VentanaHabitaciones ventana =
                new VentanaHabitaciones(this, hotel);
            ventana.setVisible(true);
        });

        salidaHuespedes.addActionListener(e -> {
            VentanaSalida ventana =
                new VentanaSalida(this, hotel);
            ventana.setVisible(true);
        });

        salir.addActionListener(e -> {
            int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea salir del sistema?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        menuHotel.add(consultarHabitaciones);
        menuHotel.add(salidaHuespedes);
        menuHotel.addSeparator();
        menuHotel.add(salir);

        barraMenu.add(menuHotel);
        setJMenuBar(barraMenu);
    }

    public Hotel getHotel() {
        return hotel;
    }
}
