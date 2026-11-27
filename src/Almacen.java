import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

/**
 * Almacen central de datos en memoria para el sistema IUB Software.
 * Todas las ventanas comparten estas listas mientras la aplicacion esta abierta.
 */
public final class Almacen {

    public static final ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    public static final ArrayList<Trabajador> trabajadores = new ArrayList<Trabajador>();
    public static final ArrayList<Cargo> cargos = new ArrayList<Cargo>();
    public static final ArrayList<Proveedor> proveedores = new ArrayList<Proveedor>();
    public static final ArrayList<Bodega> bodegas = new ArrayList<Bodega>();
    public static final ArrayList<MateriaPrima> materiasPrimas = new ArrayList<MateriaPrima>();
    public static final ArrayList<Zapato> zapatos = new ArrayList<Zapato>();
    public static final ArrayList<Pedido> pedidos = new ArrayList<Pedido>();
    public static final ArrayList<DetallePedido> detallesPedido = new ArrayList<DetallePedido>();
    public static final ArrayList<Factura> facturas = new ArrayList<Factura>();
    public static final ArrayList<Devolucion> devoluciones = new ArrayList<Devolucion>();
    public static final ArrayList<OrdenProduccion> ordenesProduccion = new ArrayList<OrdenProduccion>();

    static {
        sembrarDatos();
    }

    private Almacen() {
    }

    private static void sembrarDatos() {
        Cargo cortador = new Cargo(1, "Cortador", "Corta el cuero segun el molde");
        Cargo guarnecedor = new Cargo(2, "Guarnecedor", "Arma y cose el calzado");
        cargos.add(cortador);
        cargos.add(guarnecedor);

        Cliente cliente = new Cliente("Ana", "Perez", "Cedula de ciudadania", "1234567890", "", "", "");
        clientes.add(cliente);

        Trabajador trabajador = new Trabajador("Luis", "Gomez", "Cedula de ciudadania", "987654321",
                "Calle 10 # 5-20", "3001234567", "luis@correo.com", "Masculino", "Tecnico",
                cortador, "Manana");
        trabajadores.add(trabajador);

        Proveedor proveedor = new Proveedor("900123456-1", "Cueros del Caribe", "6053000000",
                "ventas@cueros.com", "Zona Industrial");
        proveedores.add(proveedor);

        Bodega bodega = new Bodega("B-01", "Bodega Principal", "Planta 1");
        bodegas.add(bodega);

        MateriaPrima cuero = new MateriaPrima("MP-001", "Cuero", "metros", 150, proveedor, bodega);
        materiasPrimas.add(cuero);

        Zapato zapato = new Zapato("ZP-100", "Mocasin Clasico", 40, "Negro", 180000);
        zapato.agregarMateriaPrima(cuero);
        zapatos.add(zapato);

        Pedido pedido = new Pedido("PED-001", "2026-11-19", 360000, "Pendiente", cliente);
        pedido.agregarDetalle(new DetallePedido(zapato, 2));
        pedidos.add(pedido);
        detallesPedido.addAll(pedido.getDetalles());

        Factura factura = new Factura("FAC-001", "2026-11-19", 360000, 68400, 428400,
                "Transferencia", pedido);
        facturas.add(factura);

        Devolucion devolucion = new Devolucion("DEV-001", "2026-11-25", "Defecto en la costura",
                1, "Solicitada", pedido, factura);
        devoluciones.add(devolucion);

        OrdenProduccion orden = new OrdenProduccion("OP-001", "2026-11-20", "2026-12-01", 2,
                "Programada", zapato, trabajador);
        ordenesProduccion.add(orden);
    }

    public static <T> T buscar(List<T> datos, Function<T, String> clave, String valor) {
        if (valor == null) {
            return null;
        }
        for (T item : datos) {
            if (clave.apply(item).equalsIgnoreCase(valor.trim())) {
                return item;
            }
        }
        return null;
    }

    public static <T> void ordenar(List<T> datos, Comparator<T> comparador, boolean ascendente) {
        if (!ascendente) {
            comparador = comparador.reversed();
        }
        datos.sort(comparador);
    }

    public static <T> String listar(List<T> datos) {
        if (datos.isEmpty()) {
            return "No hay registros.";
        }
        StringBuilder texto = new StringBuilder();
        int numero = 1;
        for (T item : datos) {
            texto.append(String.format("%02d. %s%n", numero++, item));
        }
        return texto.toString();
    }

    public static int siguienteIdCargo() {
        int mayor = 0;
        for (Cargo cargo : cargos) {
            if (cargo.getIdCargo() > mayor) {
                mayor = cargo.getIdCargo();
            }
        }
        return mayor + 1;
    }

    public static String siguienteIdDevolucion() {
        int mayor = 0;
        for (Devolucion devolucion : devoluciones) {
            try {
                int numero = Integer.parseInt(devolucion.getIdDevolucion().replaceAll("\\D", ""));
                if (numero > mayor) {
                    mayor = numero;
                }
            } catch (NumberFormatException ex) {
            }
        }
        return String.format("DEV-%03d", mayor + 1);
    }
}
