package cl.lacasadelpapel.vista;

import org.junit.Test;

import javax.swing.SwingUtilities;

import static org.junit.Assert.assertTrue;

/**
 * Pruebas de integración ligera sobre VentanaCalculadora para verificar la
 * respuesta de eventos de selección, botón Calcular y botón Limpiar.
 */
public class VentanaCalculadoraTest {

    @Test
    public void eventosDeCalculoYLimpiezaActualizanResultadosEHistorial() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            VentanaCalculadora ventana = new VentanaCalculadora();
            try {
                ventana.seleccionarFigura("Caja");
                ventana.setDatosCaja("20", "10", "5");
                ventana.getBtnCalcular().doClick();

                assertTrue(ventana.getTextoVolumen().contains("1000.00"));
                assertTrue(ventana.getTextoSuperficie().contains("700.00"));
                assertTrue(ventana.getTextoHistorial().contains("[Caja]"));

                ventana.seleccionarFigura("Cilindro");
                ventana.setDatosCilindro("3", "10");
                ventana.getBtnCalcular().doClick();
                assertTrue(ventana.getTextoVolumen().contains("282.74"));
                assertTrue(ventana.getTextoHistorial().contains("[Cilindro]"));

                ventana.seleccionarFigura("Esfera");
                ventana.setDatosEsfera("5");
                ventana.getBtnCalcular().doClick();
                assertTrue(ventana.getTextoVolumen().contains("523.60"));
                assertTrue(ventana.getTextoHistorial().contains("[Esfera]"));

                ventana.getBtnLimpiar().doClick();
                assertTrue(ventana.getTextoVolumen().contains("—"));
            } finally {
                ventana.dispose();
            }
        });
    }
}
