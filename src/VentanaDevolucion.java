/**
 *
 * @author Nazir
 */
public class VentanaDevolucion extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaDevolucion.class.getName());

    public VentanaDevolucion() {
        initComponents();
        configurar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        txt_menu = new javax.swing.JLabel();
        txt_fecha = new javax.swing.JLabel();
        input_fecha = new javax.swing.JTextField();
        txt_motivo = new javax.swing.JLabel();
        input_motivo = new javax.swing.JTextField();
        txt_cantidadDevuelta = new javax.swing.JLabel();
        input_cantidadDevuelta = new javax.swing.JTextField();
        txt_estado = new javax.swing.JLabel();
        input_estado = new javax.swing.JTextField();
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
        txt_menu.setText("Menú Devolucion");

        txt_fecha.setBackground(new java.awt.Color(0, 0, 0));
        txt_fecha.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_fecha.setText("Ingresa la fecha de la devolución:");

        txt_motivo.setBackground(new java.awt.Color(0, 0, 0));
        txt_motivo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_motivo.setText("Ingresa el motivo de la devolución:");

        txt_cantidadDevuelta.setBackground(new java.awt.Color(0, 0, 0));
        txt_cantidadDevuelta.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_cantidadDevuelta.setText("Ingresa la cantidad devuelta:");

        txt_estado.setBackground(new java.awt.Color(0, 0, 0));
        txt_estado.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_estado.setText("Ingresa el estado de la devolución:");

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
                            .addComponent(txt_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_fecha, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_motivo, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_motivo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_cantidadDevuelta, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_cantidadDevuelta, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_estado, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_estado, javax.swing.GroupLayout.Alignment.LEADING)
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
                .addComponent(txt_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_motivo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_motivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_cantidadDevuelta, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_cantidadDevuelta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_estado, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_estado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JComboBox<Factura> facturaCombo;

    private void configurar() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        pedidoCombo = Utilidades.combo(this, Fondo, "Pedido:", Almacen.pedidos,
                p -> p.getNumeroPedido() + " - " + p.getCliente().getNombre());
        facturaCombo = Utilidades.combo(this, Fondo, "Factura:", Almacen.facturas,
                f -> f.getNumeroFactura() + " - " + f.getMetodoPago());
        Utilidades.refrescarAlActivar(this, () -> {
            Utilidades.recargarCombo(pedidoCombo, Almacen.pedidos);
            Utilidades.recargarCombo(facturaCombo, Almacen.facturas);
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
        if (!Utilidades.validar(this,
                new javax.swing.JTextField[]{input_fecha, input_motivo,
                    input_cantidadDevuelta, input_estado},
                new String[]{"fecha", "motivo", "cantidad devuelta", "estado"})) {
            return false;
        }
        if (Utilidades.entero(this, input_cantidadDevuelta, "Cantidad devuelta") == null) {
            return false;
        }
        if (pedidoCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe registrar y seleccionar un pedido.");
            return false;
        }
        return true;
    }

    private void limpiar() {
        input_fecha.setText("");
        input_motivo.setText("");
        input_cantidadDevuelta.setText("");
        input_estado.setText("");
    }

    private void adicionar() {
        if (!datosObligatorios()) {
            return;
        }
        Devolucion devolucion = new Devolucion(Almacen.siguienteIdDevolucion(),
                Utilidades.texto(input_fecha), Utilidades.texto(input_motivo),
                Utilidades.entero(this, input_cantidadDevuelta, "Cantidad devuelta"),
                Utilidades.texto(input_estado), (Pedido) pedidoCombo.getSelectedItem(),
                (Factura) facturaCombo.getSelectedItem());
        Almacen.devoluciones.add(devolucion);
        Utilidades.info(this, "Devolución registrada con id " + devolucion.getIdDevolucion() + ".");
        limpiar();
    }

    private void mostrar() {
        Utilidades.mostrar(this, "Devoluciones", Almacen.devoluciones);
    }

    private void buscar() {
        String criterio = Utilidades.pedirTexto(this, "Ingrese id, motivo o estado:");
        if (criterio == null) {
            return;
        }
        Utilidades.mostrar(this, "Resultados de búsqueda", Utilidades.filtrar(Almacen.devoluciones,
                d -> d.getIdDevolucion() + " " + d.getMotivo() + " " + d.getEstado(), criterio));
    }

    private void actualizar() {
        String id = Utilidades.pedirTexto(this, "Id de la devolución a actualizar:");
        if (id == null) {
            return;
        }
        Devolucion devolucion = Almacen.buscar(Almacen.devoluciones, d -> d.getIdDevolucion(), id);
        if (devolucion == null) {
            Utilidades.error(this, "Devolución no encontrada.");
            return;
        }
        if (!datosObligatorios()) {
            return;
        }
        devolucion.setFecha(Utilidades.texto(input_fecha));
        devolucion.setMotivo(Utilidades.texto(input_motivo));
        devolucion.setCantidadDevuelta(Utilidades.entero(this, input_cantidadDevuelta,
                "Cantidad devuelta"));
        devolucion.setEstado(Utilidades.texto(input_estado));
        devolucion.setPedido((Pedido) pedidoCombo.getSelectedItem());
        devolucion.setFactura((Factura) facturaCombo.getSelectedItem());
        Utilidades.info(this, "Devolución actualizada correctamente.");
    }

    private void eliminar() {
        String id = Utilidades.pedirTexto(this, "Id de la devolución a eliminar:");
        if (id == null) {
            return;
        }
        Devolucion devolucion = Almacen.buscar(Almacen.devoluciones, d -> d.getIdDevolucion(), id);
        if (devolucion == null) {
            Utilidades.error(this, "Devolución no encontrada.");
            return;
        }
        Utilidades.confirmarEliminacion(this, () -> Almacen.devoluciones.remove(devolucion),
                devolucion.getIdDevolucion());
    }

    private void ordenarAscendente() {
        Almacen.ordenar(Almacen.devoluciones,
                java.util.Comparator.comparing(Devolucion::getFecha), true);
        mostrar();
    }

    private void ordenarDescendente() {
        Almacen.ordenar(Almacen.devoluciones,
                java.util.Comparator.comparing(Devolucion::getFecha), false);
        mostrar();
    }

    private void copiar() {
        Utilidades.copiar(this, Almacen.devoluciones);
    }

    private void importar() {
        Utilidades.importar(this, "Devoluciones", Almacen.devoluciones, p -> {
            Pedido pedido = Almacen.buscar(Almacen.pedidos, x -> x.getNumeroPedido(),
                    p.length > 5 ? p[5] : "");
            if (pedido == null) {
                return null;
            }
            Factura factura = Almacen.buscar(Almacen.facturas, f -> f.getNumeroFactura(),
                    p.length > 6 ? p[6] : "");
            return new Devolucion(p[0], p[1], p[2], Integer.parseInt(p[3]), p[4], pedido, factura);
        });
    }

    private void exportar() {
        Utilidades.exportar(this, "Devoluciones", Almacen.devoluciones,
                d -> d.getIdDevolucion() + "|" + d.getFecha() + "|" + d.getMotivo() + "|"
                        + d.getCantidadDevuelta() + "|" + d.getEstado() + "|"
                        + d.getPedido().getNumeroPedido() + "|"
                        + (d.getFactura() == null ? "" : d.getFactura().getNumeroFactura()));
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

        java.awt.EventQueue.invokeLater(() -> new VentanaDevolucion().setVisible(true));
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
    private javax.swing.JTextField input_cantidadDevuelta;
    private javax.swing.JTextField input_estado;
    private javax.swing.JTextField input_fecha;
    private javax.swing.JTextField input_motivo;
    private javax.swing.JLabel txt_menu;
    private javax.swing.JLabel txt_cantidadDevuelta;
    private javax.swing.JLabel txt_estado;
    private javax.swing.JLabel txt_fecha;
    private javax.swing.JLabel txt_motivo;
    // End of variables declaration//GEN-END:variables
}
