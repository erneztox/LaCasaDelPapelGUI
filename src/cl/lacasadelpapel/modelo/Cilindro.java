package cl.lacasadelpapel.modelo;

/**
 * Representa un producto cilíndrico (por ejemplo, tubos o rollos) en centímetros.
 */
public class Cilindro extends FiguraGeometrica {

    private final double radioCm;
    private final double alturaCm;

    public Cilindro(double radioCm, double alturaCm) {
        super("Cilindro");
        this.radioCm = validarDimensionPositiva(radioCm, "Radio");
        this.alturaCm = validarDimensionPositiva(alturaCm, "Altura");
    }

    public double getRadioCm() {
        return radioCm;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    @Override
    public double calcularVolumen() {
        return Math.PI * Math.pow(radioCm, 2) * alturaCm;
    }

    @Override
    public double calcularSuperficie() {
        return 2.0 * Math.PI * radioCm * (radioCm + alturaCm);
    }

    @Override
    public String getDescripcionDimensiones() {
        return String.format("Radio: %.2f cm | Altura: %.2f cm", radioCm, alturaCm);
    }
}
