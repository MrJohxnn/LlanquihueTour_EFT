package ui;

import data.GestorEntidades;
import service.GestionTuristica;

import model.Registrable;
import model.Cliente;
import model.GuiaTuristico;
import model.ColaboradorExterno;
import model.Vehiculo;
import model.PaqueteTuristico;
import model.Reserva;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import utiles.Estilos;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Ventana principal del sistema Llanquihue Tour.
 *
 * Permite administrar las entidades y operaciones
 * turísticas mediante pestañas y tablas.
 *
 * @author Hxru
 */
public class VentanaPrincipal extends JFrame {

    /** Gestor de entidades registrables. */
    private GestorEntidades gestor;
    /** Gestor de paquetes turísticos y reservas. */
    private GestionTuristica gestionTuristica;

    /** Navegación por las seis categorías. */
    private JTabbedPane pestanas;

    /** Modelo de tabla para clientes. */
    private DefaultTableModel modeloClientes;
    /** Modelo de tabla para guías turísticos. */
    private DefaultTableModel modeloGuias;
    /** Modelo de tabla para colaboradores externos. */
    private DefaultTableModel modeloColaboradores;
    /** Modelo de tabla para vehículos. */
    private DefaultTableModel modeloVehiculos;
    /** Modelo de tabla para paquetes turísticos. */
    private DefaultTableModel modeloPaquetes;
    /** Modelo de tabla para reservas. */
    private DefaultTableModel modeloReservas;

    /** Texto de estado del sistema. */
    private JLabel contador;

    /** Etiquetas numéricas de los indicadores superiores. */
    private final JLabel[] indicadores = new JLabel[6];

    /**
     * Constructor de la ventana principal.
     *
     * @param gestor Gestor de entidades.
     * @param gestionTuristica Gestor de operaciones turísticas.
     */
    public VentanaPrincipal(GestorEntidades gestor,
                            GestionTuristica gestionTuristica) {

        this.gestor = gestor;
        this.gestionTuristica = gestionTuristica;

        configurarVentana();
        crearComponentes();
        actualizarTablas();
    }

