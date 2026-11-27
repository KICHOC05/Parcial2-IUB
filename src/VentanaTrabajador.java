/**
 *
 * @author Nazir
 */
public class VentanaTrabajador extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaTrabajador.class.getName());

    public VentanaTrabajador() {
        initComponents();
        configurar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        txt_menu = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JLabel();
        input_nombre = new javax.swing.JTextField();
        txt_apellido = new javax.swing.JLabel();
        input_apellido = new javax.swing.JTextField();
        txt_tipoDocumento = new javax.swing.JLabel();
        input_tipoDocumento = new javax.swing.JTextField();
        txt_numeroDocumento = new javax.swing.JLabel();
        input_numeroDocumento = new javax.swing.JTextField();
        txt_sexo = new javax.swing.JLabel();
        input_sexo = new javax.swing.JTextField();
        txt_nivelFormacion = new javax.swing.JLabel();
        input_nivelFormacion = new javax.swing.JTextField();
        txt_turno = new javax.swing.JLabel();
        input_turno = new javax.swing.JTextField();
        txt_direccion = new javax.swing.JLabel();
        input_direccion = new javax.swing.JTextField();
        txt_telefono = new javax.swing.JLabel();
        input_telefono = new javax.swing.JTextField();
        txt_correo = new javax.swing.JLabel();
        input_correo = new javax.swing.JTextField();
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
        txt_menu.setText("Menú Trabajador");

        txt_nombre.setBackground(new java.awt.Color(0, 0, 0));
        txt_nombre.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_nombre.setText("Ingresa el nombre del trabajador:");

        txt_apellido.setBackground(new java.awt.Color(0, 0, 0));
        txt_apellido.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_apellido.setText("Ingresa el apellido del trabajador:");

        txt_tipoDocumento.setBackground(new java.awt.Color(0, 0, 0));
        txt_tipoDocumento.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_tipoDocumento.setText("Ingresa el tipo de documento del trabajador:");

        txt_numeroDocumento.setBackground(new java.awt.Color(0, 0, 0));
        txt_numeroDocumento.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_numeroDocumento.setText("Ingresa el número de documento del trabajador:");

        txt_sexo.setBackground(new java.awt.Color(0, 0, 0));
        txt_sexo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_sexo.setText("Ingresa el sexo del trabajador:");

        txt_nivelFormacion.setBackground(new java.awt.Color(0, 0, 0));
        txt_nivelFormacion.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_nivelFormacion.setText("Ingresa el nivel de formación del trabajador:");

        txt_turno.setBackground(new java.awt.Color(0, 0, 0));
        txt_turno.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_turno.setText("Ingresa el turno del trabajador:");

        txt_direccion.setBackground(new java.awt.Color(0, 0, 0));
        txt_direccion.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_direccion.setText("Ingresa la dirección del trabajador:");

        txt_telefono.setBackground(new java.awt.Color(0, 0, 0));
        txt_telefono.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_telefono.setText("Ingresa el teléfono del trabajador:");

        txt_correo.setBackground(new java.awt.Color(0, 0, 0));
        txt_correo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt_correo.setText("Ingresa el correo del trabajador:");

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
                            .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_nombre, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_apellido, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_tipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_tipoDocumento, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_numeroDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_numeroDocumento, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_sexo, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_sexo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_nivelFormacion, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_nivelFormacion, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_turno, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_turno, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_direccion, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_telefono, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_correo, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(input_correo, javax.swing.GroupLayout.Alignment.LEADING)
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
                .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_apellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_tipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_tipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_numeroDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_numeroDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_sexo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_sexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_nivelFormacion, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_nivelFormacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_turno, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_turno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_correo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(input_correo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private javax.swing.JComboBox<Cargo> cargoCombo;

    private void configurar() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        cargoCombo = Utilidades.combo(this, Fondo, "Cargo:", Almacen.cargos, c -> c.getNombre());
        Utilidades.refrescarAlActivar(this,
                () -> Utilidades.recargarCombo(cargoCombo, Almacen.cargos));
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
                new javax.swing.JTextField[]{input_nombre, input_apellido, input_tipoDocumento,
                    input_numeroDocumento, input_direccion, input_telefono, input_correo,
                    input_sexo, input_nivelFormacion, input_turno},
                new String[]{"nombre", "apellido", "tipo de documento", "número de documento",
                    "dirección", "teléfono", "correo", "sexo", "nivel de formación", "turno"})) {
            return false;
        }
        if (cargoCombo.getSelectedItem() == null) {
            Utilidades.error(this, "Debe registrar y seleccionar un cargo.");
            return false;
        }
        return true;
    }

    private Trabajador leerTrabajador() {
        return new Trabajador(Utilidades.texto(input_nombre), Utilidades.texto(input_apellido),
                Utilidades.texto(input_tipoDocumento), Utilidades.texto(input_numeroDocumento),
                Utilidades.texto(input_direccion), Utilidades.texto(input_telefono),
                Utilidades.texto(input_correo), Utilidades.texto(input_sexo),
                Utilidades.texto(input_nivelFormacion), (Cargo) cargoCombo.getSelectedItem(),
                Utilidades.texto(input_turno));
    }

    private void limpiar() {
        javax.swing.JTextField[] campos = {input_nombre, input_apellido, input_tipoDocumento,
            input_numeroDocumento, input_direccion, input_telefono, input_correo, input_sexo,
            input_nivelFormacion, input_turno};
        for (javax.swing.JTextField campo : campos) {
            campo.setText("");
        }
    }

    private void adicionar() {
        if (!datosObligatorios()) {
            return;
        }
        Trabajador trabajador = leerTrabajador();
        if (Almacen.buscar(Almacen.trabajadores, t -> t.getNumeroDocumento(),
                trabajador.getNumeroDocumento()) != null) {
            Utilidades.error(this, "Ya existe un trabajador con ese número de documento.");
            return;
        }
        Almacen.trabajadores.add(trabajador);
        Utilidades.info(this, "Trabajador registrado correctamente.");
        limpiar();
    }

    private void mostrar() {
        Utilidades.mostrar(this, "Trabajadores", Almacen.trabajadores);
    }

    private void buscar() {
        String criterio = Utilidades.pedirTexto(this, "Ingrese nombre, apellido o documento:");
        if (criterio == null) {
            return;
        }
        Utilidades.mostrar(this, "Resultados de búsqueda", Utilidades.filtrar(Almacen.trabajadores,
                t -> t.getNombre() + " " + t.getApellido() + " " + t.getNumeroDocumento()
                        + " " + t.getCargo().getNombre(), criterio));
    }

    private void actualizar() {
        String documento = Utilidades.pedirTexto(this, "Documento del trabajador a actualizar:");
        if (documento == null) {
            return;
        }
        Trabajador trabajador = Almacen.buscar(Almacen.trabajadores, t -> t.getNumeroDocumento(), documento);
        if (trabajador == null) {
            Utilidades.error(this, "Trabajador no encontrado.");
            return;
        }
        if (!datosObligatorios()) {
            return;
        }
        Trabajador dato = leerTrabajador();
        trabajador.setNombre(dato.getNombre());
        trabajador.setApellido(dato.getApellido());
        trabajador.setTipoDocumento(dato.getTipoDocumento());
        trabajador.setNumeroDocumento(dato.getNumeroDocumento());
        trabajador.setDireccion(dato.getDireccion());
        trabajador.setTelefono(dato.getTelefono());
        trabajador.setCorreo(dato.getCorreo());
        trabajador.setSexo(dato.getSexo());
        trabajador.setNivelFormacion(dato.getNivelFormacion());
        trabajador.setCargo(dato.getCargo());
        trabajador.setTurno(dato.getTurno());
        Utilidades.info(this, "Trabajador actualizado correctamente.");
    }

    private void eliminar() {
        String documento = Utilidades.pedirTexto(this, "Documento del trabajador a eliminar:");
        if (documento == null) {
            return;
        }
        Trabajador trabajador = Almacen.buscar(Almacen.trabajadores, t -> t.getNumeroDocumento(), documento);
        if (trabajador == null) {
            Utilidades.error(this, "Trabajador no encontrado.");
            return;
        }
        Utilidades.confirmarEliminacion(this, () -> Almacen.trabajadores.remove(trabajador),
                trabajador.getNombre());
    }

    private void ordenarAscendente() {
        Almacen.ordenar(Almacen.trabajadores,
                java.util.Comparator.comparing(Trabajador::getApellido), true);
        mostrar();
    }

    private void ordenarDescendente() {
        Almacen.ordenar(Almacen.trabajadores,
                java.util.Comparator.comparing(Trabajador::getApellido), false);
        mostrar();
    }

    private void copiar() {
        Utilidades.copiar(this, Almacen.trabajadores);
    }

    private void importar() {
        Utilidades.importar(this, "Trabajadores", Almacen.trabajadores, p -> {
            Cargo cargo = Almacen.buscar(Almacen.cargos, c -> String.valueOf(c.getIdCargo()),
                    p.length > 9 ? p[9] : "");
            if (cargo == null) {
                cargo = Almacen.cargos.isEmpty() ? null : Almacen.cargos.get(0);
            }
            if (cargo == null) {
                return null;
            }
            return new Trabajador(p[0], p[1], p[2], p[3], p[4], p[5], p[6], p[7], p[8],
                    cargo, p.length > 10 ? p[10] : "");
        });
    }

    private void exportar() {
        Utilidades.exportar(this, "Trabajadores", Almacen.trabajadores,
                t -> t.getNombre() + "|" + t.getApellido() + "|" + t.getTipoDocumento() + "|"
                        + t.getNumeroDocumento() + "|" + t.getDireccion() + "|" + t.getTelefono()
                        + "|" + t.getCorreo() + "|" + t.getSexo() + "|" + t.getNivelFormacion()
                        + "|" + t.getCargo().getIdCargo() + "|" + t.getTurno());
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

        java.awt.EventQueue.invokeLater(() -> new VentanaTrabajador().setVisible(true));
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
    private javax.swing.JTextField input_apellido;
    private javax.swing.JTextField input_correo;
    private javax.swing.JTextField input_direccion;
    private javax.swing.JTextField input_nivelFormacion;
    private javax.swing.JTextField input_nombre;
    private javax.swing.JTextField input_numeroDocumento;
    private javax.swing.JTextField input_sexo;
    private javax.swing.JTextField input_telefono;
    private javax.swing.JTextField input_tipoDocumento;
    private javax.swing.JTextField input_turno;
    private javax.swing.JLabel txt_menu;
    private javax.swing.JLabel txt_apellido;
    private javax.swing.JLabel txt_correo;
    private javax.swing.JLabel txt_direccion;
    private javax.swing.JLabel txt_nivelFormacion;
    private javax.swing.JLabel txt_nombre;
    private javax.swing.JLabel txt_numeroDocumento;
    private javax.swing.JLabel txt_sexo;
    private javax.swing.JLabel txt_telefono;
    private javax.swing.JLabel txt_tipoDocumento;
    private javax.swing.JLabel txt_turno;
    // End of variables declaration//GEN-END:variables
}
