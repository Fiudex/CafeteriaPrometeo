package cafeteria;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase Ticket (añadir, eliminar y calcular el total).
 */
class TicketTest {

    private Ticket ticket;
    private Producto cafe;
    private Producto bocadillo;

    @BeforeEach
    void setUp() {
        ticket = new Ticket(new Cliente("Ana", "600111222"), new Camarero("Carlos", "C01"));
        cafe = new Bebida("Café", 2.00, "Bebida", 10, "mediano");
        bocadillo = new Comida("Bocadillo", 4.00, "Comida", 10, true);
    }

    @AfterEach
    void tearDown() {
        ticket = null;
    }

    // ---------- Casos positivos ----------

    @Test
    @DisplayName("Un ticket nuevo está vacío y su total es 0")
    void ticketNuevoVacio() {
        assertEquals(0, ticket.getContadorProductos());
        assertEquals(0.0, ticket.calcularTotal(), 0.001);
    }

    @Test
    @DisplayName("Añadir 2 cafés mete 2 unidades en la lista")
    void agregarConCantidad() {
        assertTrue(ticket.agregarProducto(cafe, 2));
        assertEquals(2, ticket.getContadorProductos());
    }

    @Test
    @DisplayName("El total suma los precios con IVA")
    void totalConIva() {
        ticket.agregarProducto(cafe);      // 2,00 + 10 % = 2,20
        ticket.agregarProducto(bocadillo); // 4,00 + 10 % = 4,40
        assertEquals(6.60, ticket.calcularTotal(), 0.001);
    }

    @Test
    @DisplayName("Se puede eliminar por número de línea y por nombre")
    void eliminarProducto() {
        ticket.agregarProducto(cafe);
        ticket.agregarProducto(bocadillo);
        assertTrue(ticket.eliminarProducto(1));
        assertTrue(ticket.eliminarProducto("bocadillo"));
        assertEquals(0, ticket.getContadorProductos());
    }

    @Test
    @DisplayName("Cada ticket recibe un número distinto")
    void numerosDistintos() {
        Ticket otro = new Ticket(new Cliente("Luis", "600333444"), new Camarero("Carlos", "C01"));
        assertNotEquals(ticket.getNumeroTicket(), otro.getNumeroTicket());
    }

    // ---------- Casos negativos ----------

    @Test
    @DisplayName("No se añade un producto nulo ni una cantidad 0 o negativa")
    void agregarInvalido() {
        assertFalse(ticket.agregarProducto(null, 1));
        assertFalse(ticket.agregarProducto(cafe, 0));
        assertFalse(ticket.agregarProducto(cafe, -3));
        assertEquals(0, ticket.getContadorProductos());
    }

    @Test
    @DisplayName("Eliminar una línea o un nombre que no existe devuelve false")
    void eliminarInexistente() {
        ticket.agregarProducto(cafe);
        assertFalse(ticket.eliminarProducto(5));
        assertFalse(ticket.eliminarProducto(0));
        assertFalse(ticket.eliminarProducto("Pizza"));
        assertEquals(1, ticket.getContadorProductos());
    }
}
