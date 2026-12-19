package ui;

import model.Itinerario;
import model.PaqueteTuristico;
import utiles.Estilos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Presenta las actividades de un paquete como una línea de tiempo.
 * La posición y longitud de cada barra representan su horario.
 *
 * @author Hxru
 */
public class PanelItinerario extends JPanel {

    private static final int CABECERA = 100;
    private static final int ALTO_FILA = 64;
    /** Ancho de la sección de nombres de actividades. */
    private final int izquierda;
    private static final int MARGEN = 24;
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("HH:mm");
    /** Código y nombre del paquete visualizado. */
    private final String nombre;
    /** Copia de las actividades ordenadas por hora de inicio. */
    private final ArrayList<Itinerario> actividades;
    /** Inicio de la escala horaria, en minutos desde medianoche. */
    private final int inicio;
    /** Término de la escala horaria, en minutos desde medianoche. */
    private final int termino;

    /**
     * Construye el gráfico para el paquete seleccionado.
     * @param paquete Paquete que contiene las actividades.
     */
    public PanelItinerario(PaqueteTuristico paquete) {
        nombre = paquete.getCodigo() + " - " + paquete.getNombre();
        actividades = paquete.getItinerarios();
        actividades.sort(Comparator.comparing(Itinerario::getHoraInicio));

        if (actividades.isEmpty()) {
            inicio = 0;
            termino = 60;
        } else {
            int primera = minutos(actividades.get(0).getHoraInicio());
            int ultima = actividades.stream()
                    .mapToInt(a -> minutos(a.getHoraTermino())).max().orElse(primera + 60);
            inicio = (primera / 60) * 60;
            termino = Math.max(inicio + 60, ((ultima + 59) / 60) * 60);
        }

        setBackground(Estilos.BLANCO);
        FontMetrics negrita = getFontMetrics(Estilos.FUENTE_NEGRITA);
        FontMetrics normal = getFontMetrics(Estilos.FUENTE_NORMAL);
        int anchoEtiquetas = 300;
        for (Itinerario actividad : actividades) {
            String guia = actividad.getResponsable() == null ? "Sin asignar"
                    : actividad.getResponsable().getNombre() + " "
                    + actividad.getResponsable().getApellido();
            anchoEtiquetas = Math.max(anchoEtiquetas,
                    negrita.stringWidth(actividad.getActividad()) + 40);
            anchoEtiquetas = Math.max(anchoEtiquetas,
                    normal.stringWidth("Guía: " + guia) + 40);
        }
        izquierda = anchoEtiquetas;
        int anchoTitulo = getFontMetrics(Estilos.FUENTE_TITULO.deriveFont(20f))
                .stringWidth(nombre) + 40;
        setPreferredSize(new Dimension(Math.max(anchoTitulo, izquierda + 540),
                Math.max(180, CABECERA + actividades.size() * ALTO_FILA + 20)));
        setToolTipText("Consulta los horarios de las actividades.");
    }

