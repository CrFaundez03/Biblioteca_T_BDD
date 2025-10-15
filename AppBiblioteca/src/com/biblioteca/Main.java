package com.biblioteca;

import java.awt.Font;
import javax.swing.*;
import com.biblioteca.modelo.BibliotecaModelo;
import javax.swing.table.DefaultTableModel;

public class Main {
    public static void main(String[] args) {
        // Configurar el look and feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Ejecutar en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }
    
    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Sistema de Biblioteca - CRUD y Multas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("¡Sistema de Biblioteca - Préstamos!");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setAlignmentX(JComponent.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(20));

        // Tabla para mostrar préstamos
        String[] columnas = {"ID Préstamo", "ID Libro", "ID Usuario", "Fecha Préstamo", "Fecha Devolución"};
        Object[][] datos = {}; // Aquí deberías cargar los datos desde la base de datos

        DefaultTableModel modeloTabla = new DefaultTableModel(datos, columnas);
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        panel.add(scrollPane);

        panel.add(Box.createVerticalStrut(20));

        // Botones para agregar y devolver préstamo
        JButton btnAgregarPrestamo = new JButton("Agregar Préstamo");
        JButton btnDevolverLibro = new JButton("Devolver Libro");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregarPrestamo);
        panelBotones.add(btnDevolverLibro);
        panel.add(panelBotones);

        // Acción para agregar préstamo
        btnAgregarPrestamo.addActionListener(e -> {
            JTextField idLibro = new JTextField();
            JTextField idUsuario = new JTextField();
            Object[] campos = {
                "ID Libro:", idLibro,
                "ID Usuario:", idUsuario
            };
            int opcion = JOptionPane.showConfirmDialog(frame, campos, "Nuevo Préstamo", JOptionPane.OK_CANCEL_OPTION);
            if (opcion == JOptionPane.OK_OPTION) {
                BibliotecaModelo modelo = new BibliotecaModelo();
                try {
                    modelo.conectar();
                    // Supón que tienes un método agregarPrestamo en tu modelo
                    modelo.agregarPrestamo(
                        Integer.parseInt(idLibro.getText()),
                        Integer.parseInt(idUsuario.getText())
                    );
                    JOptionPane.showMessageDialog(frame, "Préstamo agregado correctamente.");
                    // Aquí deberías recargar los datos de la tabla
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                } finally {
                    modelo.desconectar();
                }
            }
        });

        // Acción para devolver libro
        btnDevolverLibro.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(frame, "Selecciona un préstamo para devolver.");
                return;
            }
            int idPrestamo = (int) modeloTabla.getValueAt(fila, 0);
            BibliotecaModelo modelo = new BibliotecaModelo();
            try {
                modelo.conectar();
                // Supón que tienes un método devolverLibro en tu modelo
                modelo.devolverLibro(idPrestamo);
                JOptionPane.showMessageDialog(frame, "Libro devuelto correctamente.");
                // Aquí deberías recargar los datos de la tabla
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            } finally {
                modelo.desconectar();
            }
        });

        // Botón y lista para ver libros
        JButton btnVerLibros = new JButton("Ver Libros");
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        JList<String> listaLibros = new JList<>(modeloLista);
        JScrollPane scrollLibros = new JScrollPane(listaLibros);

        btnVerLibros.addActionListener(e -> {
            BibliotecaModelo modelo = new BibliotecaModelo();
            try {
                modelo.conectar();
                modeloLista.clear();
                for (String tituloLibro : modelo.obtenerTitulosLibros()) {
                    modeloLista.addElement(tituloLibro);
                }
            } catch (Exception ex) {
                modeloLista.clear();
                modeloLista.addElement("Error: " + ex.getMessage());
            } finally {
                modelo.desconectar();
            }
        });

        panel.add(Box.createVerticalStrut(10));
        panel.add(btnVerLibros);
        panel.add(scrollLibros);

        // Prueba de conexión y muestra de dato
        BibliotecaModelo modelo = new BibliotecaModelo();
        String primerLibro = "";
        try {
            modelo.conectar();
            primerLibro = modelo.obtenerPrimerLibro();
        } catch (Exception ex) {
            primerLibro = "Error: " + ex.getMessage();
        } finally {
            modelo.desconectar();
        }
        JLabel lblPrueba = new JLabel("Primer libro en la base de datos: " + primerLibro);
        lblPrueba.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblPrueba);

        frame.add(panel);
        frame.setVisible(true);
    }
}