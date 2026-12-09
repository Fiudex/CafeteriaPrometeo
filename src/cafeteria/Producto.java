package cafeteria;

/**
 * Clase base que representa un producto de la cafetería.
 *
 * <p>Implementa la interfaz {@link Descontable} para que cualquier producto
 * pueda calcular un precio rebajado.</p>
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Producto implements Descontable {

    // Encapsulación: todos los atributos son privados.
    private String nombre;
    private double precio;
    private String categoria;
    private double IVA;

    /**
     * Constructor completo de Producto.
     *
     * @param nombre    nombre del producto (si es nulo o vacío se usa "Producto sin nombre")
     * @param precio    precio sin IVA; no puede ser negativo
     * @param categoria categoría del producto (si es nula o vacía se usa "Sin categoría")
     * @param IVA       porcentaje de IVA, por ejemplo 10
     * @throws IllegalArgumentException si el precio es negativo
     */
    public Producto(String nombre, double precio, String categoria, double IVA) {
        setNombre(nombre);
        setPrecio(precio);
        setCategoria(categoria);
        setIVA(IVA);
    }

    /**
     * Devuelve el nombre del producto.
     *
     * @return nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre. Se valida que no sea nulo ni esté vacío.
     *
     * @param nombre nuevo nombre; si es nulo o vacío se usa "Producto sin nombre"
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            this.nombre = "Producto sin nombre";
        } else {
            this.nombre = nombre.trim();
        }
    }

    /**
     * Devuelve el porcentaje de IVA del producto.
     *
     * @return porcentaje de IVA
     */
    public double getIVA() {
        return IVA;
    }

    /**
     * Cambia el porcentaje de IVA.
     *
     * @param IVA nuevo porcentaje de IVA
     */
    public void setIVA(double IVA) {
        this.IVA = IVA;
    }

    /**
     * Devuelve el precio sin IVA.
     *
     * @return precio del producto
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Cambia el precio. No se permiten precios negativos: en lugar de poner
     * el precio a 0 en silencio, se lanza una excepción para que quien crea
     * el producto se entere del error.
     *
     * @param precio nuevo precio sin IVA
     * @throws IllegalArgumentException si el precio es negativo
     */
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException(
                    "El precio de \"" + nombre + "\" no puede ser negativo (" + precio + ").");
        }
        this.precio = precio;
    }

    /**
     * Devuelve la categoría del producto.
     *
     * @return categoría del producto
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Cambia la categoría del producto.
     *
     * @param categoria nueva categoría; si es nula o vacía se usa "Sin categoría"
     */
    public void setCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            this.categoria = "Sin categoría";
        } else {
            this.categoria = categoria.trim();
        }
    }

    /**
     * Devuelve una cadena con la información básica del producto.
     * Las clases hijas sobrescriben este método con {@code @Override}.
     *
     * @return texto con nombre, precio, categoría e IVA
     */
    public String mostrarInformacion() {
        return String.format("%s - %.2f € - Categoría: %s - Iva: %.2f",
                nombre, precio, categoria, IVA);
    }

    /**
     * Calcula el precio tras aplicar un descuento porcentual.
     *
     * <p>El método NO modifica el precio original del producto; únicamente
     * devuelve el precio resultante.</p>
     *
     * @param porcentaje porcentaje de descuento entre 0 y 100
     * @return precio con el descuento aplicado, o el precio original si el
     *         porcentaje no es válido
     */
    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            // Si el porcentaje no es válido, se devuelve el precio original.
            return precio;
        }

        return precio - (precio * porcentaje / 100.0);
    }
}
