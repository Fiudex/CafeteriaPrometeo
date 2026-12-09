package cafeteria;

/**
 * Representa al empleado que atiende el ticket.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Camarero {

    private String nombre;
    private String codigoEmpleado;

    /**
     * Crea un camarero.
     *
     * @param nombre         nombre del camarero
     * @param codigoEmpleado código interno del empleado
     */
    public Camarero(String nombre, String codigoEmpleado) {
        setNombre(nombre);
        setCodigoEmpleado(codigoEmpleado);
    }

    /**
     * Devuelve el nombre del camarero.
     *
     * @return nombre del camarero
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre del camarero.
     *
     * @param nombre nuevo nombre; si es nulo o vacío se usa "Camarero sin nombre"
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            this.nombre = "Camarero sin nombre";
        } else {
            this.nombre = nombre.trim();
        }
    }

    /**
     * Devuelve el código de empleado.
     *
     * @return código de empleado
     */
    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    /**
     * Cambia el código de empleado.
     *
     * @param codigoEmpleado nuevo código; si es nulo o vacío se usa "SIN-CODIGO"
     */
    public void setCodigoEmpleado(String codigoEmpleado) {
        if (codigoEmpleado == null || codigoEmpleado.isBlank()) {
            this.codigoEmpleado = "SIN-CODIGO";
        } else {
            this.codigoEmpleado = codigoEmpleado.trim();
        }
    }

    /**
     * Devuelve los datos del camarero como texto.
     *
     * @return texto con nombre y código
     */
    public String mostrarInformacion() {
        return "Camarero: " + nombre + " - Código: " + codigoEmpleado;
    }
}
