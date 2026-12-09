package cafeteria;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la cola de pedidos (orden FIFO).
 */
class ColaPedidosTest {

    private ColaPedidos cola;
    private Camarero camarero;

    @BeforeEach
    void setUp() {
        cola = new ColaPedidos();
        camarero = new Camarero("Carlos", "C01");
    }

    @AfterEach
    void tearDown() {
        cola = null;
    }

    @Test
    @DisplayName("El primer ticket en entrar es el primero en salir (FIFO)")
    void ordenFifo() {
        Ticket primero = new Ticket(new Cliente("Ana", "1"), camarero);
        Ticket segundo = new Ticket(new Cliente("Luis", "2"), camarero);
        cola.agregarTicket(primero);
        cola.agregarTicket(segundo);

        assertEquals(2, cola.getNumeroPendientes());
        assertSame(primero, cola.atenderSiguiente());
        assertSame(segundo, cola.atenderSiguiente());
        assertTrue(cola.estaVacia());
    }

    @Test
    @DisplayName("Atender con la cola vacía devuelve null y NO lanza excepción")
    void atenderColaVacia() {
        assertDoesNotThrow(() -> assertNull(cola.atenderSiguiente()));
    }

    @Test
    @DisplayName("Un ticket nulo no se añade a la cola")
    void ticketNulo() {
        cola.agregarTicket(null);
        assertTrue(cola.estaVacia());
    }
}
