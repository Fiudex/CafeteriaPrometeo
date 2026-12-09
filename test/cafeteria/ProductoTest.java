package cafeteria;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase Producto y de sus hijas Bebida y Comida.
 */
class ProductoTest {

    private Producto galleta;

    /** Antes de CADA test se crea un producto nuevo, así los tests no se afectan entre sí. */
    @BeforeEach
    void setUp() {
        galleta = new Producto("Galleta", 2.00, "Dulce", 10);
    }

    /** Después de cada test se "limpia" la referencia. */
    @AfterEach
    void tearDown() {
        galleta = null;
    }

    // ---------- Casos positivos ----------

    @Test
    @DisplayName("El constructor guarda bien los datos")
    void constructorGuardaDatos() {
        assertEquals("Galleta", galleta.getNombre());
        assertEquals(2.00, galleta.getPrecio(), 0.001);
        assertEquals("Dulce", galleta.getCategoria());
        assertEquals(10, galleta.getIVA(), 0.001);
    }

    @Test
    @DisplayName("Un descuento del 50 % deja el precio a la mitad")
    void descuentoValido() {
        assertEquals(1.00, galleta.aplicarDescuento(50), 0.001);
    }

    @Test
    @DisplayName("Aplicar un descuento NO cambia el precio original")
    void descuentoNoModificaPrecio() {
        galleta.aplicarDescuento(20);
        assertEquals(2.00, galleta.getPrecio(), 0.001);
    }

    @Test
    @DisplayName("Bebida muestra su tamaño y Comida si es caliente")
    void clasesHijasMuestranSuInformacion() {
        Bebida cafe = new Bebida("Café", 1.80, "Bebida", 10, "mediano");
        Comida bocadillo = new Comida("Bocadillo", 3.50, "Comida", 10, true);
        assertTrue(cafe.mostrarInformacion().contains("mediano"));
        assertTrue(bocadillo.mostrarInformacion().contains("caliente"));
    }

    // ---------- Casos negativos ----------

    @Test
    @DisplayName("Un precio negativo lanza IllegalArgumentException")
    void precioNegativoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("Error", -1.00, "Dulce", 10));
    }

    @Test
    @DisplayName("Si setPrecio falla, el precio anterior se conserva")
    void setPrecioNegativoNoCambiaPrecio() {
        assertThrows(IllegalArgumentException.class, () -> galleta.setPrecio(-5));
        assertEquals(2.00, galleta.getPrecio(), 0.001);
    }

    @Test
    @DisplayName("Un descuento fuera de 0-100 devuelve el precio original")
    void descuentoInvalido() {
        assertEquals(2.00, galleta.aplicarDescuento(150), 0.001);
        assertEquals(2.00, galleta.aplicarDescuento(-10), 0.001);
    }

    @Test
    @DisplayName("Nombre vacío o nulo se sustituye por un valor por defecto")
    void nombreVacio() {
        galleta.setNombre("   ");
        assertEquals("Producto sin nombre", galleta.getNombre());
        galleta.setNombre(null);
        assertEquals("Producto sin nombre", galleta.getNombre());
    }
}
