import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

/**
 * Ventana principal del sistema de gestion para la zapateria IUB Software.
 */
public class MenuPrincipal extends JFrame {

    private final JLabel estado = new JLabel(" ", SwingConstants.CENTER);

    public MenuPrincipal() {
        setTitle("IUB Software Incorporated - Gestion de Zapateria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel raiz = new JPanel(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("IUB SOFTWARE INCORPORATED", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        JLabel subtitulo = new JLabel("Sistema integral de administracion, produccion y comercializacion",
                SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel cabecera = new JPanel(new GridLayout(2, 1));
        cabecera.add(titulo);
        cabecera.add(subtitulo);

        JPanel botones = new JPanel(new GridLayout(4, 3, 12, 12));
        botones.add(crearBoton("Clientes", () -> new VentanaCliente().setVisible(true)));
        botones.add(crearBoton("Trabajadores", () -> new VentanaTrabajador().setVisible(true)));
        botones.add(crearBoton("Cargos", () -> new VentanaCargo().setVisible(true)));
        botones.add(crearBoton("Proveedores", () -> new VentanaProveedor().setVisible(true)));
        botones.add(crearBoton("Bodegas", () -> new VentanaBodega().setVisible(true)));
        botones.add(crearBoton("Materias Primas", () -> new VentanaMateriaPrima().setVisible(true)));
        botones.add(crearBoton("Zapatos", () -> new VentanaZapato().setVisible(true)));
        botones.add(crearBoton("Pedidos", () -> new VentanaPedido().setVisible(true)));
        botones.add(crearBoton("Detalles de Pedido", () -> new VentanaDetallePedido().setVisible(true)));
        botones.add(crearBoton("Facturas", () -> new VentanaFactura().setVisible(true)));
        botones.add(crearBoton("Devoluciones", () -> new VentanaDevolucion().setVisible(true)));
        botones.add(crearBoton("Ordenes de Produccion", () -> new VentanaOrdenProduccion().setVisible(true)));

        raiz.add(cabecera, BorderLayout.NORTH);
        raiz.add(botones, BorderLayout.CENTER);
        raiz.add(estado, BorderLayout.SOUTH);
        setContentPane(raiz);

        JMenuBar barra = new JMenuBar();
        JMenu archivo = new JMenu("Archivo");
        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(e -> System.exit(0));
        archivo.add(salir);
        JMenu ayuda = new JMenu("Ayuda");
        JMenuItem acerca = new JMenuItem("Acerca de");
        acerca.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "IUB Software Incorporated\nSistema de gestion de zapateria\nPOO + Java Swing (sin frameworks)",
                "Acerca de", JOptionPane.INFORMATION_MESSAGE));
        ayuda.add(acerca);
        barra.add(archivo);
        barra.add(ayuda);
        setJMenuBar(barra);

        actualizarEstado();
        pack();
        setLocationRelativeTo(null);
    }

    private JButton crearBoton(String texto, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.addActionListener(e -> {
            accion.run();
            actualizarEstado();
        });
        return boton;
    }

    private void actualizarEstado() {
        estado.setText("Registros en memoria: "
                + Almacen.clientes.size() + " clientes, "
                + Almacen.trabajadores.size() + " trabajadores, "
                + Almacen.zapatos.size() + " zapatos, "
                + Almacen.pedidos.size() + " pedidos, "
                + Almacen.facturas.size() + " facturas, "
                + Almacen.ordenesProduccion.size() + " ordenes");
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
        }
        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}
