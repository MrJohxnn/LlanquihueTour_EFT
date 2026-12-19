package ui;

import utiles.Estilos;
import javax.swing.*;
import java.awt.*;

/** Centraliza la presentacion de los dialogos del sistema. */
public final class Dialogos {
    private Dialogos() { }

    /**
     * Muestra un formulario modal y devuelve la opción seleccionada.
     * @param ventana Ventana propietaria.
     * @param contenido Panel o mensaje que se desea mostrar.
     * @param titulo Título del diálogo.
     * @param opciones Tipo de confirmación de JOptionPane.
     * @param tipo Tipo de mensaje de JOptionPane.
     * @return Código de la opción seleccionada o de cierre.
     */
    public static int showConfirmDialog(JFrame ventana, Object contenido,
                                        String titulo, int opciones, int tipo) {
        return mostrar(ventana, contenido, titulo, opciones, tipo, false);
    }

    /**
     * Muestra un mensaje modal de información o error.
     * @param ventana Ventana propietaria.
     * @param contenido Componente o texto que se desea mostrar.
     * @param titulo Título del diálogo.
     * @param tipo Tipo de mensaje de JOptionPane.
     */
    public static void showMessageDialog(JFrame ventana, Object contenido,
                                         String titulo, int tipo) {
        mostrar(ventana, contenido, titulo, JOptionPane.DEFAULT_OPTION, tipo, true);
    }

    private static int mostrar(JFrame ventana, Object contenido, String titulo,
                               int opciones, int tipo, boolean mensaje) {
        JDialog dialogo = new JDialog(ventana, titulo, true);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(Estilos.BLANCO);
        JLabel encabezado = new JLabel(titulo);
        encabezado.setOpaque(true);
        encabezado.setBackground(tipo == JOptionPane.ERROR_MESSAGE ? Estilos.ROJO : Estilos.AZUL_OSCURO);
        encabezado.setForeground(Estilos.BLANCO);
        encabezado.setFont(Estilos.FUENTE_TITULO.deriveFont(19f));
        encabezado.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));
        raiz.add(encabezado, BorderLayout.NORTH);
        JPanel cuerpo = new JPanel(new BorderLayout());
        cuerpo.setBackground(Estilos.BLANCO);
        cuerpo.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        Component componente;
        if (contenido instanceof Component) {
            componente = (Component) contenido;
        } else {
            JTextArea texto = new JTextArea(String.valueOf(contenido));
            texto.setEditable(false);
            texto.setLineWrap(true);
            texto.setWrapStyleWord(true);
            texto.setFont(Estilos.FUENTE_SUBTITULO);
            texto.setColumns(38);
            texto.setRows(2);
            texto.setBorder(BorderFactory.createEmptyBorder(4, 2, 4, 2));
            // Calcula el alto después de aplicar la fuente y el ajuste de línea.
            int ancho = Math.max(320, Math.min(480,
                    ventana.getGraphicsConfiguration().getBounds().width - 140));
            texto.setSize(ancho, Short.MAX_VALUE);
            int alto = Math.max(texto.getPreferredSize().height + 18,
                    texto.getFontMetrics(texto.getFont()).getHeight() * 2 + 16);
            texto.setPreferredSize(new Dimension(ancho, alto));
            JScrollPane scroll = new JScrollPane(texto);
            scroll.setBorder(BorderFactory.createEmptyBorder());
            scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            scroll.setPreferredSize(new Dimension(ancho + 20, Math.min(alto + 8, 300)));
            componente = scroll;
        }
        aplicarEstilo(componente);
        cuerpo.add(componente, BorderLayout.CENTER);
        raiz.add(cuerpo, BorderLayout.CENTER);
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        acciones.setBackground(Estilos.FONDO);
        int[] resultado = {JOptionPane.CLOSED_OPTION};
        boolean confirmar = opciones == JOptionPane.YES_NO_OPTION;
        JButton aceptar = boton(mensaje ? "Aceptar" : confirmar ? "Confirmar" : "Guardar",
                confirmar ? Estilos.ROJO : Estilos.VERDE);
        aceptar.addActionListener(e -> {
            resultado[0] = confirmar ? JOptionPane.YES_OPTION : JOptionPane.OK_OPTION;
            dialogo.dispose();
        });
        if (!mensaje) {
            JButton cancelar = boton("Cancelar", Estilos.TEXTO_SECUNDARIO);
            cancelar.addActionListener(e -> {
                resultado[0] = confirmar ? JOptionPane.NO_OPTION : JOptionPane.CANCEL_OPTION;
                dialogo.dispose();
            });
            acciones.add(cancelar);
        }
        acciones.add(aceptar);
        raiz.add(acciones, BorderLayout.SOUTH);
        dialogo.setContentPane(raiz);
        dialogo.getRootPane().setDefaultButton(aceptar);
        dialogo.getRootPane().registerKeyboardAction(e -> dialogo.dispose(),
                KeyStroke.getKeyStroke("ESCAPE"), JComponent.WHEN_IN_FOCUSED_WINDOW);
        dialogo.pack();
        dialogo.setMinimumSize(new Dimension(dialogo.getWidth(), dialogo.getHeight()));
        dialogo.setLocationRelativeTo(ventana);
        dialogo.setVisible(true);
        return resultado[0];
    }

    private static JButton boton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(Estilos.FUENTE_NEGRITA);
        boton.setBackground(color);
        boton.setForeground(Estilos.BLANCO);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        FontMetrics fm = boton.getFontMetrics(boton.getFont());
        Insets margen = boton.getInsets();
        boton.setPreferredSize(new Dimension(fm.stringWidth(texto)
                + margen.left + margen.right + 20,
                Math.max(40, fm.getHeight() + margen.top + margen.bottom + 4)));
        return boton;
    }

    private static void aplicarEstilo(Component componente) {
        if (componente instanceof JScrollPane) {
            // No alterar la fuente, bordes ni dimensiones de su contenido.
            return;
        }
        if (componente instanceof JLabel && componente.getFont().getSize() >= 16) {
            componente.setForeground(Estilos.VERDE);
        } else {
            componente.setFont(Estilos.FUENTE_NORMAL);
            componente.setForeground(Estilos.TEXTO);
        }
        if (componente instanceof JLabel) {
            JLabel etiqueta = (JLabel) componente;
            if (etiqueta.getText() != null) {
                Dimension base = etiqueta.getPreferredSize();
                FontMetrics fm = etiqueta.getFontMetrics(etiqueta.getFont());
                etiqueta.setPreferredSize(new Dimension(
                        Math.max(base.width, fm.stringWidth(etiqueta.getText()) + 12),
                        Math.max(base.height, fm.getHeight() + 8)));
            }
        }
        if (componente instanceof JPanel || componente instanceof JCheckBox || componente instanceof JTextArea) {
            componente.setBackground(Estilos.BLANCO);
        }
        if (componente instanceof JTextField) {
            JTextField campo = (JTextField) componente;
            campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Estilos.BORDE),
                    BorderFactory.createEmptyBorder(6, 8, 6, 8)));
            Dimension base = campo.getPreferredSize();
            campo.setPreferredSize(new Dimension(base.width,
                    Math.max(base.height, campo.getFontMetrics(campo.getFont()).getHeight() + 20)));
        }
        if (componente instanceof Container && !(componente instanceof JComboBox)) {
            for (Component hijo : ((Container) componente).getComponents()) {
                aplicarEstilo(hijo);
            }
        }
    }
}
