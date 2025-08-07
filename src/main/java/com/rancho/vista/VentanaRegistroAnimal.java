package com.rancho.vista;

import com.rancho.cliente.ClienteRancho;
import com.rancho.modelo.Animal;
import com.rancho.modelo.Mensaje;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// Clase para la ventana de registro de animales
public class VentanaRegistroAnimal extends JDialog {
    // Constante para la serialización
    private static final long serialVersionUID = 1L;
    // Atributos
    private ClienteRancho cliente;
    private JTextField txtIdentificacion;
    private JTextField txtRaza;
    private JComboBox<String> cmbSexo;
    private JTextField txtFechaNacimiento;
    private JTextField txtPesoNacimiento;
    private JTextField txtNombre;
    private JTextField txtColorPelaje;
    private JTextArea txtNotas;
    private JRadioButton rbNacidoRancho;
    private JRadioButton rbComprado;
    private JTextField txtFechaCompra;
    private JTextField txtHatoOrigen;
    private JTextField txtFotografia;
    // Constructor
    public VentanaRegistroAnimal(Frame parent, ClienteRancho cliente) {
        super(parent, "Registrar Animal", true);
        this.cliente = cliente;
        inicializarComponentes();
        configurarEventos();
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
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Animal"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Identificación *:"), gbc);
        gbc.gridx = 1; 
        txtIdentificacion = new JTextField(20);
        panel.add(txtIdentificacion, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Raza *:"), gbc);
        gbc.gridx = 1;
        txtRaza = new JTextField(20);
        panel.add(txtRaza, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Sexo *:"), gbc);
        gbc.gridx = 1;
        cmbSexo = new JComboBox<>(new String[]{"Macho", "Hembra"});
        panel.add(cmbSexo, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Fecha Nacimiento * (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        txtFechaNacimiento = new JTextField(20);
        panel.add(txtFechaNacimiento, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Peso Nacimiento (kg):"), gbc);
        gbc.gridx = 1;
        txtPesoNacimiento = new JTextField(20);
        panel.add(txtPesoNacimiento, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(20);
        panel.add(txtNombre, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Color Pelaje:"), gbc);
        gbc.gridx = 1;
        txtColorPelaje = new JTextField(20);
        panel.add(txtColorPelaje, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Notas:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        txtNotas = new JTextArea(3, 20);
        txtNotas.setLineWrap(true);
        txtNotas.setWrapStyleWord(true);
        JScrollPane scrollNotas = new JScrollPane(txtNotas);
        panel.add(scrollNotas, gbc);

        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        fila++;
        gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 2;
        panel.add(new JLabel("Origen del Animal:"), gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        rbNacidoRancho = new JRadioButton("Nacido en el rancho", true);
        panel.add(rbNacidoRancho, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        rbComprado = new JRadioButton("Comprado");
        panel.add(rbComprado, gbc);

        ButtonGroup grupOrigen = new ButtonGroup();
        grupOrigen.add(rbNacidoRancho);
        grupOrigen.add(rbComprado);

        gbc.gridwidth = 1;

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Fecha Compra (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        txtFechaCompra = new JTextField(20);
        txtFechaCompra.setEnabled(false);
        panel.add(txtFechaCompra, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Hato Origen:"), gbc);
        gbc.gridx = 1;
        txtHatoOrigen = new JTextField(20);
        txtHatoOrigen.setEnabled(false);
        panel.add(txtHatoOrigen, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Fotografía (ruta):"), gbc);
        gbc.gridx = 1;
        txtFotografia = new JTextField(20);
        panel.add(txtFotografia, gbc);

        return panel;
    }
    // Metodo para crear el panel de botones
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardarAnimal());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnCancelar.addActionListener(e -> dispose());

        panel.add(btnGuardar);
        panel.add(btnLimpiar);
        panel.add(btnCancelar);

        return panel;
    }
    // Metodo para configurar los eventos
    private void configurarEventos() {
        rbNacidoRancho.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtFechaCompra.setEnabled(false);
                txtHatoOrigen.setEnabled(false);
                txtFechaCompra.setText("");
                txtHatoOrigen.setText("");
            }
        });

        rbComprado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtFechaCompra.setEnabled(true);
                txtHatoOrigen.setEnabled(true);
            }
        });
    }
    // Metodo para configurar la ventana
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getOwner());
        setResizable(false);
    }
    // Metodo para guardar el animal
    private void guardarAnimal() {
        try {
            if (!validarFormulario()) {
                return;
            }

            Animal animal = crearAnimalDesdeFormulario();
            Mensaje respuesta = cliente.registrarAnimal(animal);

            if (respuesta.isExitoso()) {
                JOptionPane.showMessageDialog(this, 
                    "Animal registrado exitosamente", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error registrando animal:\n" + respuesta.getMensaje(), 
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
    // Metodo para validar el formulario
    private boolean validarFormulario() {
        if (txtIdentificacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La identificación es obligatoria", "Error", JOptionPane.ERROR_MESSAGE);
            txtIdentificacion.requestFocus();
            return false;
        }

        if (txtRaza.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La raza es obligatoria", "Error", JOptionPane.ERROR_MESSAGE);
            txtRaza.requestFocus();
            return false;
        }

        if (txtFechaNacimiento.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La fecha de nacimiento es obligatoria", "Error", JOptionPane.ERROR_MESSAGE);
            txtFechaNacimiento.requestFocus();
            return false;
        }

        try {
            LocalDate.parse(txtFechaNacimiento.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Formato de fecha de nacimiento inválido (dd/MM/yyyy)", "Error", JOptionPane.ERROR_MESSAGE);
            txtFechaNacimiento.requestFocus();
            return false;
        }

        if (rbComprado.isSelected() && txtFechaCompra.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La fecha de compra es obligatoria para animales comprados", "Error", JOptionPane.ERROR_MESSAGE);
            txtFechaCompra.requestFocus();
            return false;
        }

        if (rbComprado.isSelected() && !txtFechaCompra.getText().trim().isEmpty()) {
            try {
                LocalDate.parse(txtFechaCompra.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Formato de fecha de compra inválido (dd/MM/yyyy)", "Error", JOptionPane.ERROR_MESSAGE);
                txtFechaCompra.requestFocus();
                return false;
            }
        }

        return true;
    }
    // Metodo para crear el animal desde el formulario
    private Animal crearAnimalDesdeFormulario() {
        Animal animal = new Animal();

        animal.setIdentificacion(txtIdentificacion.getText().trim());
        animal.setRaza(txtRaza.getText().trim());
        animal.setSexo((String) cmbSexo.getSelectedItem());
        
        LocalDate fechaNacimiento = LocalDate.parse(txtFechaNacimiento.getText().trim(), 
                                                   DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        animal.setFechaNacimiento(fechaNacimiento);

        if (!txtPesoNacimiento.getText().trim().isEmpty()) {
            try {
                double peso = Double.parseDouble(txtPesoNacimiento.getText().trim());
                animal.setPesoNacimiento(peso);
            } catch (NumberFormatException e) {
            }
        }

        animal.setNombre(txtNombre.getText().trim().isEmpty() ? null : txtNombre.getText().trim());
        animal.setColorPelaje(txtColorPelaje.getText().trim().isEmpty() ? null : txtColorPelaje.getText().trim());
        animal.setNotas(txtNotas.getText().trim().isEmpty() ? null : txtNotas.getText().trim());
        animal.setEsComprado(rbComprado.isSelected());

        if (rbComprado.isSelected()) {
            if (!txtFechaCompra.getText().trim().isEmpty()) {
                LocalDate fechaCompra = LocalDate.parse(txtFechaCompra.getText().trim(), 
                                                       DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                animal.setFechaCompra(fechaCompra);
            }
            animal.setHatoOrigen(txtHatoOrigen.getText().trim().isEmpty() ? null : txtHatoOrigen.getText().trim());
        }

        animal.setFotografia(txtFotografia.getText().trim().isEmpty() ? null : txtFotografia.getText().trim());

        return animal;
    }
    // Metodo para limpiar el formulario
    private void limpiarFormulario() {
        txtIdentificacion.setText("");
        txtRaza.setText("");
        cmbSexo.setSelectedIndex(0);
        txtFechaNacimiento.setText("");
        txtPesoNacimiento.setText("");
        txtNombre.setText("");
        txtColorPelaje.setText("");
        txtNotas.setText("");
        rbNacidoRancho.setSelected(true);
        txtFechaCompra.setText("");
        txtFechaCompra.setEnabled(false);
        txtHatoOrigen.setText("");
        txtHatoOrigen.setEnabled(false);
        txtFotografia.setText("");
        txtIdentificacion.requestFocus();
    }
}