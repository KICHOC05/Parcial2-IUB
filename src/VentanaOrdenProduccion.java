/**
 *
 * @author Nazir
 */
public class VentanaOrdenProduccion extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaOrdenProduccion.class.getName());

    public VentanaOrdenProduccion() {
        initComponents();
        configurar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        txt_menu = new javax.swing.JLabel();
        txt_numeroOrden = new javax.swing.JLabel();
        input_numeroOrden = new javax.swing.JTextField();
        txt_fechaInicio = new javax.swing.JLabel();
        input_fechaInicio = new javax.swing.JTextField();
        txt_fechaEstimadaEntrega = new javax.swing.JLabel();
        input_fechaEstimadaEntrega = new javax.swing.JTextField();
        txt_cantidadFabricar = new javax.swing.JLabel();
        input_cantidadFabricar = new javax.swing.JTextField();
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
        txt_menu.setText("Menú OrdenProduccion");

        txt_numeroOrden.setBackground(new java.awt.Color(0, 0, 0));
        txt_numeroOrden.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_numeroOrden.setText("Ingresa el número de orden de producción:");

        txt_fechaInicio.setBackground(new java.awt.Color(0, 0, 0));
        txt_fechaInicio.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_fechaInicio.setText("Ingresa la fecha de inicio de la orden:");

        txt_fechaEstimadaEntrega.setBackground(new java.awt.Color(0, 0, 0));
        txt_fechaEstimadaEntrega.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_fechaEstimadaEntrega.setText("Ingresa la fecha estimada de entrega:");

        txt_cantidadFabricar.setBackground(new java.awt.Color(0, 0, 0));
        txt_cantidadFabricar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_cantidadFabricar.setText("Ingresa la cantidad a fabricar:");

        txt_estado.setBackground(new java.awt.Color(0, 0, 0));
        txt_estado.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_estado.setText("Ingresa el estado de la orden:");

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
                            .addComponent(txt_numeroOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_numeroOrden, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_fechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_fechaInicio, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_fechaEstimadaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_fechaEstimadaEntrega, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_cantidadFabricar, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_cantidadFabricar, javax.swing.GroupLayout.Alignment.LEADING)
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
                .addComponent(txt_numeroOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_numeroOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_fechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_fechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_fechaEstimadaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_fechaEstimadaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_cantidadFabricar, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_cantidadFabricar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private javax.swing.JComboBox<Zapato> zapatoCombo;
    private javax.swing.JComboBox<Trabajador> trabajadorCombo;

    private void configurar() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        zapatoCombo = Utilidades.combo(this, Fondo, "Zapato:", Almacen.zapatos,
                z -> z.getReferencia() + " - " + z.getNombreModelo());
        trabajadorCombo = Utilidades.combo(this, Fondo, "Trabajador:", Almacen.trabajadores,
                t -> t.getNombre() + " " + t.getApellido());
        Utilidades.refrescarAlActivar(this, () -> {
            Utilidades.recargarCombo(zapatoCombo, Almacen.zapatos);
            Utilidades.recargarCombo(trabajadorCombo, Almacen.trabajadores);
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
                new javax.swing.JTextField[]{input_numeroOrden, input_fechaInicio,
                    input_fechaEstimadaEntrega, input_cantidadFabricar, input_estado},
                new String[]{"número de orden", "fecha de inicio", "fecha estimada de entrega",
                    "cantidad a fabricar", "estado"})) {
            return false;
        }
        if (Utilidades.entero(this, input_cantidadFabricar, "Cantidad a fabricar") == null) {
            return false;
        }
        if (zapatoCombo.getSelectedItem() == null || trabajadorCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe registrar y seleccionar zapato y trabajador.");
            return false;
        }
        return true;
    }

    private void limpiar() {
        input_numeroOrden.setText("");
        input_fechaInicio.setText("");
        input_fechaEstimadaEntrega.setText("");
        input_cantidadFabricar.setText("");
        input_estado.setText("");
    }

    private void adicionar() {
        if (!datosObligatorios()) {
            return;
        }
        OrdenProduccion orden = new OrdenProduccion(Utilidades.texto(input_numeroOrden),
                Utilidades.texto(input_fechaInicio), Utilidades.texto(input_fechaEstimadaEntrega),
                Utilidades.entero(this, input_cantidadFabricar, "Cantidad a fabricar"),
                Utilidades.texto(input_estado), (Zapato) zapatoCombo.getSelectedItem(),
                (Trabajador) trabajadorCombo.getSelectedItem());
        if (Almacen.buscar(Almacen.ordenesProduccion, o -> o.getNumeroOrden(),
                orden.getNumeroOrden()) != null) {
            Utilidades.error(this, "Ya existe una orden con ese número.");
            return;
        }
        Almacen.ordenesProduccion.add(orden);
        Utilidades.info(this, "Orden de producción registrada correctamente.");
        limpiar();
    }

    private void mostrar() {
        Utilidades.mostrar(this, "Órdenes de producción", Almacen.ordenesProduccion);
    }

    private void buscar() {
        String criterio = Utilidades.pedirTexto(this, "Ingrese número de orden, zapato o estado:");
        if (criterio == null) {
            return;
        }
        Utilidades.mostrar(this, "Resultados de búsqueda", Utilidades.filtrar(Almacen.ordenesProduccion,
                o -> o.getNumeroOrden() + " " + o.getZapato().getNombreModelo() + " "
                        + o.getEstado(), criterio));
    }

    private void actualizar() {
        String numero = Utilidades.pedirTexto(this, "Número de la orden a actualizar:");
        if (numero == null) {
            return;
        }
        OrdenProduccion orden = Almacen.buscar(Almacen.ordenesProduccion,
                o -> o.getNumeroOrden(), numero);
        if (orden == null) {
            Utilidades.error(this, "Orden no encontrada.");
            return;
        }
        if (!datosObligatorios()) {
            return;
        }
        orden.setNumeroOrden(Utilidades.texto(input_numeroOrden));
        orden.setFechaInicio(Utilidades.texto(input_fechaInicio));
        orden.setFechaEstimadaEntrega(Utilidades.texto(input_fechaEstimadaEntrega));
        orden.setCantidadFabricar(Utilidades.entero(this, input_cantidadFabricar,
                "Cantidad a fabricar"));
        orden.setEstado(Utilidades.texto(input_estado));
        orden.setZapato((Zapato) zapatoCombo.getSelectedItem());
        orden.setTrabajador((Trabajador) trabajadorCombo.getSelectedItem());
        Utilidades.info(this, "Orden actualizada correctamente.");
    }

    private void eliminar() {
        String numero = Utilidades.pedirTexto(this, "Número de la orden a eliminar:");
        if (numero == null) {
            return;
        }
        OrdenProduccion orden = Almacen.buscar(Almacen.ordenesProduccion,
                o -> o.getNumeroOrden(), numero);
        if (orden == null) {
            Utilidades.error(this, "Orden no encontrada.");
            return;
        }
        Utilidades.confirmarEliminacion(this, () -> Almacen.ordenesProduccion.remove(orden),
                orden.getNumeroOrden());
    }

    private void ordenarAscendente() {
        Almacen.ordenar(Almacen.ordenesProduccion,
                java.util.Comparator.comparing(OrdenProduccion::getFechaInicio), true);
        mostrar();
    }

    private void ordenarDescendente() {
        Almacen.ordenar(Almacen.ordenesProduccion,
                java.util.Comparator.comparing(OrdenProduccion::getFechaInicio), false);
        mostrar();
    }

    private void copiar() {
        Utilidades.copiar(this, Almacen.ordenesProduccion);
    }

    private void importar() {
        Utilidades.importar(this, "Órdenes de producción", Almacen.ordenesProduccion, p -> {
            Zapato zapato = Almacen.buscar(Almacen.zapatos, z -> z.getReferencia(),
                    p.length > 5 ? p[5] : "");
            Trabajador trabajador = Almacen.buscar(Almacen.trabajadores,
                    t -> t.getNumeroDocumento(), p.length > 6 ? p[6] : "");
            if (zapato == null || trabajador == null) {
                return null;
            }
            return new OrdenProduccion(p[0], p[1], p[2], Integer.parseInt(p[3]), p[4],
                    zapato, trabajador);
        });
    }

    private void exportar() {
        Utilidades.exportar(this, "Órdenes de producción", Almacen.ordenesProduccion,
                o -> o.getNumeroOrden() + "|" + o.getFechaInicio() + "|"
                        + o.getFechaEstimadaEntrega() + "|" + o.getCantidadFabricar() + "|"
                        + o.getEstado() + "|" + o.getZapato().getReferencia() + "|"
                        + o.getTrabajador().getNumeroDocumento());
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

        java.awt.EventQueue.invokeLater(() -> new VentanaOrdenProduccion().setVisible(true));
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
    private javax.swing.JTextField input_cantidadFabricar;
    private javax.swing.JTextField input_estado;
    private javax.swing.JTextField input_fechaEstimadaEntrega;
    private javax.swing.JTextField input_fechaInicio;
    private javax.swing.JTextField input_numeroOrden;
    private javax.swing.JLabel txt_menu;
    private javax.swing.JLabel txt_cantidadFabricar;
    private javax.swing.JLabel txt_estado;
    private javax.swing.JLabel txt_fechaEstimadaEntrega;
    private javax.swing.JLabel txt_fechaInicio;
    private javax.swing.JLabel txt_numeroOrden;
    // End of variables declaration//GEN-END:variables
}
