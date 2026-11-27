/**
 *
 * @author Nazir
 */
public class VentanaMateriaPrima extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaMateriaPrima.class.getName());

    public VentanaMateriaPrima() {
        initComponents();
        configurar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        txt_menu = new javax.swing.JLabel();
        txt_codigo = new javax.swing.JLabel();
        input_codigo = new javax.swing.JTextField();
        txt_nombre = new javax.swing.JLabel();
        input_nombre = new javax.swing.JTextField();
        txt_unidadMedida = new javax.swing.JLabel();
        input_unidadMedida = new javax.swing.JTextField();
        txt_stock = new javax.swing.JLabel();
        input_stock = new javax.swing.JTextField();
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
        txt_menu.setText("Menú MateriaPrima");

        txt_codigo.setBackground(new java.awt.Color(0, 0, 0));
        txt_codigo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_codigo.setText("Ingresa el código de la materia prima:");

        txt_nombre.setBackground(new java.awt.Color(0, 0, 0));
        txt_nombre.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_nombre.setText("Ingresa el nombre de la materia prima:");

        txt_unidadMedida.setBackground(new java.awt.Color(0, 0, 0));
        txt_unidadMedida.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_unidadMedida.setText("Ingresa la unidad de medida de la materia prima:");

        txt_stock.setBackground(new java.awt.Color(0, 0, 0));
        txt_stock.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_stock.setText("Ingresa el stock de la materia prima:");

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
                            .addComponent(txt_codigo, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_codigo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_nombre, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_unidadMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_unidadMedida, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_stock, javax.swing.GroupLayout.Alignment.LEADING)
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
                .addComponent(txt_codigo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_codigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_unidadMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_unidadMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_stock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private javax.swing.JComboBox<Proveedor> proveedorCombo;
    private javax.swing.JComboBox<Bodega> bodegaCombo;

    private void configurar() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        proveedorCombo = Utilidades.combo(this, Fondo, "Proveedor:", Almacen.proveedores,
                p -> p.getRazonSocial());
        bodegaCombo = Utilidades.combo(this, Fondo, "Bodega:", Almacen.bodegas, b -> b.getNombre());
        Utilidades.refrescarAlActivar(this, () -> {
            Utilidades.recargarCombo(proveedorCombo, Almacen.proveedores);
            Utilidades.recargarCombo(bodegaCombo, Almacen.bodegas);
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
                new javax.swing.JTextField[]{input_codigo, input_nombre, input_unidadMedida, input_stock},
                new String[]{"código", "nombre", "unidad de medida", "stock"})) {
            return false;
        }
        if (Utilidades.decimal(this, input_stock, "Stock") == null) {
            return false;
        }
        if (proveedorCombo.getSelectedItem() == null || bodegaCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe registrar y seleccionar proveedor y bodega.");
            return false;
        }
        return true;
    }

    private MateriaPrima leerMateriaPrima() {
        return new MateriaPrima(Utilidades.texto(input_codigo), Utilidades.texto(input_nombre),
                Utilidades.texto(input_unidadMedida), Utilidades.decimal(this, input_stock, "Stock"),
                (Proveedor) proveedorCombo.getSelectedItem(), (Bodega) bodegaCombo.getSelectedItem());
    }

    private void limpiar() {
        input_codigo.setText("");
        input_nombre.setText("");
        input_unidadMedida.setText("");
        input_stock.setText("");
    }

    private void adicionar() {
        if (!datosObligatorios()) {
            return;
        }
        MateriaPrima materia = leerMateriaPrima();
        if (Almacen.buscar(Almacen.materiasPrimas, m -> m.getCodigo(), materia.getCodigo()) != null) {
            Utilidades.error(this, "Ya existe una materia prima con ese código.");
            return;
        }
        Almacen.materiasPrimas.add(materia);
        Utilidades.info(this, "Materia prima registrada correctamente.");
        limpiar();
    }

    private void mostrar() {
        Utilidades.mostrar(this, "Materias primas", Almacen.materiasPrimas);
    }

    private void buscar() {
        String criterio = Utilidades.pedirTexto(this, "Ingrese código o nombre de la materia prima:");
        if (criterio == null) {
            return;
        }
        Utilidades.mostrar(this, "Resultados de búsqueda", Utilidades.filtrar(Almacen.materiasPrimas,
                m -> m.getCodigo() + " " + m.getNombre() + " " + m.getUnidadMedida(), criterio));
    }

    private void actualizar() {
        String codigo = Utilidades.pedirTexto(this, "Código de la materia prima a actualizar:");
        if (codigo == null) {
            return;
        }
        MateriaPrima materia = Almacen.buscar(Almacen.materiasPrimas, m -> m.getCodigo(), codigo);
        if (materia == null) {
            Utilidades.error(this, "Materia prima no encontrada.");
            return;
        }
        if (!datosObligatorios()) {
            return;
        }
        MateriaPrima dato = leerMateriaPrima();
        materia.setCodigo(dato.getCodigo());
        materia.setNombre(dato.getNombre());
        materia.setUnidadMedida(dato.getUnidadMedida());
        materia.setStock(dato.getStock());
        materia.setProveedor(dato.getProveedor());
        materia.setBodega(dato.getBodega());
        Utilidades.info(this, "Materia prima actualizada correctamente.");
    }

    private void eliminar() {
        String codigo = Utilidades.pedirTexto(this, "Código de la materia prima a eliminar:");
        if (codigo == null) {
            return;
        }
        MateriaPrima materia = Almacen.buscar(Almacen.materiasPrimas, m -> m.getCodigo(), codigo);
        if (materia == null) {
            Utilidades.error(this, "Materia prima no encontrada.");
            return;
        }
        Utilidades.confirmarEliminacion(this, () -> Almacen.materiasPrimas.remove(materia),
                materia.getNombre());
    }

    private void ordenarAscendente() {
        Almacen.ordenar(Almacen.materiasPrimas,
                java.util.Comparator.comparing(MateriaPrima::getNombre), true);
        mostrar();
    }

    private void ordenarDescendente() {
        Almacen.ordenar(Almacen.materiasPrimas,
                java.util.Comparator.comparing(MateriaPrima::getNombre), false);
        mostrar();
    }

    private void copiar() {
        Utilidades.copiar(this, Almacen.materiasPrimas);
    }

    private void importar() {
        Utilidades.importar(this, "Materias primas", Almacen.materiasPrimas, p -> {
            Proveedor proveedor = Almacen.buscar(Almacen.proveedores, v -> v.getNit(),
                    p.length > 4 ? p[4] : "");
            Bodega bodega = Almacen.buscar(Almacen.bodegas, b -> b.getCodigo(),
                    p.length > 5 ? p[5] : "");
            if (proveedor == null || bodega == null) {
                return null;
            }
            return new MateriaPrima(p[0], p[1], p[2], Double.parseDouble(p[3]), proveedor, bodega);
        });
    }

    private void exportar() {
        Utilidades.exportar(this, "Materias primas", Almacen.materiasPrimas,
                m -> m.getCodigo() + "|" + m.getNombre() + "|" + m.getUnidadMedida() + "|"
                        + m.getStock() + "|" + m.getProveedor().getNit() + "|"
                        + m.getBodega().getCodigo());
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

        java.awt.EventQueue.invokeLater(() -> new VentanaMateriaPrima().setVisible(true));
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
    private javax.swing.JTextField input_codigo;
    private javax.swing.JTextField input_nombre;
    private javax.swing.JTextField input_stock;
    private javax.swing.JTextField input_unidadMedida;
    private javax.swing.JLabel txt_menu;
    private javax.swing.JLabel txt_codigo;
    private javax.swing.JLabel txt_nombre;
    private javax.swing.JLabel txt_stock;
    private javax.swing.JLabel txt_unidadMedida;
    // End of variables declaration//GEN-END:variables
}
