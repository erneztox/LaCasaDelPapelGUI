package cl.lacasadelpapel.modelo;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias JUnit 4 para validar la jerarquía de figuras geométricas,
 * cálculos matemáticos de volumen y superficie, polimorfismo y validaciones.
 */
public class FigurasGeometricasTest {

    private static final double DELTA = 1e-4;

    @Test
    public void cajaCalculaVolumenYSuperficieCorrectamente() {
        Caja caja = new Caja(10.0, 5.0, 4.0);
        assertEquals("Caja", caja.getNombre());
        assertEquals(200.0, caja.calcularVolumen(), DELTA);
        assertEquals(220.0, caja.calcularSuperficie(), DELTA);
    }

    @Test
    public void cilindroCalculaVolumenYSuperficieCorrectamente() {
        Cilindro cilindro = new Cilindro(3.0, 10.0);
        assertEquals("Cilindro", cilindro.getNombre());
        assertEquals(Math.PI * 9.0 * 10.0, cilindro.calcularVolumen(), DELTA);
        assertEquals(2.0 * Math.PI * 3.0 * 13.0, cilindro.calcularSuperficie(), DELTA);
    }

    @Test
    public void esferaCalculaVolumenYSuperficieCorrectamente() {
        Esfera esfera = new Esfera(6.0);
        assertEquals("Esfera", esfera.getNombre());
        assertEquals((4.0 / 3.0) * Math.PI * 216.0, esfera.calcularVolumen(), DELTA);
        assertEquals(4.0 * Math.PI * 36.0, esfera.calcularSuperficie(), DELTA);
    }

    @Test
    public void polimorfismoSobreJerarquiaFuncionaParaTodasLasFiguras() {
        FiguraGeometrica[] productos = {
                new Caja(2.0, 3.0, 4.0),
                new Cilindro(2.0, 5.0),
                new Esfera(3.0)
        };
        for (FiguraGeometrica figura : productos) {
            assertTrue(figura.calcularVolumen() > 0.0);
            assertTrue(figura.calcularSuperficie() > 0.0);
            assertTrue(figura.getDescripcionDimensiones().contains("cm"));
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaDimensionCeroONegativaEnCaja() {
        new Caja(10.0, 0.0, 5.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaRadioNegativoEnCilindro() {
        new Cilindro(-2.0, 8.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaRadioNoNumericoEnEsfera() {
        new Esfera(Double.NaN);
    }
}
