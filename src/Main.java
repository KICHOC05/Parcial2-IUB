public class Main {

    public static void main(String[] args) {

        // Cliente (direccion, telefono y correo son opcionales)
        Cliente cliente = new Cliente("Ana", "Perez", "Cedula de ciudadania", "1234567890", "", "", "");

        // Cargo y trabajador
        Cargo cargo = new Cargo(1, "Cortador", "Corta el cuero segun el molde");
        Trabajador trabajador = new Trabajador("Luis", "Gomez", "Cedula de ciudadania", "987654321",
                "Calle 10 # 5-20", "3001234567", "luis@correo.com", "Masculino", "Tecnico", cargo, "Manana");

        // Proveedor, bodega y materia prima
        Proveedor proveedor = new Proveedor("900123456-1", "Cueros del Caribe", "6053000000", "ventas@cueros.com", "Zona Industrial");
        Bodega bodega = new Bodega("B-01", "Bodega Principal", "Planta 1");
        MateriaPrima cuero = new MateriaPrima("MP-001", "Cuero", "metros", 150, proveedor, bodega);

        // Zapato con su materia prima
        Zapato zapato = new Zapato("ZP-100", "Mocasin Clasico", 40, "Negro", 180000);
        zapato.agregarMateriaPrima(cuero);

        // Pedido con un detalle
        Pedido pedido = new Pedido("PED-001", "2026-11-19", 360000, "Pendiente", cliente);
        pedido.agregarDetalle(new DetallePedido(zapato, 2));

        // Factura, devolucion y orden de produccion
        Factura factura = new Factura("FAC-001", "2026-11-19", 360000, 68400, 428400, "Transferencia", pedido);
        Devolucion devolucion = new Devolucion("DEV-001", "2026-11-25", "Defecto en la costura", 1, "Solicitada", pedido, factura);
        OrdenProduccion orden = new OrdenProduccion("OP-001", "2026-11-20", "2026-12-01", 2, "Programada", zapato, trabajador);

        System.out.println(cliente);
        System.out.println(trabajador);
        System.out.println(proveedor);
        System.out.println(bodega);
        System.out.println(cuero);
        System.out.println(zapato);
        System.out.println(pedido);
        System.out.println(factura);
        System.out.println(devolucion);
        System.out.println(orden);
    }
}
