package cafeteria;

import java.util.ArrayList;

/**
 * Representa una venta de la cafetería.
 *
 * Esta clase utiliza composición porque contiene un Cliente, un Camarero y
 * una lista de objetos Producto.
 *
 * EC2: el array de productos se ha sustituido por un {@code ArrayList<Producto>}.
 * Ventajas frente al array:
 *  - No hay que indicar una capacidad máxima: la lista crece sola.
 *  - Ya no hace falta un contador manual: productos.size() nos dice cuántos hay.
 *  - Se pueden eliminar elementos fácilmente con remove().
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Ticket {

    // Contador compartido por todos los tickets para generar números únicos
    // dentro de cada ejecución del programa.
    private static int siguienteNumero = 1;

    private final int numeroTicket;
    private Cliente cliente;
    private Camarero camarero;
    private ArrayList<Producto> productos;

    /**
     * Crea un ticket vacío.
     *
     * @param cliente cliente asociado al ticket
     * @param camarero camarero que atiende la venta
     */
    public Ticket(Cliente cliente, Camarero camarero) {
        this.numeroTicket = siguienteNumero++;
        this.cliente = cliente;
        this.camarero = camarero;
        this.productos = new ArrayList<>();
    }

    /**
     * Devuelve el número único del ticket.
     *
     * @return número del ticket
     */
    public int getNumeroTicket() {
        return numeroTicket;
    }

    /**
     * Devuelve el cliente del ticket.
     *
     * @return cliente asociado
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Cambia el cliente del ticket.
     *
     * @param cliente nuevo cliente
     */
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * Devuelve el camarero que atiende el ticket.
     *
     * @return camarero asociado
     */
    public Camarero getCamarero() {
        return camarero;
    }

    /**
     * Cambia el camarero del ticket.
     *
     * @param camarero nuevo camarero
     */
    public void setCamarero(Camarero camarero) {
        this.camarero = camarero;
    }

    /**
     * Devuelve la lista de productos del ticket.
     *
     * @return lista de productos (una entrada por unidad)
     */
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    /**
     * Se mantiene este método de la EC1 para no romper el resto del código,
     * pero ahora simplemente devuelve el tamaño de la lista.
     *
     * @return número de productos del ticket
     */
    public int getContadorProductos() {
        return productos.size();
    }

    /**
     * Añade un producto al ticket tantas veces como indique la cantidad.
     * Por ejemplo, 2 cafés = el objeto Café aparece 2 veces en la lista.
     *
     * @param producto producto que se añade
     * @param cantidad número de unidades (mayor que 0)
     * @return true si se añade correctamente; false en caso contrario
     */
    public boolean agregarProducto(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            System.out.println("Producto o cantidad no válidos.");
            return false;
        }

        for (int i = 0; i < cantidad; i++) {
            productos.add(producto);
        }
        return true;
    }

    /**
     * Versión cómoda para añadir una sola unidad (sobrecarga de métodos).
     *
     * @param producto producto que se añade
     * @return true si se añade correctamente
     */
    public boolean agregarProducto(Producto producto) {
        return agregarProducto(producto, 1);
    }

    /**
     * Elimina un producto del ticket según su número de línea,
     * tal y como aparece al mostrar el ticket (empezando en 1).
     *
     * @param numeroLinea posición del producto en el ticket (1, 2, 3...)
     * @return true si se ha eliminado; false si esa línea no existe
     */
    public boolean eliminarProducto(int numeroLinea) {
        // La lista empieza a contar en 0 y el usuario en 1.
        int indice = numeroLinea - 1;

        if (indice < 0 || indice >= productos.size()) {
            System.out.println("No existe la línea " + numeroLinea + " en el ticket.");
            return false;
        }

        Producto eliminado = productos.remove(indice);
        System.out.println("Producto eliminado del ticket: " + eliminado.getNombre());
        return true;
    }

    /**
     * Elimina la primera unidad de un producto buscándolo por su nombre.
     *
     * @param nombre nombre del producto (no distingue mayúsculas)
     * @return true si se ha encontrado y eliminado
     */
    public boolean eliminarProducto(String nombre) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return eliminarProducto(i + 1);
            }
        }
        System.out.println("No hay ningún producto llamado \"" + nombre + "\" en el ticket.");
        return false;
    }

    /**
     * Recorre la lista con un for-each y suma el precio de cada producto
     * con su IVA (igual que en la EC1).
     *
     * @return importe total con IVA
     */
    public double calcularTotal() {
        double total = 0;

        for (Producto p : productos) {
            total += p.getPrecio() * (1 + (p.getIVA() / 100));
        }

        return total;
    }

    /**
     * Devuelve el ticket completo como texto.
     *
     * Tener este método separado resulta útil porque el mismo texto se puede
     * mostrar en consola y también guardar en un archivo.
     *
     * @return texto completo del ticket
     */
    public String generarTextoTicket() {
        StringBuilder texto = new StringBuilder();

        texto.append("==============================\n");
        texto.append("       CAFETERÍA JAVA\n");
        texto.append("==============================\n");
        texto.append("Ticket nº: ").append(numeroTicket).append("\n");

        if (cliente != null) {
            texto.append("Cliente: ").append(cliente.getNombre()).append("\n");
        } else {
            texto.append("Cliente: no asignado\n");
        }

        if (camarero != null) {
            texto.append("Camarero: ")
                    .append(camarero.getNombre())
                    .append(" - Código: ")
                    .append(camarero.getCodigoEmpleado())
                    .append("\n");
        } else {
            texto.append("Camarero: no asignado\n");
        }

        texto.append("Productos:\n");

        if (productos.isEmpty()) {
            texto.append("No hay productos en el ticket.\n");
        } else {
            for (int i = 0; i < productos.size(); i++) {
                Producto p = productos.get(i);
                double totalLinea = p.getPrecio() * (1 + (p.getIVA() / 100));
                texto.append(i + 1)
                        .append(". ")
                        .append(p.mostrarInformacion())
                        .append(String.format(" -> con IVA: %.2f €", totalLinea))
                        .append("\n");
            }
        }

        texto.append(String.format("Total: %.2f €%n", calcularTotal()));
        texto.append("==============================\n");

        return texto.toString();
    }

    /**
     * Muestra por consola toda la información del ticket.
     */
    public void mostrarTicket() {
        System.out.print(generarTextoTicket());
    }
}
