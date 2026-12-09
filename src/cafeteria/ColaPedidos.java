package cafeteria;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * EC2 - Punto 3: cola de tickets pendientes de atender.
 *
 * Queue es una INTERFAZ (dice qué se puede hacer: añadir al final, sacar
 * del principio...). LinkedList es la CLASE que la implementa (cómo se hace).
 *
 * Funciona en orden FIFO (First In, First Out): el primer ticket que entra
 * es el primero que se atiende, como la cola de una cafetería real.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class ColaPedidos {

    private Queue<Ticket> pendientes;

    /**
     * Crea una cola vacía.
     */
    public ColaPedidos() {
        pendientes = new LinkedList<>();
    }

    /**
     * Añade un ticket al FINAL de la cola.
     *
     * @param ticket ticket que se añade; si es nulo no se añade
     */
    public void agregarTicket(Ticket ticket) {
        if (ticket == null) {
            System.out.println("No se puede añadir un ticket nulo a la cola.");
            return;
        }
        pendientes.add(ticket);
        System.out.println("Ticket nº " + ticket.getNumeroTicket() + " ("
                + ticket.getCliente().getNombre() + ") añadido a la cola.");
    }

    /**
     * Saca el PRIMER ticket de la cola, lo muestra y lo devuelve.
     *
     * remove() lanza NoSuchElementException si la cola está vacía.
     * La capturamos con try-catch para que el programa NO se detenga
     * y mostramos un mensaje claro.
     *
     * @return el ticket atendido, o null si no había ninguno
     */
    public Ticket atenderSiguiente() {
        try {
            Ticket ticket = pendientes.remove();

            System.out.println("\n>>> Atendiendo ticket nº " + ticket.getNumeroTicket());
            ticket.mostrarTicket();
            System.out.println("Tickets pendientes: " + pendientes.size());
            return ticket;

        } catch (NoSuchElementException e) {
            System.out.println("\n>>> No hay tickets pendientes: la cola está vacía.");
            return null;
        }
    }

    /**
     * Devuelve el siguiente ticket SIN sacarlo de la cola (peek).
     *
     * @return siguiente ticket, o null si la cola está vacía
     */
    public Ticket verSiguiente() {
        return pendientes.peek();
    }

    /**
     * Devuelve cuántos tickets quedan por atender.
     *
     * @return número de tickets pendientes
     */
    public int getNumeroPendientes() {
        return pendientes.size();
    }

    /**
     * Indica si no quedan tickets pendientes.
     *
     * @return true si la cola está vacía
     */
    public boolean estaVacia() {
        return pendientes.isEmpty();
    }
}
