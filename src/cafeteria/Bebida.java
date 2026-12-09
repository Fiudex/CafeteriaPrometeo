package cafeteria;

/**
 * Clase hija de {@link Producto} que representa una bebida.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Bebida extends Producto {

    // Atributo propio de la clase hija.
    private String tamanio;

    /**
     * Crea una bebida.
     *
     * @param nombre    nombre de la bebida
     * @param precio    precio sin IVA; no puede ser negativo
     * @param categoria categoría del producto
     * @param IVA       porcentaje de IVA
     * @param tamanio   tamaño (pequeño, mediano, grande...); si está vacío se usa "normal"
     * @throws IllegalArgumentException si el precio es negativo
     */
    public Bebida(String nombre, double precio, String categoria, double IVA, String tamanio) {
        super(nombre, precio, categoria, IVA);
        setTamanio(tamanio);
    }

    /**
     * Devuelve el tamaño de la bebida.
     *
     * @return tamaño de la bebida
     */
    public String getTamanio() {
        return tamanio;
    }

    /**
     * Cambia el tamaño de la bebida.
     *
     * @param tamanio nuevo tamaño; si es nulo o vacío se usa "normal"
     */
    public void setTamanio(String tamanio) {
        if (tamanio == null || tamanio.isBlank()) {
            this.tamanio = "normal";
        } else {
            this.tamanio = tamanio.trim();
        }
    }

    /**
     * Sobrescritura del método de Producto para mostrar también el tamaño.
     *
     * @return texto con nombre, tamaño, precio e IVA
     */
    @Override
    public String mostrarInformacion() {
        return String.format("%s %s - %.2f € - IVA: %.2f %%",
                getNombre(), tamanio, getPrecio(), getIVA());
    }
}
