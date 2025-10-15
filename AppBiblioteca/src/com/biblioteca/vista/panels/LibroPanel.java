package com.biblioteca.vista.panels;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Font;

public class LibroPanel extends JPanel {
    public LibroPanel() {
        // Aquí puedes agregar componentes específicos para la gestión de libros
        JLabel label = new JLabel("Panel de Gestión de Libros");
        label.setFont(new java.awt.Font("Arial", Font.BOLD, 16));
        this.add(label);
    }
    
}