    /**
     * Configura las propiedades generales de la ventana.
     */
    private void configurarVentana() {

        setTitle("Llanquihue Tour - Sistema de Gestión");
        setSize(1200, 700);
        setMinimumSize(new Dimension(1050, 600));
        getContentPane().setBackground(Estilos.FONDO);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    /**
     * Construye los componentes de la interfaz.
     */
    private void crearComponentes() {

        JPanel superior = new JPanel(new BorderLayout(0, 12));
        superior.setBackground(Estilos.FONDO);
        superior.setBorder(BorderFactory.createEmptyBorder(12, 15, 8, 15));

        JPanel encabezado = new JPanel(new BorderLayout(20, 0));
        encabezado.setBackground(Estilos.MARFIL);
        encabezado.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        java.net.URL rutaLogo = getClass().getResource("/recursos/logo_llanquihue.png");
        ImageIcon logo = rutaLogo != null ? new ImageIcon(rutaLogo)
                : new ImageIcon("src/recursos/logo_llanquihue.png");
        if (logo.getIconWidth() > 0) {
            setIconImage(logo.getImage());
            JLabel imagen = new JLabel(new ImageIcon(logo.getImage()
                    .getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
            encabezado.add(imagen, BorderLayout.WEST);
        }
        JPanel textos = new JPanel(new GridLayout(2, 1));
        textos.setOpaque(false);
        JLabel titulo = new JLabel("Sistema de gestión turística");
        titulo.setFont(Estilos.FUENTE_TITULO);
        titulo.setForeground(Estilos.AZUL_OSCURO);
        JLabel subtitulo = new JLabel("Administración de clientes, servicios y reservas");
        subtitulo.setFont(Estilos.FUENTE_SUBTITULO);
        subtitulo.setForeground(Estilos.TEXTO_SECUNDARIO);
        textos.add(titulo);
        textos.add(subtitulo);
        encabezado.add(textos, BorderLayout.CENTER);
        superior.add(encabezado, BorderLayout.NORTH);

        JPanel tarjetas = new JPanel(new GridLayout(1, 6, 10, 0));
        tarjetas.setOpaque(false);
        String[] nombres = {"Clientes", "Guías turísticos", "Colaboradores",
                "Vehículos", "Paquetes", "Reservas"};
        for (int i = 0; i < nombres.length; i++) {
            tarjetas.add(crearTarjeta(nombres[i], i));
        }
        superior.add(tarjetas, BorderLayout.CENTER);
        add(superior, BorderLayout.NORTH);

        pestanas = new JTabbedPane();
        pestanas.setFont(Estilos.FUENTE_NEGRITA);
        pestanas.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        pestanas.setBackground(Estilos.FONDO);
        pestanas.setForeground(Estilos.TEXTO);
        pestanas.setUI(new BasicTabbedPaneUI() {
            @Override
            protected void paintTabBackground(Graphics g, int placement, int index,
                    int x, int y, int w, int h, boolean selected) {
                g.setColor(selected ? Estilos.AZUL_OSCURO : Estilos.BLANCO);
                g.fillRect(x, y, w, h);
            }
            @Override
            protected void paintTabBorder(Graphics g, int p, int i,
                    int x, int y, int w, int h, boolean selected) { }
            @Override
            protected void paintText(Graphics g, int p, Font font, FontMetrics fm,
                    int i, String title, Rectangle rect, boolean selected) {
                g.setFont(font);
                g.setColor(selected ? Estilos.BLANCO : Estilos.TEXTO);
                g.drawString(title, rect.x, rect.y + fm.getAscent());
            }
        });

        modeloClientes = crearModelo(
                "Código", "RUT", "Nombre",
                "Apellido", "Cliente frecuente");

        modeloGuias = crearModelo(
                "Código", "RUT", "Nombre",
                "Apellido", "Especialidad", "Idioma");

        modeloColaboradores = crearModelo(
                "Código", "RUT", "Nombre",
                "Apellido", "Servicio", "Empresa");

        modeloVehiculos = crearModelo(
                "Patente", "Marca", "Modelo",
                "Tipo", "Capacidad");

        modeloPaquetes = crearModelo(
                "Código", "Nombre", "Precio",
                "Cupos totales", "Reservados", "Disponibles");

        modeloReservas = crearModelo(
                "Código", "Cliente", "Paquete",
                "Pasajeros", "Fecha", "Total", "Estado");

        pestanas.addTab("Clientes",
                crearPanelTabla(modeloClientes));

        pestanas.addTab("Guías turísticos",
                crearPanelTabla(modeloGuias));

        pestanas.addTab("Colaboradores",
                crearPanelTabla(modeloColaboradores));

        pestanas.addTab("Vehículos",
                crearPanelTabla(modeloVehiculos));

        pestanas.addTab("Paquetes turísticos",
                crearPanelTabla(modeloPaquetes));

        pestanas.addTab("Reservas",
                crearPanelTabla(modeloReservas));

        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(Estilos.FONDO);
        contenido.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        contenido.add(pestanas);
        add(contenido, BorderLayout.CENTER);

        contador = new JLabel("Sistema iniciado");

        contador.setFont(Estilos.FUENTE_NORMAL);
        contador.setForeground(Estilos.VERDE);

        JPanel pie = new JPanel(new BorderLayout());
        pie.setBackground(Estilos.FONDO);

        pie.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15));

        pie.add(contador, BorderLayout.WEST);
        JLabel version = new JLabel("Llanquihue Tour · v4.0");
        version.setFont(Estilos.FUENTE_NORMAL);
        version.setForeground(Estilos.TEXTO_SECUNDARIO);
        pie.add(version, BorderLayout.EAST);

        add(pie, BorderLayout.SOUTH);
    }

    /**
     * Crea un modelo de tabla de solo lectura.
     *
     * @param columnas Nombres de las columnas.
     * @return Modelo de tabla.
     */
    private DefaultTableModel crearModelo(String... columnas) {

        return new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    /**
     * Crea un panel con una tabla y un buscador.
     *
     * @param modelo Modelo de datos de la tabla.
     * @return Panel de visualización.
     */
    private JPanel crearPanelTabla(DefaultTableModel modelo) {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Estilos.BLANCO);

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(Math.max(34, tabla.getFontMetrics(Estilos.FUENTE_NORMAL).getHeight() + 14));
        tabla.setShowGrid(false);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setSelectionBackground(new Color(210, 235, 243));
        tabla.setSelectionForeground(Estilos.TEXTO);
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor,
                    boolean seleccionado, boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, seleccionado, foco, fila, columna);
                setHorizontalAlignment(SwingConstants.CENTER);
                setBackground(seleccionado ? t.getSelectionBackground()
                        : fila % 2 == 0 ? Estilos.BLANCO : Estilos.FONDO);
                setForeground(Estilos.TEXTO);
                int col = t.convertColumnIndexToModel(columna);
                if ((modelo == modeloPaquetes && col == 2)
                        || (modelo == modeloReservas && col == 5)) {
                    if (valor instanceof Number) {
                        setText(NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))
                                .format(valor));
                    }
                }
                if (modelo == modeloReservas && col == 6) {
                    setForeground("Activa".equals(valor) ? Estilos.VERDE : Estilos.ROJO);
                }
                setToolTipText(getText());
                return this;
            }
        });
        DefaultTableCellRenderer cabecera = new DefaultTableCellRenderer();
        cabecera.setHorizontalAlignment(SwingConstants.CENTER);
        cabecera.setBackground(Estilos.AZUL_OSCURO);
        cabecera.setForeground(Estilos.BLANCO);
        cabecera.setFont(Estilos.FUENTE_NEGRITA);
        cabecera.setOpaque(true);
        tabla.getTableHeader().setDefaultRenderer(cabecera);
        tabla.getTableHeader().setPreferredSize(new Dimension(0,
                Math.max(36, tabla.getTableHeader().getFontMetrics(
                        Estilos.FUENTE_NEGRITA).getHeight() + 16)));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setFillsViewportHeight(true);

        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tabla.getTableHeader().setFont(
                Estilos.FUENTE_NEGRITA);

        tabla.getTableHeader().setReorderingAllowed(false);

        TableRowSorter<DefaultTableModel> ordenador =
                new TableRowSorter<>(modelo);

        tabla.setRowSorter(ordenador);

        JPanel barra = new JPanel(new BorderLayout());
        barra.setOpaque(false);

        JPanel panelBusqueda =
                new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setOpaque(false);

        JLabel etiqueta = new JLabel("Buscar:");

        JTextField buscador = new JTextField(16);

        etiqueta.setFont(Estilos.FUENTE_NEGRITA);
        etiqueta.setForeground(Estilos.TEXTO);
        buscador.setFont(Estilos.FUENTE_NORMAL);
        buscador.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Estilos.BORDE),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        FontMetrics fmEtiqueta = etiqueta.getFontMetrics(etiqueta.getFont());
        etiqueta.setPreferredSize(new Dimension(
                fmEtiqueta.stringWidth(etiqueta.getText()) + 18,
                fmEtiqueta.getHeight() + 12));
        panelBusqueda.add(etiqueta);
        panelBusqueda.add(buscador);

        barra.add(panelBusqueda, BorderLayout.WEST);

        JPanel panelBotones =
                new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setOpaque(false);

        JButton btnNuevo = crearBoton("+ Nuevo registro", Estilos.VERDE);

        btnNuevo.addActionListener(e -> registrarEntidad());

        if (modelo == modeloPaquetes) {

            JButton btnAgregarActividad =
                    crearBoton("+ Actividad", Estilos.AZUL_OSCURO);

            JButton btnVerItinerario =
                    crearBoton("Ver itinerario", Estilos.AZUL_OSCURO);

            btnAgregarActividad.addActionListener(e ->
                    gestionarItinerario(tabla, true));

            btnVerItinerario.addActionListener(e ->
                    gestionarItinerario(tabla, false));

            panelBotones.add(btnAgregarActividad);
            panelBotones.add(btnVerItinerario);
        }

        if (modelo == modeloReservas) {

            JButton btnCancelarReserva =
                    crearBoton("Cancelar reserva", Estilos.ROJO);

            btnCancelarReserva.addActionListener(
                    e -> cancelarReservaSeleccionada(tabla));

            panelBotones.add(btnCancelarReserva);
        }

        panelBotones.add(btnNuevo);

        barra.add(panelBotones, BorderLayout.EAST);

        buscador.getDocument().addDocumentListener(
                new DocumentListener() {

                    private void filtrar() {

                        String texto = buscador.getText().trim();

                        if (texto.isEmpty()) {

                            ordenador.setRowFilter(null);

                        } else {

                            ordenador.setRowFilter(
                                    RowFilter.regexFilter(
                                            "(?i)" + Pattern.quote(texto)));
                        }
                    }

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        filtrar();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        filtrar();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        filtrar();
                    }
                });

        JScrollPane scrollBarra = new JScrollPane(barra,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollBarra.setBorder(BorderFactory.createEmptyBorder());
        scrollBarra.getViewport().setBackground(Estilos.BLANCO);
        barra.setPreferredSize(new Dimension(
                panelBusqueda.getPreferredSize().width + panelBotones.getPreferredSize().width + 12,
                Math.max(panelBusqueda.getPreferredSize().height,
                        panelBotones.getPreferredSize().height) + 4));
        // Reserve space for the horizontal scrollbar only if the toolbar requires it.
        scrollBarra.setPreferredSize(new Dimension(0, barra.getPreferredSize().height + 18));
        panel.add(scrollBarra, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(Estilos.BORDE));
        scroll.getViewport().setBackground(Estilos.BLANCO);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Actualiza las tablas con los registros almacenados
     * en los gestores de entidades y operaciones turísticas.
     */
    private void actualizarTablas() {

        modeloClientes.setRowCount(0);
        modeloGuias.setRowCount(0);
        modeloColaboradores.setRowCount(0);
        modeloVehiculos.setRowCount(0);
        modeloPaquetes.setRowCount(0);
        modeloReservas.setRowCount(0);

        for (Registrable entidad : gestor.getEntidades()) {

            if (entidad instanceof Cliente) {

                Cliente cliente = (Cliente) entidad;

                modeloClientes.addRow(new Object[]{
                        cliente.getCodigoCliente(),
                        cliente.getRut(),
                        cliente.getNombre(),
                        cliente.getApellido(),
                        cliente.isClienteFrecuente() ? "Sí" : "No"
                });

            } else if (entidad instanceof GuiaTuristico) {

                GuiaTuristico guia = (GuiaTuristico) entidad;

                modeloGuias.addRow(new Object[]{
                        guia.getCodigoGuia(),
                        guia.getRut(),
                        guia.getNombre(),
                        guia.getApellido(),
                        guia.getEspecialidad(),
                        guia.getIdioma()
                });

            } else if (entidad instanceof ColaboradorExterno) {

                ColaboradorExterno colaborador =
                        (ColaboradorExterno) entidad;

                modeloColaboradores.addRow(new Object[]{
                        colaborador.getCodigoColaborador(),
                        colaborador.getRut(),
                        colaborador.getNombre(),
                        colaborador.getApellido(),
                        colaborador.getServicio(),
                        colaborador.getEmpresa()
                });

            } else if (entidad instanceof Vehiculo) {

                Vehiculo vehiculo = (Vehiculo) entidad;

                modeloVehiculos.addRow(new Object[]{
                        vehiculo.getPatente(),
                        vehiculo.getMarca(),
                        vehiculo.getModelo(),
                        vehiculo.getTipoVehiculo(),
                        vehiculo.getCapacidad()
                });
            }
        }

        for (PaqueteTuristico paquete :
                gestionTuristica.getPaquetes()) {

            modeloPaquetes.addRow(new Object[]{
                    paquete.getCodigo(),
                    paquete.getNombre(),
                    paquete.getPrecio(),
                    paquete.getCuposTotales(),
                    paquete.getCuposReservados(),
                    paquete.getCuposDisponibles()
            });
        }

        for (Reserva reserva :
                gestionTuristica.getReservas()) {

            modeloReservas.addRow(new Object[]{
                    reserva.getCodigo(),
                    reserva.getCliente().getNombre() + " "
                            + reserva.getCliente().getApellido(),
                    reserva.getPaquete().getNombre(),
                    reserva.getCantidadPasajeros(),
                    reserva.getFechaReserva(),
                    reserva.getTotal(),
                    reserva.getEstado()
            });
        }

        actualizarContador();
    }

    /**
     * Actualiza los contadores generales de la aplicación.
     */
    private void actualizarContador() {

        int[] cantidades = {modeloClientes.getRowCount(), modeloGuias.getRowCount(),
                modeloColaboradores.getRowCount(), modeloVehiculos.getRowCount(),
                modeloPaquetes.getRowCount(), modeloReservas.getRowCount()};
        for (int i = 0; i < cantidades.length; i++) {
            indicadores[i].setText(String.valueOf(cantidades[i]));
        }
        contador.setText("Sistema operativo");
    }

    /**
     * Abre el formulario correspondiente
     * a la pestaña seleccionada.
     */
    private void registrarEntidad() {

        FormularioRegistro formulario =
                new FormularioRegistro(gestor, this);

        FormularioTuristico formularioTuristico =
                new FormularioTuristico(
                        gestor, gestionTuristica, this);

        boolean registrado = false;

        switch (pestanas.getSelectedIndex()) {

            case 0:

                registrado =
                        formulario.mostrarFormulario("Cliente");
                break;

            case 1:

                registrado =
                        formulario.mostrarFormulario("Guía turístico");
                break;

            case 2:

                registrado =
                        formulario.mostrarFormulario("Colaborador");
                break;

            case 3:

                registrado =
                        formulario.mostrarFormulario("Vehículo");
                break;

            case 4:

                registrado =
                        formularioTuristico.registrarPaquete();
                break;

            case 5:

                registrado =
                        formularioTuristico.registrarReserva();
                break;
        }

        if (registrado) {

            actualizarTablas();
        }
    }

    /**
     * Permite agregar o consultar las actividades
     * del paquete turístico seleccionado.
     *
     * @param tabla Tabla de paquetes turísticos.
     * @param agregar Indica si se agregará una actividad.
     */
    private void gestionarItinerario(JTable tabla,
                                     boolean agregar) {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes seleccionar un paquete turístico.",
                    "Selección requerida",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);

        String codigo = modeloPaquetes
                .getValueAt(filaModelo, 0).toString();

        FormularioTuristico formulario =
                new FormularioTuristico(
                        gestor, gestionTuristica, this);

        if (agregar) {

            if (formulario.registrarItinerario(codigo)) {

                actualizarTablas();
            }

        } else {

            formulario.mostrarItinerario(codigo);
        }
    }

    /**
     * Cancela la reserva seleccionada en la tabla.
     */
    private void cancelarReservaSeleccionada(JTable tabla) {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes seleccionar una reserva.",
                    "Selección requerida",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);

        String codigo = modeloReservas
                .getValueAt(filaModelo, 0).toString();

        FormularioTuristico formulario =
                new FormularioTuristico(
                        gestor, gestionTuristica, this);

        if (formulario.cancelarReserva(codigo)) {

            actualizarTablas();
        }
    }
    /** Crea una tarjeta de indicador. */
    private JPanel crearTarjeta(String nombre, int indice) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 4));
        tarjeta.setBackground(Estilos.BLANCO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, Estilos.AZUL),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        JLabel etiqueta = new JLabel(nombre);
        etiqueta.setFont(Estilos.FUENTE_NORMAL);
        etiqueta.setForeground(Estilos.TEXTO_SECUNDARIO);
        indicadores[indice] = new JLabel("0");
        indicadores[indice].setFont(Estilos.FUENTE_CONTADOR);
        indicadores[indice].setForeground(Estilos.AZUL_OSCURO);
        tarjeta.add(etiqueta, BorderLayout.NORTH);
        tarjeta.add(indicadores[indice], BorderLayout.CENTER);
        return tarjeta;
    }

    /** Crea un botón con el estilo institucional. */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(Estilos.FUENTE_NEGRITA);
        boton.setBackground(color);
        boton.setForeground(Estilos.BLANCO);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        FontMetrics fm = boton.getFontMetrics(boton.getFont());
        Insets margen = boton.getInsets();
        boton.setPreferredSize(new Dimension(
                fm.stringWidth(texto) + margen.left + margen.right + 24,
                Math.max(38, fm.getHeight() + margen.top + margen.bottom + 8)));
        boton.setToolTipText(texto);
        return boton;
    }
}
