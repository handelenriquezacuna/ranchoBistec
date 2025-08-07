package com.rancho.vista;

import com.rancho.cliente.ClienteRancho;
import com.rancho.modelo.Animal;
import com.rancho.modelo.Evento;
import com.rancho.modelo.Mensaje;
import com.rancho.modelo.TipoEvento;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

// Clase para la ventana de registro de eventos
public class VentanaRegistroEvento extends JDialog {
    // Constante para la serializacion
    private static final long serialVersionUID = 1L;
    // Atributos
    private ClienteRancho cliente;
    private JComboBox<String> cmbIdentificacionAnimal;
    private JComboBox<TipoEvento> cmbTipoEvento;
    private JTextField txtFechaEvento;
    private JTextField txtEstado;
    private JTextArea txtDetalles;
    private int idAnimalSeleccionado = -1;
    // Constructor
    public VentanaRegistroEvento(Frame parent, ClienteRancho cliente) {
        super(parent, "Registrar Evento", true);
        this.cliente = cliente;
        inicializarComponentes();
        cargarAnimales();
        configurarVentana();
    }

    // Metodo para inicializar los componentes
    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelFormulario = crearPanelFormulario();
        JPanel panelBotones = crearPanelBotones();

        add(panelFormulario, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    // Metodo para crear el panel de formulario
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Evento"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Animal *:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        cmbIdentificacionAnimal = new JComboBox<>();
        cmbIdentificacionAnimal.setPreferredSize(new Dimension(300, 25));
        panel.add(cmbIdentificacionAnimal, gbc);

        gbc.fill = GridBagConstraints.NONE;
        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Tipo de Evento *:"), gbc);
        gbc.gridx = 1;
        cmbTipoEvento = new JComboBox<>(TipoEvento.values());
        panel.add(cmbTipoEvento, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Fecha Evento * (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        txtFechaEvento = new JTextField(20);
        txtFechaEvento.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        panel.add(txtFechaEvento, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        txtEstado = new JTextField(20);
        panel.add(txtEstado, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Detalles:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        txtDetalles = new JTextArea(5, 20);
        txtDetalles.setLineWrap(true);
        txtDetalles.setWrapStyleWord(true);
        JScrollPane scrollDetalles = new JScrollPane(txtDetalles);
        panel.add(scrollDetalles, gbc);

        return panel;
    }
    // Metodo para crear el panel de botones
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarEvento();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        panel.add(btnGuardar);
        panel.add(btnLimpiar);
        panel.add(btnCancelar);

        return panel;
    }
    // Metodo para configurar la ventana
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getOwner());
        setResizable(false);
    }
    // Metodo para cargar los animales
    private void cargarAnimales() {
        try {
            List<Animal> animales = cliente.listarAnimales();
            
            cmbIdentificacionAnimal.removeAllItems();
            cmbIdentificacionAnimal.addItem("Seleccione un animal...");
            
            if (animales != null && !animales.isEmpty()) {
                for (Animal animal : animales) {
                    String item = animal.getIdentificacion() + " - " + 
                                 animal.getRaza() + " (" + 
                                 (animal.getNombre() != null ? animal.getNombre() : "Sin nombre") + ")";
                    cmbIdentificacionAnimal.addItem(item);
                }
                
                cmbIdentificacionAnimal.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        int indice = cmbIdentificacionAnimal.getSelectedIndex();
                        if (indice > 0) {
                            Animal animalSeleccionado = animales.get(indice - 1);
                            idAnimalSeleccionado = animalSeleccionado.getIdAnimal();
                        } else {
                            idAnimalSeleccionado = -1;
                        }
                    }
                });
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error cargando la lista de animales:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    // Metodo para guardar el evento
    private void guardarEvento() {
        try {
            if (!validarFormulario()) {
                return;
            }

            Evento evento = crearEventoDesdeFormulario();
            Mensaje respuesta = cliente.registrarEvento(evento);

            if (respuesta.isExitoso()) {
                JOptionPane.showMessageDialog(this, 
                    "Evento registrado exitosamente", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error registrando evento:\n" + respuesta.getMensaje(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error inesperado:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    //  Metodo para validar el formulario
    private boolean validarFormulario() {
        if (cmbIdentificacionAnimal.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, 
                "Debe seleccionar un animal", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            cmbIdentificacionAnimal.requestFocus();
            return false;
        }

        if (txtFechaEvento.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "La fecha del evento es obligatoria", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            txtFechaEvento.requestFocus();
            return false;
        }

        try {
            LocalDate.parse(txtFechaEvento.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, 
                "Formato de fecha inválido (dd/MM/yyyy)", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            txtFechaEvento.requestFocus();
            return false;
        }

        return true;
    }
    // Metodo para crear el evento desde el formulario
    private Evento crearEventoDesdeFormulario() {
        Evento evento = new Evento();

        evento.setIdAnimal(idAnimalSeleccionado);
        evento.setTipoEvento((TipoEvento) cmbTipoEvento.getSelectedItem());
        
        LocalDate fechaEvento = LocalDate.parse(txtFechaEvento.getText().trim(), 
                                               DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        evento.setFechaEvento(fechaEvento);
        
        evento.setEstado(txtEstado.getText().trim().isEmpty() ? null : txtEstado.getText().trim());
        evento.setDetalles(txtDetalles.getText().trim().isEmpty() ? null : txtDetalles.getText().trim());

        return evento;
    }
    // Metodo para limpiar el formulario
    private void limpiarFormulario() {
        cmbIdentificacionAnimal.setSelectedIndex(0);
        cmbTipoEvento.setSelectedIndex(0);
        txtFechaEvento.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txtEstado.setText("");
        txtDetalles.setText("");
        idAnimalSeleccionado = -1;
        cmbIdentificacionAnimal.requestFocus();
    }
}