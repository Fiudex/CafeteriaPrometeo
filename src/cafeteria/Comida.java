package cafeteria;

/**
 * Clase hija de {@link Producto} que representa una comida.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Comida extends Producto {

    // Atributo propio de la clase hija.
    private boolean esCaliente;

    /**
     * Crea una comida.
     *
     * @param nombre     nombre de la comida
     * @param precio     precio sin IVA; no puede ser negativo
     * @param categoria  categoría del producto
     * @param IVA        porcentaje de IVA
     * @param esCaliente true si se sirve caliente, false si se sirve fría
     * @throws IllegalArgumentException si el precio es negativo
     */
    public Comida(String nombre, double precio, String categoria, double IVA, boolean esCaliente) {
        super(nombre, precio, categoria, IVA);
        this.esCaliente = esCaliente;
    }

    /**
     * Indica si la comida se sirve caliente.
     *
     * @return true si es caliente
     */
    public boolean isEsCaliente() {
        return esCaliente;
    }

    /**
     * Cambia si la comida se sirve caliente o fría.
     *
     * @param esCaliente true si es caliente
     */
    public void setEsCaliente(boolean esCaliente) {
        this.esCaliente = esCaliente;
    }

    /**
     * Sobrescritura del método de Producto para mostrar la temperatura.
     *
     * @return texto con nombre, temperatura, precio e IVA
     */
    @Override
    public String mostrarInformacion() {
        String temperatura = esCaliente ? "caliente" : "frío";
        return String.format("%s %s - %.2f € - IVA: %.2f %%",
                getNombre(), temperatura, getPrecio(), getIVA());
    }
}
