# ☕ Cafetería Prometeo

Aplicación de consola en Java que gestiona los tickets de una cafetería: catálogo de productos (bebidas y comidas), creación de tickets con cliente y camarero, descuentos, cola de pedidos por orden de llegada, historial en `tickets.txt` y exportación del ticket a `ticket.json`.

Es el proyecto de **Programación (EC2)** profesionalizado para el **Proyecto 1 de Entornos de Desarrollo**: mismo funcionamiento, pero ahora con control de versiones (Git), Maven, documentación Javadoc y pruebas JUnit 5.

## Estructura del repositorio

```
CafeteriaPrometeo/
├── src/cafeteria/    Código fuente (Producto, Bebida, Comida, Ticket, ColaPedidos...)
├── test/cafeteria/   Pruebas JUnit 5 (ProductoTest, TicketTest, ColaPedidosTest)
├── docs/apidocs/     Documentación Javadoc en HTML (abrir index.html)
├── pom.xml           Configuración de Maven (dependencias y plugins)
├── .gitignore        Archivos que Git no debe guardar
├── LICENSE           Licencia MIT
└── README.md         Este archivo
```

## Requisitos

- **Java JDK 17** o superior
- **Maven 3.9** o superior (IntelliJ IDEA ya lo trae incluido)
- Dependencias que descarga Maven solo: **JUnit 5.11** (tests) y **Gson 2.11** (JSON)

## Compilar, probar y ejecutar

Desde la carpeta del proyecto:

| Acción | Comando |
|---|---|
| Compilar | `mvn compile` |
| Pasar los tests | `mvn test` |
| Ejecutar el programa | `mvn compile exec:java` |
| Regenerar la documentación | `mvn javadoc:javadoc` |

En **IntelliJ IDEA**: *File → Open* → elegir la carpeta (detecta el `pom.xml`). Para ejecutar, botón ▶ junto a `Main`; para los tests, clic derecho en la carpeta `test` → *Run 'All Tests'*.

## Uso

1. Al arrancar se muestra una **demostración automática** de las funciones: lista de productos, carta por categorías, cola de pedidos, control de errores y exportación a JSON.
2. Después pregunta si quieres abrir el **menú interactivo** (escribe `s`):
   - 1 Ver productos · 2 Añadir producto · 3 Mostrar ticket · 4 Aplicar descuento · 5 Consultar total
   - 6 Finalizar y guardar ticket (en `tickets.txt`) · 7 Ver tickets guardados
   - 8 Eliminar producto del ticket · 9 Exportar ticket a JSON · 0 Salir

## Ramas

| Rama | Para qué sirve |
|---|---|
| `main` | Versión estable, la que se entrega |
| `dev` | Integración: aquí se juntan las funcionalidades antes de pasar a `main` |
| `feature/javadoc` | Documentación de clases y métodos |
| `feature/tests-junit` | Pruebas unitarias con JUnit 5 |

## Autoría

**Jesús Carrión Martín** — 1º DAM, Prometeo by thePower (módulo Entornos de Desarrollo).

## Licencia

Distribuido bajo licencia **MIT**. Consulta el archivo [LICENSE](LICENSE).