    /**
     * Dibuja la escala horaria y una barra por actividad.
     * @param grafico Contexto gráfico de Swing.
     */
    @Override
    protected void paintComponent(Graphics grafico) {
        super.paintComponent(grafico);
        Graphics2D g = (Graphics2D) grafico.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            g.setFont(Estilos.FUENTE_TITULO.deriveFont(20f));
            g.setColor(Estilos.AZUL_OSCURO);
            dibujarTexto(g, nombre, 16, 28, getWidth() - 32);
            g.setFont(Estilos.FUENTE_NORMAL);
            g.setColor(Estilos.TEXTO_SECUNDARIO);
            g.drawString(actividades.size() + (actividades.size() == 1
                    ? " actividad programada" : " actividades programadas"), 16, 51);

            if (actividades.isEmpty()) {
                g.setColor(Estilos.FONDO);
                g.fillRoundRect(16, 70, getWidth() - 32, 72, 12, 12);
                g.setColor(Estilos.TEXTO);
                g.drawString("No existen actividades registradas.", 32, 110);
                return;
            }

            int anchoGrafico = Math.max(1, getWidth() - izquierda - MARGEN);
            int fondo = CABECERA + actividades.size() * ALTO_FILA;
            int duracion = termino - inicio;

            g.setColor(Estilos.AZUL_OSCURO);
            g.setFont(Estilos.FUENTE_NEGRITA);
            g.drawString("Actividad / Guía", 16, 87);

            for (int i = 0; i < actividades.size(); i++) {
                int y = CABECERA + i * ALTO_FILA;
                g.setColor(i % 2 == 0 ? Estilos.FONDO : Estilos.BLANCO);
                g.fillRect(0, y, getWidth(), ALTO_FILA);
            }

            int paso = Math.max(60, ((duracion + 359) / 360) * 60);
            g.setFont(Estilos.FUENTE_NORMAL);
            for (int hora = inicio; hora <= termino; hora += paso) {
                dibujarMarca(g, hora, anchoGrafico, fondo);
            }
            if ((termino - inicio) % paso != 0) {
                // Evita que la última etiqueta se superponga con la anterior.
                int diferencia = (termino - inicio) % paso;
                if (diferencia * anchoGrafico / duracion >= 46) {
                    dibujarMarca(g, termino, anchoGrafico, fondo);
                }
            }

            for (int i = 0; i < actividades.size(); i++) {
                Itinerario actividad = actividades.get(i);
                int y = CABECERA + i * ALTO_FILA;
                g.setColor(Estilos.TEXTO);
                g.setFont(Estilos.FUENTE_NEGRITA);
                dibujarTexto(g, actividad.getActividad(), 16, y + 18, izquierda - 28);
                g.setFont(Estilos.FUENTE_NORMAL);
                g.setColor(Estilos.TEXTO_SECUNDARIO);
                String guia = actividad.getResponsable() == null ? "Sin asignar"
                        : actividad.getResponsable().getNombre() + " "
                        + actividad.getResponsable().getApellido();
                dibujarTexto(g, "Guía: " + guia, 16, y + 36, izquierda - 28);
                String horario = actividad.getHoraInicio().format(FORMATO)
                        + " – " + actividad.getHoraTermino().format(FORMATO);
                g.setColor(Estilos.AZUL_OSCURO);
                dibujarTexto(g, horario, 16, y + 53, izquierda - 28);

                int x1 = posicion(minutos(actividad.getHoraInicio()), anchoGrafico);
                int x2 = posicion(minutos(actividad.getHoraTermino()), anchoGrafico);
                int ancho = Math.max(1, x2 - x1);
                g.setColor(Estilos.VERDE);
                g.fillRoundRect(x1, y + 17, ancho, 30, Math.min(10, ancho), 10);
                g.setFont(Estilos.FUENTE_NEGRITA.deriveFont(12f));
                FontMetrics fm = g.getFontMetrics();
                if (ancho >= fm.stringWidth(horario) + 12) {
                    g.setColor(Estilos.BLANCO);
                    g.drawString(horario, x1 + (ancho - fm.stringWidth(horario)) / 2, y + 36);
                }
            }
        } finally {
            g.dispose();
        }
    }

    private void dibujarMarca(Graphics2D g, int hora, int ancho, int fondo) {
        int x = posicion(hora, ancho);
        g.setColor(Estilos.BORDE);
        g.drawLine(x, CABECERA - 4, x, fondo);
        String etiqueta = String.format("%02d:%02d", hora / 60, hora % 60);
        int mitad = g.getFontMetrics().stringWidth(etiqueta) / 2;
        g.setColor(Estilos.TEXTO_SECUNDARIO);
        g.drawString(etiqueta, x - mitad, 87);
    }

    private int posicion(int minuto, int ancho) {
        return izquierda + (int) Math.round(
                (minuto - inicio) * (double) ancho / (termino - inicio));
    }

    private static int minutos(LocalTime hora) {
        return hora.getHour() * 60 + hora.getMinute();
    }

    private static void dibujarTexto(Graphics2D g, String texto, int x, int y, int ancho) {
        if (texto == null) texto = "";
        FontMetrics fm = g.getFontMetrics();
        if (fm.stringWidth(texto) > ancho) {
            while (!texto.isEmpty() && fm.stringWidth(texto + "…") > ancho) {
                texto = texto.substring(0, texto.length() - 1);
            }
            texto += "…";
        }
        g.drawString(texto, x, y);
    }

    /**
     * Muestra el detalle completo de la actividad bajo el cursor.
     * @param evento Posición del cursor.
     * @return Detalle de la actividad o null.
     */
    @Override
    public String getToolTipText(MouseEvent evento) {
        if (evento.getY() < CABECERA) {
            return nombre;
        }
        int fila = (evento.getY() - CABECERA) / ALTO_FILA;
        return fila < actividades.size() ? actividades.get(fila).toString() : null;
    }
}
