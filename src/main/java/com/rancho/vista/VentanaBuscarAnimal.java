package com.rancho.vista;

import com.rancho.cliente.ClienteRancho;
import com.rancho.modelo.Animal;
import com.rancho.modelo.Mensaje;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
// Clase para la ventana de búqueda de animales
public class VentanaBuscarAnimal extends JDialog {
    // Constante para la serialización
    private static final long serialVersionUID = 1L;
    // Atributos de la ventana
    private ClienteRancho cliente;
    private JTextField txtCriterio;
    private JRadioButton rbPorId;
    private JRadioButton rbPorIdentificacion;
    private JTextArea txtResultado;
    // Constructor de la ventana
    public VentanaBuscarAnimal(Frame parent, ClienteRancho cliente) {
        super(parent, "Buscar Animal", true);
        this.cliente = cliente;
        inicializarComponentes();
        configurarVentana();
    }

    // Metodo para inicializar los componentes de la ventana
    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelBusqueda = crearPanelBusqueda();
        JPanel panelResultado = crearPanelResultado();
        JPanel panelBotones = crearPanelBotones();

        add(panelBusqueda, BorderLayout.NORTH);
        add(panelResultado, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    // Metodo para crear el panel de busqueda
    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Criterio de Búsqueda"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(new JLabel("Buscar por:"), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        rbPorId = new JRadioButton("ID", true);
        panel.add(rbPorId, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        rbPorIdentificacion = new JRadioButton("Identificación");
        panel.add(rbPorIdentificacion, gbc);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbPorId);
        grupo.add(rbPorIdentificacion);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Valor:"), gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        txtCriterio = new JTextField(20);
        panel.add(txtCriterio, gbc);

        return panel;
    }
    // Metodo para crear el panel de resultados
    private JPanel crearPanelResultado() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Resultado"));

        txtResultado = new JTextArea(15, 50);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Courier New", Font.PLAIN, 12));
        txtResultado.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(txtResultado);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }
    // Metodo para crear el panel de botones
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton btnBuscar = new JButton("Buscar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");
        // Acciones de buscar, limpiar y cerrar
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAnimal();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });

        btnCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        panel.add(btnBuscar);
        panel.add(btnLimpiar);
        panel.add(btnCerrar);

        return panel;
    }
    // Metodo para configurar la ventana
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getOwner());
    }
    // Metodo para buscar un animal
    private void buscarAnimal() {
        String criterio = txtCriterio.getText().trim();
        
        if (criterio.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Debe ingresar un valor para buscar", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Mensaje respuesta;

            if (rbPorId.isSelected()) {
                try {
                    int id = Integer.parseInt(criterio);
                    respuesta = cliente.buscarAnimalPorId(id);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, 
                        "El ID debe ser un número entero", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                respuesta = cliente.buscarAnimalPorIdentificacion(criterio);
            }

            if (respuesta.isExitoso()) {
                Animal animal = (Animal) respuesta.getDatos();
                mostrarInformacionAnimal(animal);
            } else {
                txtResultado.setText("Animal no encontrado.\n\n" + respuesta.getMensaje());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error durante la búsqueda:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    // Metodo para mostrar la informacion de un animal
    private void mostrarInformacionAnimal(Animal animal) {
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Informacion del animal
        sb.append("INFORMACION DEL ANIMAL \n\n");
        sb.append("ID: ").append(animal.getIdAnimal()).append("\n");
        sb.append("Identificacion: ").append(animal.getIdentificacion()).append("\n");
        sb.append("Raza: ").append(animal.getRaza()).append("\n");
        sb.append("Sexo: ").append(animal.getSexo()).append("\n");
        sb.append("Fecha Nacimiento: ").append(animal.getFechaNacimiento().format(formatter)).append("\n");
        // Informacion adicional
        if (animal.getPesoNacimiento() != null) {
            sb.append("Peso Nacimiento: ").append(animal.getPesoNacimiento()).append(" kg\n");
        }
        
        if (animal.getNombre() != null && !animal.getNombre().isEmpty()) {
            sb.append("Nombre: ").append(animal.getNombre()).append("\n");
        }
        
        if (animal.getColorPelaje() != null && !animal.getColorPelaje().isEmpty()) {
            sb.append("Color Pelaje: ").append(animal.getColorPelaje()).append("\n");
        }
        
        sb.append("Origen: ").append(animal.isEsComprado() ? "Comprado" : "Nacido en rancho").append("\n");
        // Informacion de compra
        if (animal.isEsComprado()) {
            if (animal.getFechaCompra() != null) {
                sb.append("Fecha Compra: ").append(animal.getFechaCompra().format(formatter)).append("\n");
            }
            if (animal.getHatoOrigen() != null && !animal.getHatoOrigen().isEmpty()) {
                sb.append("Hato Origen: ").append(animal.getHatoOrigen()).append("\n");
            }
        }
        // Informacion de venta
        if (animal.getFotografia() != null && !animal.getFotografia().isEmpty()) {
            sb.append("Fotografía: ").append(animal.getFotografia()).append("\n");
        }
        
        if (animal.getNotas() != null && !animal.getNotas().isEmpty()) {
            sb.append("\nNotas:\n").append(animal.getNotas()).append("\n");
        }
        // Informacion de eventos
        sb.append("\n=== EVENTOS ASOCIADOS ===\n");
        if (animal.getEventos() != null && !animal.getEventos().isEmpty()) {
            animal.getEventos().forEach(evento -> {
                sb.append("- ").append(evento.getTipoEvento().getDescripcion())
                  .append(" (").append(evento.getFechaEvento().format(formatter)).append(")\n");
                if (evento.getEstado() != null) {
                    sb.append("  Estado: ").append(evento.getEstado()).append("\n");
                }
                if (evento.getDetalles() != null && !evento.getDetalles().isEmpty()) {
                    sb.append("  Detalles: ").append(evento.getDetalles()).append("\n");
                }
                sb.append("\n");
            });
        } else {
            sb.append("No hay eventos registrados para este animal.\n");
        }

        txtResultado.setText(sb.toString());
        txtResultado.setCaretPosition(0);
    }
    // Metodo para limpiar el formulario
    private void limpiarFormulario() {
        txtCriterio.setText("");
        txtResultado.setText("");
        rbPorId.setSelected(true);
        txtCriterio.requestFocus();
    }
}