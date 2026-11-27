import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Utilidades compartidas por todos los formularios Swing del sistema.
 */
public final class Utilidades {

    private Utilidades() {
    }

    public static String texto(JTextField campo) {
        return campo.getText().trim();
    }

    public static boolean validar(JFrame owner, JTextField[] campos, String[] nombres) {
        for (int i = 0; i < campos.length; i++) {
            if (texto(campos[i]).isEmpty()) {
                error(owner, "El campo " + nombres[i] + " es obligatorio.");
                campos[i].requestFocus();
                return false;
            }
        }
        return true;
    }

    public static Integer entero(JFrame owner, JTextField campo, String nombre) {
        try {
            return Integer.valueOf(texto(campo));
        } catch (NumberFormatException ex) {
            error(owner, nombre + " debe ser un número entero válido.");
            return null;
        }
    }

    public static Double decimal(JFrame owner, JTextField campo, String nombre) {
        try {
            return Double.valueOf(texto(campo));
        } catch (NumberFormatException ex) {
            error(owner, nombre + " debe ser un número válido.");
            return null;
        }
    }

    public static void error(JFrame owner, String mensaje) {
        JOptionPane.showMessageDialog(owner, mensaje, "IUB Software", JOptionPane.ERROR_MESSAGE);
    }

    public static void info(JFrame owner, String mensaje) {
        JOptionPane.showMessageDialog(owner, mensaje, "IUB Software", JOptionPane.INFORMATION_MESSAGE);
    }

    public static String pedirTexto(JFrame owner, String mensaje) {
        return JOptionPane.showInputDialog(owner, mensaje, "IUB Software", JOptionPane.QUESTION_MESSAGE);
    }

    public static void confirmarEliminacion(JFrame owner, Runnable accion, String detalle) {
        int respuesta = JOptionPane.showConfirmDialog(owner,
                "¿Está seguro de eliminar: " + detalle + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            accion.run();
        }
    }

    public static void mostrar(JFrame owner, String titulo, List<?> datos) {
        if (datos.isEmpty()) {
            info(owner, "No hay registros para mostrar.");
            return;
        }
        JTextArea area = new JTextArea(Almacen.listar(datos));
        area.setEditable(false);
        area.setFont(new java.awt.Font("Monospaced", 0, 12));
        JOptionPane.showMessageDialog(owner, new JScrollPane(area), titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    public static <T> List<T> filtrar(List<T> datos, Function<T, String> textoItem, String criterio) {
        List<T> resultados = new ArrayList<T>();
        String buscado = criterio.trim().toLowerCase();
        for (T item : datos) {
            if (textoItem.apply(item).toLowerCase().contains(buscado)) {
                resultados.add(item);
            }
        }
        return resultados;
    }

    public static void conectar(JButton[] botones, Runnable[] acciones) {
        for (int i = 0; i < botones.length; i++) {
            final int indice = i;
            botones[indice].addActionListener(e -> acciones[indice].run());
        }
    }

    public static <T> JComboBox<T> combo(JFrame owner, JPanel fondo, String etiqueta,
            List<T> datos, Function<T, String> textoItem) {
        JComboBox<T> seleccion = new JComboBox<T>();
        for (T item : datos) {
            seleccion.addItem(item);
        }
        JPanel panel = null;
        if (owner.getContentPane().getComponentCount() > 1
                && owner.getContentPane().getComponent(1) instanceof JPanel) {
            panel = (JPanel) owner.getContentPane().getComponent(1);
        } else {
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
            owner.getContentPane().removeAll();
            owner.getContentPane().setLayout(new BorderLayout());
            owner.getContentPane().add(fondo, BorderLayout.CENTER);
            owner.getContentPane().add(panel, BorderLayout.SOUTH);
        }
        panel.add(new JLabel(etiqueta));
        panel.add(seleccion);
        owner.pack();
        owner.setLocationRelativeTo(null);
        return seleccion;
    }

    public static void boton(JFrame owner, String texto, Runnable accion) {
        JPanel panel = (JPanel) owner.getContentPane().getComponent(1);
        JButton boton = new JButton(texto);
        boton.addActionListener(e -> accion.run());
        panel.add(boton);
        owner.pack();
        owner.setLocationRelativeTo(null);
    }

    public static <T> void recargarCombo(JComboBox<T> combo, List<T> datos) {
        combo.removeAllItems();
        for (T item : datos) {
            combo.addItem(item);
        }
    }

    public static void refrescarAlActivar(JFrame owner, Runnable accion) {
        owner.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                accion.run();
            }
        });
    }

    public static void copiar(JFrame owner, List<?> datos) {
        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(Almacen.listar(datos)), null);
        info(owner, "Listado copiado al portapapeles.");
    }

    public static <T> void exportar(JFrame owner, String titulo, List<T> datos,
            Function<T, String> aLinea) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Exportar " + titulo);
        if (chooser.showSaveDialog(owner) == JFileChooser.APPROVE_OPTION) {
            try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(
                    chooser.getSelectedFile().toPath(), StandardCharsets.UTF_8))) {
                for (T item : datos) {
                    writer.println(aLinea.apply(item).replace("|", "&#124;"));
                }
                info(owner, "Se exportaron " + datos.size() + " registros de " + titulo + ".");
            } catch (Exception ex) {
                error(owner, "No se pudo exportar: " + ex.getMessage());
            }
        }
    }

    public static <T> void importar(JFrame owner, String titulo, List<T> datos,
            Function<String[], T> desdeLinea) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Importar " + titulo);
        if (chooser.showOpenDialog(owner) == JFileChooser.APPROVE_OPTION) {
            try {
                List<String> lineas = Files.readAllLines(
                        chooser.getSelectedFile().toPath(), StandardCharsets.UTF_8);
                int importados = 0;
                for (String linea : lineas) {
                    if (linea.trim().isEmpty()) {
                        continue;
                    }
                    T item = desdeLinea.apply(linea.replace("&#124;", "|").split("\\|", -1));
                    if (item != null) {
                        datos.add(item);
                        importados++;
                    }
                }
                info(owner, "Se importaron " + importados + " registros de " + titulo + ".");
            } catch (Exception ex) {
                error(owner, "No se pudo importar: " + ex.getMessage());
            }
        }
    }
}
