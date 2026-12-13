
package EJERCICIO02_HOTEL;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class PrincipalHotel {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ex) {
                System.out.println(
                    "No se pudo aplicar el estilo del sistema."
                );
            }

            VentanaPrincipalHotel ventana =
                new VentanaPrincipalHotel();

            ventana.setVisible(true);
        });
    }
}
