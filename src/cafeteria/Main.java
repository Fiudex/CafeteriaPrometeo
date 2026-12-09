package cafeteria;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase principal del programa.
 *
 * EC2: al arrancar, primero se ejecuta una DEMOSTRACIÓN automática de las
 * cinco novedades (ArrayList, HashMap, Queue, excepciones y JSON). Después
 * se puede abrir el menú interactivo de la EC1, que se conserva y además
 * incluye dos opciones nuevas: eliminar producto y exportar a JSON.
 *
 * @author Jesús Carrión Martín
 * @version 1.0
 */
public class Main {

    /**
     * Constructor privado: Main solo contiene métodos estáticos y no se instancia.
     */
    private Main() {
    }

    /**
     * Punto de entrada del programa: ejecuta la demostración y, si el
     * usuario quiere, abre el menú interactivo.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        demostracionEC2();

        System.out.print("\n¿Quieres abrir el menú interactivo de la cafetería? (s/n): ");
        String respuesta = teclado.hasNextLine() ? teclado.nextLine().trim() : "n";
        if (!respuesta.equalsIgnoreCase("s")) {
            System.out.println("Fin del programa. ¡Hasta pronto!");
            teclado.close();
            return;
        }

        // El camarero será el mismo durante esta ejecución del programa.
        Camarero camarero = new Camarero("Carlos", "C01");

        Producto[] catalogo = {
                new Bebida("Café", 1.80, "Bebida", 10, "mediano"),
                new Comida("Bocadillo", 3.50, "Comida", 10, true),
                new Bebida("Zumo", 2.20, "Bebida", 10,"grande"),
                new Producto("Galleta", 1.00, "Dulce", 10),
                new Comida("Croissant", 1.70, "Comida", 10,false)
        };

        // Esta clase se encarga del archivo donde guardamos el historial.
        GestorTickets gestorTickets = new GestorTickets();

        System.out.println("=== NUEVO TICKET ===");
        Cliente cliente = crearCliente(teclado);
        Ticket ticketActual = new Ticket(cliente, camarero);

        int opcion;

        do {
            mostrarMenu(ticketActual);
            opcion = leerEntero(teclado, "Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    mostrarCatalogo(catalogo);
                    break;

                case 2:
                    agregarProductoAlTicket(teclado, catalogo, ticketActual);
                    break;

                case 3:
                    ticketActual.mostrarTicket();
                    break;

                case 4:
                    aplicarDescuento(teclado, ticketActual);
                    break;

                case 5:
                    System.out.printf("Total actual del ticket: %.2f €%n",
                            ticketActual.calcularTotal());
                    break;

                case 6:
                    /*
                     * Finalizamos el ticket actual y lo guardamos en disco.
                     * Después se crea un nuevo cliente y un nuevo Ticket.
                     */
                    if (gestorTickets.guardarTicket(ticketActual)) {
                        System.out.println("Ticket nº "
                                + ticketActual.getNumeroTicket()
                                + " guardado correctamente.");

                        System.out.println("\n=== NUEVO TICKET ===");
                        cliente = crearCliente(teclado);
                        ticketActual = new Ticket(cliente, camarero);

                        System.out.println("Nuevo ticket nº "
                                + ticketActual.getNumeroTicket()
                                + " creado.");
                    } else {
                        System.out.println("No se puede guardar un ticket vacío.");
                    }
                    break;

                case 7:
                    gestorTickets.mostrarTicketsGuardados();
                    break;

                case 8:
                    eliminarProductoDelTicket(teclado, ticketActual);
                    break;

                case 9:
                    new ExportadorJSON().exportarTicket(ticketActual);
                    break;

                case 0:
                    if (ticketActual.getContadorProductos() > 0) {
                        System.out.println("ATENCIÓN: el ticket actual tiene productos "
                                + "pero no se ha finalizado ni guardado.");
                    }
                    System.out.println("Gracias por utilizar Cafetería Java.");
                    break;

