package com.rancho.vista;

import com.rancho.cliente.ClienteRancho;
import com.rancho.modelo.Animal;
import com.rancho.modelo.Evento;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;

// Clase para la ventana de historial de eventos
public class VentanaHistorialEventos extends JDialog {
    // Atributos de la clase
    private static final long serialVersionUID = 1L;
    private ClienteRancho cliente;
    private JComboBox<String> cmbFiltroAnimal;
    private JTable tablaEventos;
    private DefaultTableModel modeloTabla;
    private List<Animal> animales;
    // Constructor de la clase
    public VentanaHistorialEventos(Frame parent, ClienteRancho cliente) {
        super(parent, "Historial de Eventos", true);
        this.cliente = cliente;
        inicializarComponentes();
        cargarAnimales();
        configurarVentana();
        cargarEventos();
    }
    // Metodo para inicializar los componentes de la ventana
    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelFiltro = crearPanelFiltro();
        JPanel panelTabla = crearPanelTabla();
        JPanel panelBotones = crearPanelBotones();

        add(panelFiltro, BorderLayout.NORTH);
        add(panelTabla, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    // Metodo para crear el panel de filtros
    private JPanel crearPanelFiltro() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Filtros"));

        panel.add(new JLabel("Filtrar por Animal:"));
        
        cmbFiltroAnimal = new JComboBox<>();
        cmbFiltroAnimal.setPreferredSize(new Dimension(300, 25));
        panel.add(cmbFiltroAnimal);

        JButton btnFiltrar = new JButton("Filtrar");
        btnFiltrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarEventos();
            }
        });
        panel.add(btnFiltrar);

        return panel;
    }
    // Metodo para crear el panel de la tabla
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Historial de Eventos"));

        String[] columnas = {
            "ID", "Animal", "Tipo Evento", "Fecha", "Estado", "Detalles"
        };
        // Creamos el modelo de la tabla para la que se cargan los datos de los eventos
        modeloTabla = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEventos = new JTable(modeloTabla);
        tablaEventos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaEventos.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        tablaEventos.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
        tablaEventos.getColumnModel().getColumn(1).setPreferredWidth(150);  // Animal
        tablaEventos.getColumnModel().getColumn(2).setPreferredWidth(120);  // Tipo Evento
        tablaEventos.getColumnModel().getColumn(3).setPreferredWidth(100);  // Fecha
        tablaEventos.getColumnModel().getColumn(4).setPreferredWidth(100);  // Estado
        tablaEventos.getColumnModel().getColumn(5).setPreferredWidth(200);  // Detalles

        JScrollPane scroll = new JScrollPane(tablaEventos);
        scroll.setPreferredSize(new Dimension(900, 400));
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
                cargarEventos();
            }
        });

        btnVerDetalle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verDetalleEvento();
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
    // Metodo para configurar la ventana en el centro
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getOwner());
    }
    // Metodo para cargar la lista de animales
    private void cargarAnimales() {
        try {
            animales = cliente.listarAnimales();
            
            cmbFiltroAnimal.removeAllItems();
            cmbFiltroAnimal.addItem("Todos los animales");
            
            if (animales != null && !animales.isEmpty()) {
                for (Animal animal : animales) {
                    String item = animal.getIdentificacion() + " - " + animal.getRaza() +
                                 (animal.getNombre() != null ? " (" + animal.getNombre() + ")" : "");
                    cmbFiltroAnimal.addItem(item);
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error cargando la lista de animales:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    // Metodo para cargar la lista de eventos
    private void cargarEventos() {
        try {
            List<Evento> eventos;
            int indiceSeleccionado = cmbFiltroAnimal.getSelectedIndex();
            
            if (indiceSeleccionado == 0) {
                eventos = cliente.listarEventos();
            } else {
                Animal animalSeleccionado = animales.get(indiceSeleccionado - 1);
                eventos = cliente.buscarEventosPorAnimal(animalSeleccionado.getIdAnimal());
            }
            
            modeloTabla.setRowCount(0);
            // Agregamos los eventos a la tabla
            if (eventos != null && !eventos.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                
                for (Evento evento : eventos) {
                    Object[] fila = new Object[6];
                    fila[0] = evento.getIdEvento();
                    
                    String identificacionAnimal = obtenerIdentificacionAnimal(evento.getIdAnimal());
                    fila[1] = identificacionAnimal;
                    
                    fila[2] = evento.getTipoEvento().getDescripcion();
                    fila[3] = evento.getFechaEvento().format(formatter);
                    fila[4] = evento.getEstado() != null && !evento.getEstado().isEmpty() ? 
                             evento.getEstado() : "-";
                    
                    String detalles = evento.getDetalles() != null && !evento.getDetalles().isEmpty() ? 
                                    evento.getDetalles() : "-";
                    if (detalles.length() > 50) {
                        detalles = detalles.substring(0, 47) + "...";
                    }
                    fila[5] = detalles;
                    
                    modeloTabla.addRow(fila);
                }
                
                JOptionPane.showMessageDialog(this, 
                    "Se cargaron " + eventos.size() + " eventos", 
                    "Información", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No hay eventos registrados", 
                    "Información", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error cargando los eventos:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    // Metodo para obtener la identificacion del animal
    private String obtenerIdentificacionAnimal(int idAnimal) {
        if (animales != null) {
            for (Animal animal : animales) {
                if (animal.getIdAnimal() == idAnimal) {
                    return animal.getIdentificacion() + " - " + animal.getRaza();
                }
            }
        }
        return "Desconocido";
    }
    // Metodo para ver el detalle de un evento
    private void verDetalleEvento() {
        int filaSeleccionada = tablaEventos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Seleccione un evento de la lista", 
                "Información", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int idEvento = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            String animal = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
            String tipoEvento = (String) modeloTabla.getValueAt(filaSeleccionada, 2);
            String fecha = (String) modeloTabla.getValueAt(filaSeleccionada, 3);
            String estado = (String) modeloTabla.getValueAt(filaSeleccionada, 4);
            String detallesCortos = (String) modeloTabla.getValueAt(filaSeleccionada, 5);

            StringBuilder detalle = new StringBuilder();
            detalle.append("DETALLE DEL EVENTO\n\n");
            detalle.append("ID Evento: ").append(idEvento).append("\n");
            detalle.append("Animal: ").append(animal).append("\n");
            detalle.append("Tipo de Evento: ").append(tipoEvento).append("\n");
            detalle.append("Fecha: ").append(fecha).append("\n");
            detalle.append("Estado: ").append(estado).append("\n\n");
            detalle.append("Detalles:\n").append(detallesCortos);

            JTextArea areaTexto = new JTextArea(detalle.toString(), 15, 40);
            areaTexto.setEditable(false);
            areaTexto.setFont(new Font("Courier New", Font.PLAIN, 12));

            JScrollPane scroll = new JScrollPane(areaTexto);
            
            JOptionPane.showMessageDialog(this, scroll, 
                "Detalle del Evento", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error mostrando detalle del evento:\n" + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}