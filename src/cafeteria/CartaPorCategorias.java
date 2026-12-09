package cafeteria;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * EC2 - Punto 2: agrupa los productos de la cafetería por categoría.
 *
 * Usa un HashMap<String, ArrayList<Producto>>:
 *  - La CLAVE (String) es el nombre de la categoría: "Bebidas", "Comidas"...
 *  - El VALOR (ArrayList<Producto>) es la lista de productos de esa categoría.
 *
 * Un HashMap funciona como un diccionario: buscas por la clave y obtienes
 * su valor directamente, sin recorrer nada.
 */
public class CartaPorCategorias {

    private HashMap<String, ArrayList<Producto>> categorias;

    public CartaPorCategorias() {
        categorias = new HashMap<>();
    }

    /**
     * Crea una categoría vacía si todavía no existe.
     */
    public void crearCategoria(String categoria) {
        if (!categorias.containsKey(categoria)) {
            categorias.put(categoria, new ArrayList<>());
        }
    }

    /**
     * Añade un producto a una categoría. Si la categoría no existe, se crea.
     */
    public void agregarProducto(String categoria, Producto producto) {
        crearCategoria(categoria);
        categorias.get(categoria).add(producto);
    }

    /**
     * Devuelve la lista de productos de una categoría
     * (o una lista vacía si no existe).
     */
    public ArrayList<Producto> getProductos(String categoria) {
        return categorias.getOrDefault(categoria, new ArrayList<>());
    }

    /**
     * Recorre el HashMap y muestra cada categoría con sus productos.
     * keySet() devuelve todas las claves del mapa.
     */
    public void mostrarCategorias() {
        System.out.println("\n--- CARTA POR CATEGORÍAS ---");

        for (String categoria : categorias.keySet()) {
            ArrayList<Producto> lista = categorias.get(categoria);
            System.out.println("[" + categoria + "] (" + lista.size() + " productos)");

            for (Producto p : lista) {
                System.out.println("   - " + p.mostrarInformacion());
            }
        }
    }
}
