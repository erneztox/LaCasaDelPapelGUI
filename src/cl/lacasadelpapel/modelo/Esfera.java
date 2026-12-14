package cl.lacasadelpapel.modelo;

/**
 * Representa un producto esférico (por ejemplo, esferas decorativas) en centímetros.
 */
public class Esfera extends FiguraGeometrica {

    private final double radioCm;

    public Esfera(double radioCm) {
        super("Esfera");
        this.radioCm = validarDimensionPositiva(radioCm, "Radio");
    }

    public double getRadioCm() {
        return radioCm;
    }

    @Override
    public double calcularVolumen() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radioCm, 3);
    }

    @Override
    public double calcularSuperficie() {
        return 4.0 * Math.PI * Math.pow(radioCm, 2);
    }

    @Override
    public String getDescripcionDimensiones() {
        return String.format("Radio: %.2f cm", radioCm);
    }
}
