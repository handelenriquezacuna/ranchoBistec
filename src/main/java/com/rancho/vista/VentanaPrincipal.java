package com.rancho.vista;

import com.rancho.cliente.ClienteRancho;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
// Clase para la ventana principal
public class VentanaPrincipal extends JFrame {
    // Constante para la serialización
    private static final long serialVersionUID = 1L;
    // Atributos de la clase
    private ClienteRancho cliente;
    private JLabel lblEstadoConexion;
    private JButton btnConectar;
    private JButton btnDesconectar;
    private JButton btnRegistrarAnimal;
    private JButton btnBuscarAnimal;
    private JButton btnListarAnimales;
    private JButton btnRegistrarEvento;
    private JButton btnHistorialEventos;
    // Constructor
    public VentanaPrincipal() {
        cliente = new ClienteRancho();
        inicializarComponentes();
        configurarEventos();
        configurarVentana();
    }
    // Metodo para inicializar los componentes de la ventana
    private void inicializarComponentes() {
        setTitle("Rancho El Buen Bistec - Sistema de Gestión de Ganado");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelSuperior = crearPanelSuperior();
        JPanel panelCentral = crearPanelCentral();
        JPanel panelInferior = crearPanelInferior();

        add(panelSuperior, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }
    // Metodo para crear el panel superior
    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Conexión al Servidor"));

        JPanel panelConexion = new JPanel(new FlowLayout());
        
        btnConectar = new JButton("Conectar");
        btnDesconectar = new JButton("Desconectar");
        lblEstadoConexion = new JLabel("Estado: Desconectado");
        
        btnDesconectar.setEnabled(false);
        lblEstadoConexion.setForeground(Color.RED);

        panelConexion.add(btnConectar);
        panelConexion.add(btnDesconectar);
        panelConexion.add(Box.createHorizontalStrut(20));
        panelConexion.add(lblEstadoConexion);

        panel.add(panelConexion, BorderLayout.CENTER);
        return panel;
    }
    // Metodo para crear el panel central
    private JPanel crearPanelCentral() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Operaciones del Sistema"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("Gestión de Ganado Bovino", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        btnRegistrarAnimal = new JButton("Registrar Animal");
        btnRegistrarAnimal.setPreferredSize(new Dimension(200, 40));
        btnRegistrarAnimal.setEnabled(false);
        panel.add(btnRegistrarAnimal, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        btnBuscarAnimal = new JButton("Buscar Animal");
        btnBuscarAnimal.setPreferredSize(new Dimension(200, 40));
        btnBuscarAnimal.setEnabled(false);
        panel.add(btnBuscarAnimal, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        btnListarAnimales = new JButton("Listar Animales");
        btnListarAnimales.setPreferredSize(new Dimension(200, 40));
        btnListarAnimales.setEnabled(false);
        panel.add(btnListarAnimales, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        btnRegistrarEvento = new JButton("Registrar Evento");
        btnRegistrarEvento.setPreferredSize(new Dimension(200, 40));
        btnRegistrarEvento.setEnabled(false);
        panel.add(btnRegistrarEvento, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        btnHistorialEventos = new JButton("Historial de Eventos");
        btnHistorialEventos.setPreferredSize(new Dimension(200, 40));
        btnHistorialEventos.setEnabled(false);
        panel.add(btnHistorialEventos, gbc);

        return panel;
    }
    // Metodo para crear el panel inferior
    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Información"));
        
        JLabel lblInfo = new JLabel("Rancho El Buen Bistec - Sistema de Gestion de Ganado");
        lblInfo.setFont(new Font("Arial", Font.ITALIC, 10));
        panel.add(lblInfo);
        
        return panel;
    }
    // Metodo para configurar los eventos
    private void configurarEventos() {
        btnConectar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conectarServidor();
            }
        });
        // Acciones de conectar y desconectar
        btnDesconectar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                desconectarServidor();
            }
        });
        // Acciones de registrar animal, buscar animal, listar animales, registrar evento y historial de eventos
        btnRegistrarAnimal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaRegistroAnimal();
            }
        });

        btnBuscarAnimal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaBuscarAnimal();
            }
        });

        btnListarAnimales.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaListarAnimales();
            }
        });

        btnRegistrarEvento.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaRegistroEvento();
            }
        });

        btnHistorialEventos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaHistorialEventos();
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cerrarAplicacion();
            }
        });
    }
    // Metodo para configurar la ventana
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }
    // Metodo para conectar al servidor
    private void conectarServidor() {
        if (cliente.conectar()) {
            lblEstadoConexion.setText("Estado: Conectado");
            lblEstadoConexion.setForeground(Color.GREEN);
            btnConectar.setEnabled(false);
            btnDesconectar.setEnabled(true);
            habilitarBotones(true);
            
            JOptionPane.showMessageDialog(this, 
                "Conectado al servidor exitosamente", 
                "Conexión", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, 
                "Error conectando al servidor.\nVerifique que el servidor esté ejecutándose.", 
                "Error de Conexión", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    // Metodo para desconectar del servidor
    private void desconectarServidor() {
        cliente.desconectar();
        lblEstadoConexion.setText("Estado: Desconectado");
        lblEstadoConexion.setForeground(Color.RED);
        btnConectar.setEnabled(true);
        btnDesconectar.setEnabled(false);
        habilitarBotones(false);
        
        JOptionPane.showMessageDialog(this, 
            "Desconectado del servidor", 
            "Desconexión", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    // Metodo para habilitar o deshabilitar los botones
    private void habilitarBotones(boolean habilitar) {
        btnRegistrarAnimal.setEnabled(habilitar);
        btnBuscarAnimal.setEnabled(habilitar);
        btnListarAnimales.setEnabled(habilitar);
        btnRegistrarEvento.setEnabled(habilitar);
        btnHistorialEventos.setEnabled(habilitar);
    }
    // Metodos para abrir las ventanas
    private void abrirVentanaRegistroAnimal() {
        VentanaRegistroAnimal ventana = new VentanaRegistroAnimal(this, cliente);
        ventana.setVisible(true);
    }
    // Metodos para abrir las ventanas
    private void abrirVentanaBuscarAnimal() {
        VentanaBuscarAnimal ventana = new VentanaBuscarAnimal(this, cliente);
        ventana.setVisible(true);
    }
    // Metodos para abrir las ventanas
    private void abrirVentanaListarAnimales() {
        VentanaListarAnimales ventana = new VentanaListarAnimales(this, cliente);
        ventana.setVisible(true);
    }
    // Metodos para abrir las ventanas de registro
    private void abrirVentanaRegistroEvento() {
        VentanaRegistroEvento ventana = new VentanaRegistroEvento(this, cliente);
        ventana.setVisible(true);
    }
    // Metodos para abrir las ventanas de historial de eventos
    private void abrirVentanaHistorialEventos() {
        VentanaHistorialEventos ventana = new VentanaHistorialEventos(this, cliente);
        ventana.setVisible(true);
    }
    // Metodo para cerrar la aplicacion
    private void cerrarAplicacion() {
        int opcion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro que desea salir de la aplicación?", 
            "Confirmar salida", 
            JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            if (cliente.isConectado()) {
                cliente.desconectar();
            }
            System.exit(0);
        }
    }
    // Metodo principal para iniciar la aplicacion se hizo en una sola clase para facilitar la corrida en Bash
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}