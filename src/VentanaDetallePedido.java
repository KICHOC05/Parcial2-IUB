/**
 *
 * @author Nazir
 */
public class VentanaDetallePedido extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaDetallePedido.class.getName());

    public VentanaDetallePedido() {
        initComponents();
        configurar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        txt_menu = new javax.swing.JLabel();
        txt_cantidad = new javax.swing.JLabel();
        input_cantidad = new javax.swing.JTextField();
        btn_buscar = new javax.swing.JButton();
        btn_ordenarAscendente = new javax.swing.JButton();
        btn_actualizar = new javax.swing.JButton();
        btn_eliminar = new javax.swing.JButton();
        btn_mostrar = new javax.swing.JButton();
        btn_adicionar = new javax.swing.JButton();
        btn_copiar = new javax.swing.JButton();
        btn_ordenarDescendente = new javax.swing.JButton();
        btn_importar = new javax.swing.JButton();
        btn_exportar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        Fondo.setBackground(new java.awt.Color(255, 255, 255));

        txt_menu.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        txt_menu.setText("Menú DetallePedido");

        txt_cantidad.setBackground(new java.awt.Color(0, 0, 0));
        txt_cantidad.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_cantidad.setText("Ingresa la cantidad del detalle de pedido:");

        btn_buscar.setBackground(new java.awt.Color(204, 204, 204));
        btn_buscar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_buscar.setText("  Buscar  ");

        btn_ordenarAscendente.setBackground(new java.awt.Color(204, 204, 204));
        btn_ordenarAscendente.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_ordenarAscendente.setText("Ordenar (A)↓");

        btn_actualizar.setBackground(new java.awt.Color(204, 204, 204));
        btn_actualizar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_actualizar.setText("Actualizar");

        btn_eliminar.setBackground(new java.awt.Color(204, 204, 204));
        btn_eliminar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_eliminar.setText("Eliminar");

        btn_mostrar.setBackground(new java.awt.Color(204, 204, 204));
        btn_mostrar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_mostrar.setText("Mostrar");

        btn_adicionar.setBackground(new java.awt.Color(204, 204, 204));
        btn_adicionar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_adicionar.setText("Adicionar");

        btn_copiar.setBackground(new java.awt.Color(204, 204, 204));
        btn_copiar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_copiar.setText("Copiar");

        btn_ordenarDescendente.setBackground(new java.awt.Color(204, 204, 204));
        btn_ordenarDescendente.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_ordenarDescendente.setText("Ordenar (D)↑");

        btn_importar.setBackground(new java.awt.Color(204, 204, 204));
        btn_importar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_importar.setText("Importar ");

        btn_exportar.setBackground(new java.awt.Color(204, 204, 204));
        btn_exportar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        btn_exportar.setText(" Exportar");

        javax.swing.GroupLayout FondoLayout = new javax.swing.GroupLayout(Fondo);
        Fondo.setLayout(FondoLayout);
        FondoLayout.setHorizontalGroup(
            FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoLayout.createSequentialGroup()
                .addGap(175, 175, 175)
                .addComponent(txt_menu)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(FondoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FondoLayout.createSequentialGroup()
                        .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txt_cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_cantidad, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(FondoLayout.createSequentialGroup()
                                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btn_ordenarAscendente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btn_adicionar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btn_mostrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btn_ordenarDescendente, javax.swing.GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE)
                                    .addComponent(btn_importar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btn_exportar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(FondoLayout.createSequentialGroup()
                                            .addComponent(btn_copiar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(btn_eliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(FondoLayout.createSequentialGroup()
                                            .addComponent(btn_buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(btn_actualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addContainerGap(39, Short.MAX_VALUE))))
        );
        FondoLayout.setVerticalGroup(
            FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_menu, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_adicionar)
                    .addComponent(btn_mostrar)
                    .addComponent(btn_buscar)
                    .addComponent(btn_actualizar))
                .addGap(28, 28, 28)
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_ordenarAscendente)
                    .addComponent(btn_ordenarDescendente)
                    .addComponent(btn_copiar)
                    .addComponent(btn_eliminar))
                .addGap(28, 28, 28)
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_exportar)
                    .addComponent(btn_importar))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Fondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private javax.swing.JComboBox<Pedido> pedidoCombo;
    private javax.swing.JComboBox<Zapato> zapatoCombo;

    private void configurar() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        pedidoCombo = Utilidades.combo(this, Fondo, "Pedido:", Almacen.pedidos,
                p -> p.getNumeroPedido() + " - " + p.getCliente().getNombre());
        zapatoCombo = Utilidades.combo(this, Fondo, "Zapato:", Almacen.zapatos,
                z -> z.getReferencia() + " - " + z.getNombreModelo());
        Utilidades.refrescarAlActivar(this, () -> {
            Utilidades.recargarCombo(pedidoCombo, Almacen.pedidos);
            Utilidades.recargarCombo(zapatoCombo, Almacen.zapatos);
        });
        Utilidades.conectar(new javax.swing.JButton[]{btn_adicionar, btn_mostrar, btn_buscar,
            btn_actualizar, btn_eliminar, btn_ordenarAscendente, btn_ordenarDescendente,
            btn_copiar, btn_importar, btn_exportar},
            new Runnable[]{this::adicionar, this::mostrar, this::buscar, this::actualizar,
                this::eliminar, this::ordenarAscendente, this::ordenarDescendente,
                this::copiar, this::importar, this::exportar});
        setLocationRelativeTo(null);
    }

    private boolean datosObligatorios() {
        if (!Utilidades.validar(this, new javax.swing.JTextField[]{input_cantidad},
                new String[]{"cantidad"})) {
            return false;
        }
        Integer cantidad = Utilidades.entero(this, input_cantidad, "Cantidad");
        if (cantidad == null || cantidad <= 0) {
            Utilidades.error(this, "La cantidad debe ser mayor que cero.");
            return false;
        }
        if (pedidoCombo.getSelectedItem() == null || zapatoCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe registrar y seleccionar un pedido y un zapato.");
            return false;
        }
        return true;
    }

    private DetallePedido buscarEnPedido(Pedido pedido, String referencia) {
        for (DetallePedido detalle : pedido.getDetalles()) {
            if (detalle.getZapato().getReferencia().equalsIgnoreCase(referencia.trim())) {
                return detalle;
            }
        }
        return null;
    }

    private void adicionar() {
        if (!datosObligatorios()) {
            return;
        }
        Pedido pedido = (Pedido) pedidoCombo.getSelectedItem();
        Zapato zapato = (Zapato) zapatoCombo.getSelectedItem();
        if (buscarEnPedido(pedido, zapato.getReferencia()) != null) {
            Utilidades.error(this, "Ese zapato ya está en el pedido; use Actualizar.");
            return;
        }
        int cantidad = Utilidades.entero(this, input_cantidad, "Cantidad");
        DetallePedido detalle = new DetallePedido(zapato, cantidad);
        pedido.agregarDetalle(detalle);
        Almacen.detallesPedido.add(detalle);
        pedido.setValorEstimado(pedido.getValorEstimado() + zapato.getPrecioUnitario() * cantidad);
        Utilidades.info(this, "Detalle agregado al pedido " + pedido.getNumeroPedido() + ".");
        input_cantidad.setText("");
    }

    private void mostrar() {
        Utilidades.mostrar(this, "Detalles de pedidos", Almacen.detallesPedido);
    }

    private void buscar() {
        String criterio = Utilidades.pedirTexto(this, "Ingrese el modelo del zapato:");
        if (criterio == null) {
            return;
        }
        Utilidades.mostrar(this, "Resultados de búsqueda", Utilidades.filtrar(Almacen.detallesPedido,
                d -> d.getZapato().getNombreModelo() + " " + d.getZapato().getReferencia(), criterio));
    }

    private void actualizar() {
        if (pedidoCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe seleccionar un pedido.");
            return;
        }
        String referencia = Utilidades.pedirTexto(this, "Referencia del zapato en el pedido:");
        if (referencia == null) {
            return;
        }
        Pedido pedido = (Pedido) pedidoCombo.getSelectedItem();
        DetallePedido detalle = buscarEnPedido(pedido, referencia);
        if (detalle == null) {
            Utilidades.error(this, "Ese zapato no está en el pedido seleccionado.");
            return;
        }
        if (!Utilidades.validar(this, new javax.swing.JTextField[]{input_cantidad},
                new String[]{"cantidad"})) {
            return;
        }
        Integer cantidad = Utilidades.entero(this, input_cantidad, "Cantidad");
        if (cantidad == null || cantidad <= 0) {
            Utilidades.error(this, "La cantidad debe ser mayor que cero.");
            return;
        }
        double ajuste = (cantidad - detalle.getCantidad()) * detalle.getZapato().getPrecioUnitario();
        detalle.setCantidad(cantidad);
        pedido.setValorEstimado(pedido.getValorEstimado() + ajuste);
        Utilidades.info(this, "Cantidad actualizada correctamente.");
    }

    private void eliminar() {
        if (pedidoCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe seleccionar un pedido.");
            return;
        }
        String referencia = Utilidades.pedirTexto(this, "Referencia del zapato a quitar del pedido:");
        if (referencia == null) {
            return;
        }
        Pedido pedido = (Pedido) pedidoCombo.getSelectedItem();
        DetallePedido detalle = buscarEnPedido(pedido, referencia);
        if (detalle == null) {
            Utilidades.error(this, "Ese zapato no está en el pedido seleccionado.");
            return;
        }
        Utilidades.confirmarEliminacion(this, () -> {
            pedido.getDetalles().remove(detalle);
            Almacen.detallesPedido.remove(detalle);
            pedido.setValorEstimado(pedido.getValorEstimado()
                    - detalle.getZapato().getPrecioUnitario() * detalle.getCantidad());
        }, detalle.getZapato().getNombreModelo());
    }

    private void ordenarAscendente() {
        java.util.Comparator<DetallePedido> comparador =
                java.util.Comparator.comparing(d -> d.getZapato().getNombreModelo());
        Almacen.detallesPedido.sort(comparador);
        for (Pedido pedido : Almacen.pedidos) {
            pedido.getDetalles().sort(comparador);
        }
        mostrar();
    }

    private void ordenarDescendente() {
        java.util.Comparator<DetallePedido> comparador =
                java.util.Comparator.comparing((DetallePedido d) -> d.getZapato().getNombreModelo())
                        .reversed();
        Almacen.detallesPedido.sort(comparador);
        for (Pedido pedido : Almacen.pedidos) {
            pedido.getDetalles().sort(comparador);
        }
        mostrar();
    }

    private void copiar() {
        Utilidades.copiar(this, Almacen.detallesPedido);
    }

    private void importar() {
        Utilidades.importar(this, "Detalles de pedido", Almacen.detallesPedido, p -> {
            Pedido pedido = Almacen.buscar(Almacen.pedidos, x -> x.getNumeroPedido(),
                    p.length > 2 ? p[2] : "");
            Zapato zapato = Almacen.buscar(Almacen.zapatos, z -> z.getReferencia(),
                    p.length > 1 ? p[1] : "");
            if (pedido == null || zapato == null) {
                return null;
            }
            DetallePedido detalle = new DetallePedido(zapato, Integer.parseInt(p[0]));
            pedido.agregarDetalle(detalle);
            pedido.setValorEstimado(pedido.getValorEstimado()
                    + zapato.getPrecioUnitario() * detalle.getCantidad());
            return detalle;
        });
    }

    private void exportar() {
        Utilidades.exportar(this, "Detalles de pedido", Almacen.detallesPedido,
                d -> d.getCantidad() + "|" + d.getZapato().getReferencia() + "|"
                        + pedidoDe(d).getNumeroPedido());
    }

    private Pedido pedidoDe(DetallePedido detalle) {
        for (Pedido pedido : Almacen.pedidos) {
            if (pedido.getDetalles().contains(detalle)) {
                return pedido;
            }
        }
        return null;
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new VentanaDetallePedido().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Fondo;
    private javax.swing.JButton btn_actualizar;
    private javax.swing.JButton btn_adicionar;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_copiar;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_exportar;
    private javax.swing.JButton btn_importar;
    private javax.swing.JButton btn_mostrar;
    private javax.swing.JButton btn_ordenarAscendente;
    private javax.swing.JButton btn_ordenarDescendente;
    private javax.swing.JTextField input_cantidad;
    private javax.swing.JLabel txt_menu;
    private javax.swing.JLabel txt_cantidad;
    // End of variables declaration//GEN-END:variables
}
