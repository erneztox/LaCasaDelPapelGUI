package cl.lacasadelpapel.modelo;

/**
 * Representa un producto con forma de prisma rectangular (Caja) en centímetros.
 */
public class Caja extends FiguraGeometrica {

    private final double longitudCm;
    private final double anchuraCm;
    private final double alturaCm;

    public Caja(double longitudCm, double anchuraCm, double alturaCm) {
        super("Caja");
        this.longitudCm = validarDimensionPositiva(longitudCm, "Longitud");
        this.anchuraCm = validarDimensionPositiva(anchuraCm, "Anchura");
        this.alturaCm = validarDimensionPositiva(alturaCm, "Altura");
    }

    public double getLongitudCm() {
        return longitudCm;
    }

    public double getAnchuraCm() {
        return anchuraCm;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    @Override
    public double calcularVolumen() {
        return longitudCm * anchuraCm * alturaCm;
    }

    @Override
    public double calcularSuperficie() {
        return 2.0 * (longitudCm * anchuraCm + longitudCm * alturaCm + anchuraCm * alturaCm);
    }

    @Override
    public String getDescripcionDimensiones() {
        return String.format("Longitud: %.2f cm | Anchura: %.2f cm | Altura: %.2f cm",
                longitudCm, anchuraCm, alturaCm);
    }
}