                default:
                    System.out.println("Opción incorrecta. Inténtelo de nuevo.");
            }

            System.out.println();

        } while (opcion != 0);

        teclado.close();
    }

    /**
     * Muestra las opciones principales e indica qué ticket está abierto.
     */
    private static void mostrarMenu(Ticket ticketActual) {
        System.out.println("================================");
        System.out.println("         CAFETERÍA JAVA");
        System.out.println("       Ticket actual: nº "
                + ticketActual.getNumeroTicket());
        System.out.println("================================");
        System.out.println("1. Ver productos disponibles");
        System.out.println("2. Añadir producto al ticket actual");
        System.out.println("3. Mostrar ticket actual");
        System.out.println("4. Aplicar descuento a un producto");
        System.out.println("5. Consultar total actual");
        System.out.println("6. Finalizar y guardar ticket");
        System.out.println("7. Ver tickets guardados");
        System.out.println("8. Eliminar producto del ticket (EC2)");
        System.out.println("9. Exportar ticket actual a JSON (EC2)");
        System.out.println("0. Salir");
        System.out.println("================================");
    }

    /**
     * Crea un cliente usando los datos introducidos por teclado.
     */
    private static Cliente crearCliente(Scanner teclado) {
        String nombre;
        String telefono;

        do {
            System.out.print("Nombre del cliente: ");
            nombre = teclado.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
            }
        } while (nombre.isEmpty());

        System.out.print("Teléfono del cliente: ");
        telefono = teclado.nextLine().trim();

        return new Cliente(nombre, telefono);
    }

    /**
     * Recorre el array del catálogo y muestra todos los productos.
     */
    private static void mostrarCatalogo(Producto[] catalogo) {
        System.out.println("\n--- PRODUCTOS DISPONIBLES ---");

        for (int i = 0; i < catalogo.length; i++) {
            System.out.println((i + 1) + ". " + catalogo[i].mostrarInformacion());
        }
    }

    /**
     * Permite elegir un producto del catálogo y añadirlo al ticket actual.
     */
    private static void agregarProductoAlTicket(Scanner teclado,
                                                 Producto[] catalogo,
                                                 Ticket ticket) {
        mostrarCatalogo(catalogo);

        int numeroProducto = leerEntero(teclado,
                "Seleccione el número del producto que desea añadir: ");

        if (numeroProducto < 1 || numeroProducto > catalogo.length) {
            System.out.println("El producto seleccionado no existe.");
            return;
        }

        Producto productoElegido = catalogo[numeroProducto - 1];

        int cantidad = leerEntero(teclado, "Introduce cantidad: ");

        boolean agregado = ticket.agregarProducto(productoElegido, cantidad);

        if (agregado) {
            System.out.println("Producto añadido correctamente: "
                    + productoElegido.getNombre());
        }
    }

    /**
     * Aplica un descuento a un producto para demostrar la interfaz
     * Descontable. Igual que en la versión anterior, el descuento se calcula
     * y se muestra, pero no modifica el precio original del catálogo.
     */
    private static void aplicarDescuento(Scanner teclado, Ticket ticket) {

        if (ticket.getContadorProductos() == 0) {
            System.out.println("No hay productos en el ticket.");
            return;
        }

        System.out.println("\n--- PRODUCTOS DEL TICKET ---");

        ArrayList<Producto> productos = ticket.getProductos();

        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i).mostrarInformacion());
        }

        int numeroProducto = leerEntero(teclado,
                "Seleccione el producto al que desea aplicar el descuento: ");

        if (numeroProducto < 1 || numeroProducto > ticket.getContadorProductos()) {
            System.out.println("El producto seleccionado no existe en el ticket.");
            return;
        }

        double porcentaje = leerDouble(teclado,
                "Introduzca el porcentaje de descuento (0-100): ");

        if (porcentaje < 0 || porcentaje > 100) {
            System.out.println("El porcentaje debe estar entre 0 y 100.");
            return;
        }

        Producto producto = productos.get(numeroProducto - 1);
        Descontable descontable = producto;
        double precioConDescuento = descontable.aplicarDescuento(porcentaje);

        System.out.println("\n--- DESCUENTO ---");
        System.out.println("Producto: " + producto.getNombre());
        System.out.printf("Precio original: %.2f €%n", producto.getPrecio());
        System.out.printf("Descuento aplicado: %.2f%%%n", porcentaje);
        System.out.printf("Precio con descuento: %.2f €%n", precioConDescuento);
    }

    /**
     * EC2: muestra el ticket y elimina la línea que elija el usuario.
     */
    private static void eliminarProductoDelTicket(Scanner teclado, Ticket ticket) {
        if (ticket.getContadorProductos() == 0) {
            System.out.println("No hay productos en el ticket.");
            return;
        }
        ticket.mostrarTicket();
        int linea = leerEntero(teclado, "Número de línea a eliminar: ");
        ticket.eliminarProducto(linea);
    }

    // =====================================================================
    //                 DEMOSTRACIÓN DE LAS NOVEDADES DE LA EC2
    // =====================================================================

    private static void titulo(String texto) {
        System.out.println("\n##################################################");
        System.out.println("  " + texto);
        System.out.println("##################################################");
    }

    /**
     * Ejecuta, sin necesidad de teclado, una prueba de cada punto de la EC2.
     */
    private static void demostracionEC2() {
        Camarero carlos = new Camarero("Carlos", "C01");

        Producto cafe = new Bebida("Café", 1.80, "Bebida", 10, "mediano");
        Producto zumo = new Bebida("Zumo", 2.20, "Bebida", 10, "grande");
        Producto bocadillo = new Comida("Bocadillo", 3.50, "Comida", 10, true);
        Producto croissant = new Comida("Croissant", 1.70, "Comida", 10, false);
        Producto tarta = new Producto("Tarta de queso", 3.00, "Postre", 10);
        Producto galleta = new Producto("Galleta", 1.00, "Postre", 10);

        // ---------- 1. ArrayList en Ticket ----------
        titulo("1. ArrayList: añadir y eliminar productos");
        Ticket ticketAna = new Ticket(new Cliente("Ana López", "600111222"), carlos);
        ticketAna.agregarProducto(cafe);
        ticketAna.agregarProducto(bocadillo);
        ticketAna.agregarProducto(galleta, 2);
        System.out.println("Ticket con 4 productos:");
        ticketAna.mostrarTicket();

        System.out.println("\nEliminamos la línea 3 y una Galleta por nombre:");
        ticketAna.eliminarProducto(3);
        ticketAna.eliminarProducto("Galleta");
        ticketAna.eliminarProducto(10); // línea que no existe: no falla
        ticketAna.mostrarTicket();

        // ---------- 2. HashMap por categorías ----------
        titulo("2. HashMap: productos agrupados por categoría");
        CartaPorCategorias carta = new CartaPorCategorias();
        carta.agregarProducto("Bebidas", cafe);
        carta.agregarProducto("Bebidas", zumo);
        carta.agregarProducto("Comidas", bocadillo);
        carta.agregarProducto("Comidas", croissant);
        carta.agregarProducto("Postres", tarta);
        carta.agregarProducto("Postres", galleta);
        carta.mostrarCategorias();

        // ---------- 3. Cola de tickets (FIFO) ----------
        titulo("3. Queue: cola de tickets pendientes (FIFO)");
        Ticket ticketLuis = new Ticket(new Cliente("Luis", "600333444"), carlos);
        ticketLuis.agregarProducto(zumo);
        ticketLuis.agregarProducto(croissant);

        Ticket ticketMarta = new Ticket(new Cliente("Marta", "600555666"), carlos);
        ticketMarta.agregarProducto(tarta);
        ticketMarta.agregarProducto(cafe, 2);

        ColaPedidos cola = new ColaPedidos();
        cola.agregarTicket(ticketAna);   // entra 1º -> sale 1º
        cola.agregarTicket(ticketLuis);  // entra 2º
        cola.agregarTicket(ticketMarta); // entra 3º
        System.out.println("Tickets en cola: " + cola.getNumeroPendientes());

        cola.atenderSiguiente(); // atiende a Ana

        // ---------- 4. Excepciones ----------
        titulo("4. Excepciones");
        System.out.println("a) Intentamos crear un producto con precio negativo:");
        try {
            Producto erroneo = new Producto("Té", -2.50, "Bebida", 10);
            System.out.println("Creado: " + erroneo.mostrarInformacion()); // no llega
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR controlado: " + e.getMessage());
        }

        System.out.println("\nb) Vaciamos la cola e intentamos atender uno más:");
        cola.atenderSiguiente(); // Luis
        cola.atenderSiguiente(); // Marta
        cola.atenderSiguiente(); // cola vacía -> mensaje, sin fallar
        System.out.println("El programa sigue funcionando con normalidad.");

        // ---------- 5. Exportación a JSON ----------
        titulo("5. Exportación del ticket a JSON (Gson)");
        ExportadorJSON exportador = new ExportadorJSON();
        exportador.exportarTicket(ticketMarta); // genera ticket.json

        System.out.println("\nProbamos una ruta imposible para forzar un error de escritura:");
        exportador.exportarTicket(ticketMarta, "carpeta_que_no_existe/ticket.json");
    }

    private static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Debe introducir un número entero.");
            }
        }
    }

    private static double leerDouble(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().replace(',', '.');

            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Debe introducir un número válido.");
            }
        }
    }
}
