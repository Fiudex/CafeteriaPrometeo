package cafeteria;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * EC2 - Punto 5: exporta un Ticket a un fichero JSON usando la librería Gson.
 *
 * JSON es un formato de texto para guardar datos con la forma
 * "clave": valor. Lo entiende casi cualquier lenguaje o aplicación.
 *
 * Se construye el JSON "a mano" con JsonObject y JsonArray para elegir
 * exactamente qué datos aparecen (cliente, camarero, productos y total),
 * en vez de volcar el objeto Ticket entero con todos sus atributos.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class ExportadorJSON {

    /**
     * Crea un exportador de tickets a JSON.
     */
    public ExportadorJSON() {
    }

    /** Nombre del fichero que se genera si no se indica otro. */
    public static final String ARCHIVO_POR_DEFECTO = "ticket.json";

    /**
     * Genera ticket.json con los datos del ticket.
     *
     * @param ticket ticket que se quiere exportar
     * @return true si se ha escrito correctamente
     */
    public boolean exportarTicket(Ticket ticket) {
        return exportarTicket(ticket, ARCHIVO_POR_DEFECTO);
    }

    /**
     * Genera un fichero JSON con los datos del ticket.
     *
     * @param ticket ticket que se quiere exportar
     * @param rutaArchivo nombre o ruta del fichero a crear
     * @return true si se ha escrito correctamente
     */
    public boolean exportarTicket(Ticket ticket, String rutaArchivo) {
        if (ticket == null) {
            System.out.println("No hay ticket que exportar.");
            return false;
        }

        // 1) Construimos el objeto JSON principal: { ... }
        JsonObject json = new JsonObject();
        json.addProperty("numeroTicket", ticket.getNumeroTicket());
        json.addProperty("cliente", ticket.getCliente().getNombre());
        json.addProperty("camarero", ticket.getCamarero().getNombre());

        // 2) La lista de productos es un array JSON: [ {...}, {...} ]
        JsonArray productos = new JsonArray();
        for (Producto p : ticket.getProductos()) {
            JsonObject producto = new JsonObject();
            producto.addProperty("nombre", p.getNombre());
            producto.addProperty("precio", redondear(p.getPrecio()));
            producto.addProperty("iva", p.getIVA());
            productos.add(producto);
        }
        json.add("productos", productos);

        // 3) Importe total (con IVA, igual que en el ticket de la EC1)
        json.addProperty("total", redondear(ticket.calcularTotal()));

        // 4) Gson convierte el objeto en texto. setPrettyPrinting = con sangrías.
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String textoJson = gson.toJson(json);

        // 5) Escribimos el fichero. try-with-resources cierra el FileWriter solo.
        try (FileWriter escritor = new FileWriter(rutaArchivo, StandardCharsets.UTF_8)) {
            escritor.write(textoJson);
            System.out.println("Ticket nº " + ticket.getNumeroTicket()
                    + " exportado correctamente a " + rutaArchivo);
            return true;

        } catch (IOException e) {
            System.out.println("Error al escribir el fichero JSON \""
                    + rutaArchivo + "\": " + e.getMessage());
            return false;
        }
    }

    /**
     * Redondea a 2 decimales para que el JSON no muestre cosas como 5.2999999.
     */
    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }
}
