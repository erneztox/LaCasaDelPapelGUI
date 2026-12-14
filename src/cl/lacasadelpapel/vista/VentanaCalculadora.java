package cl.lacasadelpapel.vista;

import cl.lacasadelpapel.modelo.Caja;
import cl.lacasadelpapel.modelo.Cilindro;
import cl.lacasadelpapel.modelo.Esfera;
import cl.lacasadelpapel.modelo.FiguraGeometrica;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ItemEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Locale;

/**
 * Ventana principal Swing para el cálculo de volumen y superficie de productos
 * geométricos en la tienda online "La casa del papel".
 */
public class VentanaCalculadora extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final Color COLOR_PRIMARIO = new Color(15, 61, 94);
    private static final Color COLOR_ACENTO = new Color(0, 122, 135);
    private static final Color COLOR_FONDO = new Color(248, 250, 252);
    private static final Color COLOR_FOCO = new Color(224, 242, 254);

    private final JComboBox<String> comboFigura;
    private final CardLayout cardLayout;
    private final JPanel panelTarjetas;

    private final JTextField txtCajaLongitud;
    private final JTextField txtCajaAnchura;
    private final JTextField txtCajaAltura;

    private final JTextField txtCilindroRadio;
    private final JTextField txtCilindroAltura;

    private final JTextField txtEsferaRadio;

    private final JButton btnCalcular;
    private final JButton btnLimpiar;
    private final JButton btnSalir;

    private final JLabel lblFormula;
    private final JLabel lblVolumenValor;
    private final JLabel lblSuperficieValor;
    private final JLabel lblEstado;
    private final JTextArea txtHistorial;

    public VentanaCalculadora() {
        super("La casa del papel - Calculadora Geométrica de Productos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(680, 560));
        setSize(760, 630);
        setLocationRelativeTo(null);

        JPanel panelRaiz = new JPanel(new BorderLayout(12, 12));
        panelRaiz.setBackground(COLOR_FONDO);
        panelRaiz.setBorder(new EmptyBorder(14, 16, 12, 16));
        setContentPane(panelRaiz);

        // 1. Encabezado superior (BorderLayout.NORTH)
        JPanel panelEncabezado = new JPanel(new BorderLayout(4, 4));
        panelEncabezado.setBackground(COLOR_PRIMARIO);
        panelEncabezado.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel lblTitulo = new JLabel("LA CASA DEL PAPEL: CALCULADORA DE VOLUMEN Y SUPERFICIE");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel lblSubtitulo = new JLabel("Seleccione el producto, ingrese sus dimensiones en centímetros (cm) y presione Calcular o Enter.");
        lblSubtitulo.setForeground(new Color(217, 226, 236));
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        panelEncabezado.add(lblTitulo, BorderLayout.NORTH);
        panelEncabezado.add(lblSubtitulo, BorderLayout.SOUTH);
        panelRaiz.add(panelEncabezado, BorderLayout.NORTH);

        // 2. Panel central (Selector + Entradas dinámicas + Resultados)
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.setOpaque(false);

        // Panel superior del centro: selector de figura y fórmula
        JPanel panelSelector = new JPanel(new BorderLayout(10, 6));
        panelSelector.setBackground(Color.WHITE);
        panelSelector.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)),
                new EmptyBorder(10, 12, 10, 12)));

        JPanel filaCombo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filaCombo.setOpaque(false);
        JLabel lblTipo = new JLabel("Tipo de producto:");
        lblTipo.setFont(new Font("SansSerif", Font.BOLD, 13));
        comboFigura = new JComboBox<>(new String[]{"Caja", "Cilindro", "Esfera"});
        comboFigura.setFont(new Font("SansSerif", Font.PLAIN, 13));
        comboFigura.setPreferredSize(new Dimension(180, 28));
        filaCombo.add(lblTipo);
        filaCombo.add(comboFigura);

        lblFormula = new JLabel("Fórmulas Caja: V = l × w × h   |   A = 2(lw + lh + wh)");
        lblFormula.setFont(new Font("SansSerif", Font.ITALIC, 12));
        lblFormula.setForeground(COLOR_ACENTO);

        panelSelector.add(filaCombo, BorderLayout.WEST);
        panelSelector.add(lblFormula, BorderLayout.EAST);

        // Panel de campos con CardLayout
        cardLayout = new CardLayout();
        panelTarjetas = new JPanel(cardLayout);
        panelTarjetas.setBackground(Color.WHITE);
        panelTarjetas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Dimensiones del producto (cm)"),
                new EmptyBorder(8, 12, 8, 12)));

        txtCajaLongitud = crearCampoNumerico("Longitud de la caja en cm (ej. 30.5)");
        txtCajaAnchura = crearCampoNumerico("Anchura de la caja en cm (ej. 20)");
        txtCajaAltura = crearCampoNumerico("Altura de la caja en cm (ej. 15)");
        panelTarjetas.add(crearPanelCampos(
                new String[]{"Longitud (cm):", "Anchura (cm):", "Altura (cm):"},
                new JTextField[]{txtCajaLongitud, txtCajaAnchura, txtCajaAltura}), "Caja");

        txtCilindroRadio = crearCampoNumerico("Radio de la base del cilindro en cm (ej. 8)");
        txtCilindroAltura = crearCampoNumerico("Altura del cilindro en cm (ej. 25)");
        panelTarjetas.add(crearPanelCampos(
                new String[]{"Radio (cm):", "Altura (cm):"},
                new JTextField[]{txtCilindroRadio, txtCilindroAltura}), "Cilindro");

        txtEsferaRadio = crearCampoNumerico("Radio de la esfera en cm (ej. 10)");
        panelTarjetas.add(crearPanelCampos(
                new String[]{"Radio (cm):"},
                new JTextField[]{txtEsferaRadio}), "Esfera");

        // Panel de botones (FlowLayout)
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 6));
        panelBotones.setOpaque(false);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBackground(COLOR_ACENTO);
        btnCalcular.setForeground(Color.WHITE);
        btnCalcular.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCalcular.setFocusPainted(false);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("SansSerif", Font.PLAIN, 13));

        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("SansSerif", Font.PLAIN, 13));

        panelBotones.add(btnCalcular);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnSalir);

        JPanel panelEntradaYBotones = new JPanel(new BorderLayout(8, 8));
        panelEntradaYBotones.setOpaque(false);
        panelEntradaYBotones.add(panelSelector, BorderLayout.NORTH);
        panelEntradaYBotones.add(panelTarjetas, BorderLayout.CENTER);
        panelEntradaYBotones.add(panelBotones, BorderLayout.SOUTH);

        // Panel de resultados e historial
        JPanel panelResultados = new JPanel(new BorderLayout(8, 8));
        panelResultados.setOpaque(false);

        JPanel panelTarjetasResultado = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 10));
        panelTarjetasResultado.setBackground(Color.WHITE);
        panelTarjetasResultado.setBorder(BorderFactory.createTitledBorder("Resultados del cálculo"));

        lblVolumenValor = new JLabel("Volumen: — cm³");
        lblVolumenValor.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblVolumenValor.setForeground(COLOR_PRIMARIO);

        lblSuperficieValor = new JLabel("Superficie: — cm²");
        lblSuperficieValor.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblSuperficieValor.setForeground(COLOR_ACENTO);

        panelTarjetasResultado.add(lblVolumenValor);
        panelTarjetasResultado.add(lblSuperficieValor);

        txtHistorial = new JTextArea(6, 40);
        txtHistorial.setEditable(false);
        txtHistorial.setFont(new Font("Monospaced", Font.PLAIN, 11));
        txtHistorial.setLineWrap(true);
        txtHistorial.setWrapStyleWord(true);
        txtHistorial.setBorder(new EmptyBorder(6, 8, 6, 8));
        JScrollPane scrollHistorial = new JScrollPane(txtHistorial);
        scrollHistorial.setBorder(BorderFactory.createTitledBorder("Historial de cálculos en la sesión"));

        panelResultados.add(panelTarjetasResultado, BorderLayout.NORTH);
        panelResultados.add(scrollHistorial, BorderLayout.CENTER);

        panelCentro.add(panelEntradaYBotones, BorderLayout.NORTH);
        panelCentro.add(panelResultados, BorderLayout.CENTER);
        panelRaiz.add(panelCentro, BorderLayout.CENTER);

        // 3. Barra de estado inferior (FocusEvent y mensajes)
        lblEstado = new JLabel("Listo. Seleccione un producto e ingrese sus medidas en cm.");
        lblEstado.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblEstado.setForeground(new Color(71, 85, 105));
        lblEstado.setBorder(new EmptyBorder(4, 2, 0, 2));
        panelRaiz.add(lblEstado, BorderLayout.SOUTH);

        registrarEventos();
    }

    private JPanel crearPanelCampos(String[] etiquetas, JTextField[] campos) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (int i = 0; i < etiquetas.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0.25;
            JLabel lbl = new JLabel(etiquetas[i]);
            lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
            panel.add(lbl, gbc);

            gbc.gridx = 1;
            gbc.weightx = 0.75;
            panel.add(campos[i], gbc);
        }
        return panel;
    }

    private JTextField crearCampoNumerico(String mensajeAyuda) {
        JTextField campo = new JTextField(16);
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                campo.setBackground(COLOR_FOCO);
                lblEstado.setText("Ayuda: " + mensajeAyuda);
            }

            @Override
            public void focusLost(FocusEvent e) {
                campo.setBackground(Color.WHITE);
            }
        });
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ejecutarCalculo();
                }
            }
        });
        return campo;
    }

    private void registrarEventos() {
        // ItemEvent en JComboBox para cambiar formulario dinámico y fórmula
        comboFigura.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String seleccionada = (String) e.getItem();
                cardLayout.show(panelTarjetas, seleccionada);
                actualizarFormula(seleccionada);
                lblEstado.setText("Producto seleccionado: " + seleccionada + ".");
            }
        });

        // ActionEvent en botones
        ActionListener listenerBotones = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object origen = e.getSource();
                if (origen == btnCalcular) {
                    ejecutarCalculo();
                } else if (origen == btnLimpiar) {
                    limpiarCampos();
                } else if (origen == btnSalir) {
                    dispose();
                }
            }
        };
        btnCalcular.addActionListener(listenerBotones);
        btnLimpiar.addActionListener(listenerBotones);
        btnSalir.addActionListener(listenerBotones);
    }

    private void actualizarFormula(String tipo) {
        switch (tipo) {
            case "Caja" -> lblFormula.setText("Fórmulas Caja: V = l × w × h   |   A = 2(lw + lh + wh)");
            case "Cilindro" -> lblFormula.setText("Fórmulas Cilindro: V = π × r² × h   |   A = 2πr(r + h)");
            case "Esfera" -> lblFormula.setText("Fórmulas Esfera: V = (4/3) × π × r³   |   A = 4πr²");
            default -> lblFormula.setText("");
        }
    }

    public FiguraGeometrica construirFiguraActual() {
        String tipo = (String) comboFigura.getSelectedItem();
        if ("Caja".equals(tipo)) {
            double l = parsearNumero(txtCajaLongitud.getText(), "Longitud");
            double w = parsearNumero(txtCajaAnchura.getText(), "Anchura");
            double h = parsearNumero(txtCajaAltura.getText(), "Altura");
            return new Caja(l, w, h);
        } else if ("Cilindro".equals(tipo)) {
            double r = parsearNumero(txtCilindroRadio.getText(), "Radio");
            double h = parsearNumero(txtCilindroAltura.getText(), "Altura");
            return new Cilindro(r, h);
        } else {
            double r = parsearNumero(txtEsferaRadio.getText(), "Radio");
            return new Esfera(r);
        }
    }

    private double parsearNumero(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar un valor para '" + campo + "'.");
        }
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("El campo '" + campo + "' debe contener un valor numérico válido.");
        }
    }

    public void ejecutarCalculo() {
        try {
            FiguraGeometrica figura = construirFiguraActual();
            double volumen = figura.calcularVolumen();
            double superficie = figura.calcularSuperficie();

            lblVolumenValor.setText(String.format(Locale.US, "Volumen: %.2f cm³", volumen));
            lblSuperficieValor.setText(String.format(Locale.US, "Superficie: %.2f cm²", superficie));

            String lineaHistorial = String.format(Locale.US,
                    "[%s] %s -> Volumen: %.2f cm³ | Superficie: %.2f cm²%n",
                    figura.getNombre(), figura.getDescripcionDimensiones(), volumen, superficie);
            txtHistorial.append(lineaHistorial);
            lblEstado.setText("Cálculo completado correctamente para " + figura.getNombre() + ".");
        } catch (IllegalArgumentException ex) {
            lblEstado.setText("Error de validación: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Datos inválidos", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void limpiarCampos() {
        txtCajaLongitud.setText("");
        txtCajaAnchura.setText("");
        txtCajaAltura.setText("");
        txtCilindroRadio.setText("");
        txtCilindroAltura.setText("");
        txtEsferaRadio.setText("");
        lblVolumenValor.setText("Volumen: — cm³");
        lblSuperficieValor.setText("Superficie: — cm²");
        lblEstado.setText("Campos limpiados. Listo para un nuevo cálculo.");
    }

    // Métodos auxiliares de acceso para pruebas automatizadas y captura
    public void seleccionarFigura(String nombreFigura) {
        comboFigura.setSelectedItem(nombreFigura);
    }

    public void setDatosCaja(String longitud, String anchura, String altura) {
        txtCajaLongitud.setText(longitud);
        txtCajaAnchura.setText(anchura);
        txtCajaAltura.setText(altura);
    }

    public void setDatosCilindro(String radio, String altura) {
        txtCilindroRadio.setText(radio);
        txtCilindroAltura.setText(altura);
    }

    public void setDatosEsfera(String radio) {
        txtEsferaRadio.setText(radio);
    }

    public String getTextoVolumen() {
        return lblVolumenValor.getText();
    }

    public String getTextoSuperficie() {
        return lblSuperficieValor.getText();
    }

    public String getTextoHistorial() {
        return txtHistorial.getText();
    }

    public JButton getBtnCalcular() {
        return btnCalcular;
    }

    public JButton getBtnLimpiar() {
        return btnLimpiar;
    }
}
