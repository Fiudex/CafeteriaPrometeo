package cafeteria;

/**
 * Representa al cliente que realiza la compra.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Cliente {

    private String nombre;
    private String telefono;

    /**
     * Crea un cliente.
     *
     * @param nombre   nombre del cliente
     * @param telefono teléfono de contacto
     */
    public Cliente(String nombre, String telefono) {
        setNombre(nombre);
        setTelefono(telefono);
    }

    /**
     * Devuelve el nombre del cliente.
     *
     * @return nombre del cliente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre del cliente.
     *
     * @param nombre nuevo nombre; si es nulo o vacío se usa "Cliente sin nombre"
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            this.nombre = "Cliente sin nombre";
        } else {
            this.nombre = nombre.trim();
        }
    }

    /**
     * Devuelve el teléfono del cliente.
     *
     * @return teléfono del cliente
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Cambia el teléfono del cliente.
     *
     * @param telefono nuevo teléfono; si es nulo o vacío se usa "No indicado"
     */
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            this.telefono = "No indicado";
        } else {
            this.telefono = telefono.trim();
        }
    }

    /**
     * Devuelve los datos del cliente como texto.
     *
     * @return texto con nombre y teléfono
     */
    public String mostrarInformacion() {
        return "Cliente: " + nombre + " - Teléfono: " + telefono;
    }
}
