/**
 *
 * @author Nazir
 */
public class VentanaZapato extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaZapato.class.getName());

    public VentanaZapato() {
        initComponents();
        configurar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        txt_menu = new javax.swing.JLabel();
        txt_referencia = new javax.swing.JLabel();
        input_referencia = new javax.swing.JTextField();
        txt_nombreModelo = new javax.swing.JLabel();
        input_nombreModelo = new javax.swing.JTextField();
        txt_talla = new javax.swing.JLabel();
        input_talla = new javax.swing.JTextField();
        txt_color = new javax.swing.JLabel();
        input_color = new javax.swing.JTextField();
        txt_precioUnitario = new javax.swing.JLabel();
        input_precioUnitario = new javax.swing.JTextField();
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
        txt_menu.setText("Menú Zapato");

        txt_referencia.setBackground(new java.awt.Color(0, 0, 0));
        txt_referencia.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_referencia.setText("Ingresa la referencia del zapato:");

        txt_nombreModelo.setBackground(new java.awt.Color(0, 0, 0));
        txt_nombreModelo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_nombreModelo.setText("Ingresa el nombre del modelo del zapato:");

        txt_talla.setBackground(new java.awt.Color(0, 0, 0));
        txt_talla.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_talla.setText("Ingresa la talla del zapato:");

        txt_color.setBackground(new java.awt.Color(0, 0, 0));
        txt_color.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_color.setText("Ingresa el color del zapato:");

        txt_precioUnitario.setBackground(new java.awt.Color(0, 0, 0));
        txt_precioUnitario.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_precioUnitario.setText("Ingresa el precio unitario del zapato:");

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
                            .addComponent(txt_referencia, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_referencia, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_nombreModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_nombreModelo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_talla, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_talla, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_color, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_color, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_precioUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_precioUnitario, javax.swing.GroupLayout.Alignment.LEADING)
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
                .addComponent(txt_referencia, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_referencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_nombreModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_nombreModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_talla, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_talla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_color, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_color, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_precioUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_precioUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private javax.swing.JComboBox<MateriaPrima> materiaCombo;
    private final java.util.ArrayList<MateriaPrima> materiasSeleccionadas =
            new java.util.ArrayList<MateriaPrima>();

    private void configurar() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        materiaCombo = Utilidades.combo(this, Fondo, "Materia prima:", Almacen.materiasPrimas,
                m -> m.getNombre());
        Utilidades.boton(this, "Agregar materia", () -> {
            MateriaPrima materia = (MateriaPrima) materiaCombo.getSelectedItem();
            if (materia == null) {
                Utilidades.error(this, "Debe registrar y seleccionar una materia prima.");
                return;
            }
            if (!materiasSeleccionadas.contains(materia)) {
                materiasSeleccionadas.add(materia);
            }
            Utilidades.info(this, "Materias asignadas: " + materiasSeleccionadas.size());
        });
        Utilidades.refrescarAlActivar(this,
                () -> Utilidades.recargarCombo(materiaCombo, Almacen.materiasPrimas));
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
                new javax.swing.JTextField[]{input_referencia, input_nombreModelo, input_talla,
                    input_color, input_precioUnitario},
                new String[]{"referencia", "nombre del modelo", "talla", "color", "precio unitario"})) {
            return false;
        }
        if (Utilidades.entero(this, input_talla, "Talla") == null
                || Utilidades.decimal(this, input_precioUnitario, "Precio unitario") == null) {
            return false;
        }
        return true;
    }

    private Zapato leerZapato() {
        Zapato zapato = new Zapato(Utilidades.texto(input_referencia),
                Utilidades.texto(input_nombreModelo), Utilidades.entero(this, input_talla, "Talla"),
                Utilidades.texto(input_color),
                Utilidades.decimal(this, input_precioUnitario, "Precio unitario"));
        for (MateriaPrima materia : materiasSeleccionadas) {
            zapato.agregarMateriaPrima(materia);
        }
        return zapato;
    }

    private void limpiar() {
        input_referencia.setText("");
        input_nombreModelo.setText("");
        input_talla.setText("");
        input_color.setText("");
        input_precioUnitario.setText("");
        materiasSeleccionadas.clear();
    }

    private void adicionar() {
        if (!datosObligatorios()) {
            return;
        }
        Zapato zapato = leerZapato();
        if (Almacen.buscar(Almacen.zapatos, z -> z.getReferencia(), zapato.getReferencia()) != null) {
            Utilidades.error(this, "Ya existe un zapato con esa referencia.");
            return;
        }
        Almacen.zapatos.add(zapato);
        Utilidades.info(this, "Zapato registrado correctamente.");
        limpiar();
    }

    private void mostrar() {
        Utilidades.mostrar(this, "Zapatos", Almacen.zapatos);
    }

    private void buscar() {
        String criterio = Utilidades.pedirTexto(this, "Ingrese referencia, modelo o color:");
        if (criterio == null) {
            return;
        }
        Utilidades.mostrar(this, "Resultados de búsqueda", Utilidades.filtrar(Almacen.zapatos,
                z -> z.getReferencia() + " " + z.getNombreModelo() + " " + z.getColor(), criterio));
    }

    private void actualizar() {
        String referencia = Utilidades.pedirTexto(this, "Referencia del zapato a actualizar:");
        if (referencia == null) {
            return;
        }
        Zapato zapato = Almacen.buscar(Almacen.zapatos, z -> z.getReferencia(), referencia);
        if (zapato == null) {
            Utilidades.error(this, "Zapato no encontrado.");
            return;
        }
        if (!datosObligatorios()) {
            return;
        }
        Zapato dato = leerZapato();
        zapato.setReferencia(dato.getReferencia());
        zapato.setNombreModelo(dato.getNombreModelo());
        zapato.setTalla(dato.getTalla());
        zapato.setColor(dato.getColor());
        zapato.setPrecioUnitario(dato.getPrecioUnitario());
        zapato.setMateriasPrimas(dato.getMateriasPrimas());
        Utilidades.info(this, "Zapato actualizado correctamente.");
    }

    private void eliminar() {
        String referencia = Utilidades.pedirTexto(this, "Referencia del zapato a eliminar:");
        if (referencia == null) {
            return;
        }
        Zapato zapato = Almacen.buscar(Almacen.zapatos, z -> z.getReferencia(), referencia);
        if (zapato == null) {
            Utilidades.error(this, "Zapato no encontrado.");
            return;
        }
        Utilidades.confirmarEliminacion(this, () -> Almacen.zapatos.remove(zapato),
                zapato.getNombreModelo());
    }

    private void ordenarAscendente() {
        Almacen.ordenar(Almacen.zapatos, java.util.Comparator.comparing(Zapato::getNombreModelo), true);
        mostrar();
    }

    private void ordenarDescendente() {
        Almacen.ordenar(Almacen.zapatos, java.util.Comparator.comparing(Zapato::getNombreModelo), false);
        mostrar();
    }

    private void copiar() {
        Utilidades.copiar(this, Almacen.zapatos);
    }

    private void importar() {
        Utilidades.importar(this, "Zapatos", Almacen.zapatos, p -> {
            Zapato zapato = new Zapato(p[0], p[1], Integer.parseInt(p[2]), p[3],
                    Double.parseDouble(p[4]));
            for (MateriaPrima materia : Almacen.materiasPrimas) {
                zapato.agregarMateriaPrima(materia);
            }
            return zapato;
        });
    }

    private void exportar() {
        Utilidades.exportar(this, "Zapatos", Almacen.zapatos,
                z -> z.getReferencia() + "|" + z.getNombreModelo() + "|" + z.getTalla() + "|"
                        + z.getColor() + "|" + z.getPrecioUnitario());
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

        java.awt.EventQueue.invokeLater(() -> new VentanaZapato().setVisible(true));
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
    private javax.swing.JTextField input_color;
    private javax.swing.JTextField input_nombreModelo;
    private javax.swing.JTextField input_precioUnitario;
    private javax.swing.JTextField input_referencia;
    private javax.swing.JTextField input_talla;
    private javax.swing.JLabel txt_menu;
    private javax.swing.JLabel txt_color;
    private javax.swing.JLabel txt_nombreModelo;
    private javax.swing.JLabel txt_precioUnitario;
    private javax.swing.JLabel txt_referencia;
    private javax.swing.JLabel txt_talla;
    // End of variables declaration//GEN-END:variables
}
