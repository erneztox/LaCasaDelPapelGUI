package cl.lacasadelpapel.modelo;

/**
 * Clase base abstracta que representa una figura geométrica comercializada
 * por la empresa "La casa del papel".
 */
public abstract class FiguraGeometrica {

    private final String nombre;

    protected FiguraGeometrica(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la figura no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Valida que una dimensión geométrica sea finita y estrictamente mayor a cero.
     */
    protected static double validarDimensionPositiva(double valor, String nombreCampo) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0.0) {
            throw new IllegalArgumentException(
                    "El campo '" + nombreCampo + "' debe ser un número positivo mayor que 0 cm.");
        }
        return valor;
    }

    public abstract double calcularVolumen();

    public abstract double calcularSuperficie();

    public abstract String getDescripcionDimensiones();
}
