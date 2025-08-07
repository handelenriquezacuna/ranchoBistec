package com.rancho.vista;

import com.rancho.cliente.ClienteRancho;
import com.rancho.modelo.Animal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;

// Clase para la ventana de listar animales
public class VentanaListarAnimales extends JDialog {
    // Constante de serialización
    private static final long serialVersionUID = 1L;
    // Atributos
    private ClienteRancho cliente;
    private JTable tablaAnimales;
    private DefaultTableModel modeloTabla;
    // Constructor
    public VentanaListarAnimales(Frame parent, ClienteRancho cliente) {
        super(parent, "Listar Animales", true);
        this.cliente = cliente;
        inicializarComponentes();
        configurarVentana();
        cargarAnimales();
    }
    // Metodo para inicializar los componentes de la ventana
    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelTabla = crearPanelTabla();
        JPanel panelBotones = crearPanelBotones();

        add(panelTabla, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    // Metodo para crear el panel de la tabla
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Lista de Animales"));

        String[] columnas = {
            "ID", "Identificación", "Raza", "Sexo", "Fecha Nac.", 
            "Peso (kg)", "Nombre", "Origen"
        };
        // Creamos el modelo de la tabla para la que se cargan los datos de los animales
        modeloTabla = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaAnimales = new JTable(modeloTabla);
        tablaAnimales.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaAnimales.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        tablaAnimales.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
        tablaAnimales.getColumnModel().getColumn(1).setPreferredWidth(100);  // Identificación
        tablaAnimales.getColumnModel().getColumn(2).setPreferredWidth(100);  // Raza
        tablaAnimales.getColumnModel().getColumn(3).setPreferredWidth(70);   // Sexo
        tablaAnimales.getColumnModel().getColumn(4).setPreferredWidth(90);   // Fecha Nac.
        tablaAnimales.getColumnModel().getColumn(5).setPreferredWidth(70);   // Peso
        tablaAnimales.getColumnModel().getColumn(6).setPreferredWidth(100);  // Nombre
        tablaAnimales.getColumnModel().getColumn(7).setPreferredWidth(100);  // Origen

        JScrollPane scroll = new JScrollPane(tablaAnimales);
        scroll.setPreferredSize(new Dimension(800, 400));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }
    // Metodo para crear el panel de botones
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnVerDetalle = new JButton("Ver Detalle");
        JButton btnCerrar = new JButton("Cerrar");

        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarAnimales();
            }
        });

        btnVerDetalle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verDetalleAnimal();
            }
        });

        btnCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        panel.add(btnActualizar);
        panel.add(btnVerDetalle);
        panel.add(btnCerrar);

        return panel;
    }
    // Metodo para configurar la ventana
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getOwner());
    }
    // Metodo para cargar los animales
    private void cargarAnimales() {
        try {
            List<Animal> animales = cliente.listarAnimales();
            
            modeloTabla.setRowCount(0);
            
            if (animales != null && !animales.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                
                for (Animal animal : animales) {
                    Object[] fila = new Object[8];
                    fila[0] = animal.getIdAnimal();
                    fila[1] = animal.getIdentificacion();
                    fila[2] = animal.getRaza();
                    fila[3] = animal.getSexo();
                    fila[4] = animal.getFechaNacimiento().format(formatter);
                    fila[5] = animal.getPesoNacimiento() != null ? 
                             String.format("%.2f", animal.getPesoNacimiento()) : "-";
                    fila[6] = animal.getNombre() != null && !animal.getNombre().isEmpty() ? 
                             animal.getNombre() : "-";
                    fila[7] = animal.isEsComprado() ? "Comprado" : "Nacido en rancho";
                    
                    modeloTabla.addRow(fila);
                }
                
                JOptionPane.showMessageDialog(this, 
                    "Se cargaron " + animales.size() + " animales", 
                    "Información", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No hay animales registrados", 
                    "Información", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error cargando los animales:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    // Metodo para ver el detalle de un animal
    private void verDetalleAnimal() {
        int filaSeleccionada = tablaAnimales.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Seleccione un animal de la lista", 
                "Información", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int id = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            VentanaBuscarAnimal ventanaDetalle = new VentanaBuscarAnimal(
                (Frame) getOwner(), cliente);
            ventanaDetalle.setVisible(true);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error mostrando detalle del animal:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}