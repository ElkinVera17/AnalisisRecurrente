package vista;

import javax.swing.*;
import java.awt.*;

public class DialogoEntrada extends JDialog {
    private JTextField campoEntrada;
    private JButton btnAceptar, btnCancelar;
    private int valor;
    private boolean aceptado;
    
    public DialogoEntrada(JFrame padre, String titulo, String mensaje) {
        super(padre, titulo, true);
        valor = 0;
        aceptado = false;
        
        configurarDialogo();
        inicializarComponentes(mensaje);
        agregarComponentes();
        configurarEventos();
    }
    
    private void configurarDialogo() {
        setSize(400, 150);
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
    
    private void inicializarComponentes(String mensaje) {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel de mensaje
        JPanel panelMensaje = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblMensaje = new JLabel(mensaje);
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 14));
        panelMensaje.add(lblMensaje);
        
        // Panel de entrada
        JPanel panelEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT));
        campoEntrada = new JTextField(20);
        campoEntrada.setFont(new Font("Arial", Font.PLAIN, 14));
        panelEntrada.add(campoEntrada);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnAceptar = new JButton("Aceptar");
        btnCancelar = new JButton("Cancelar");
        
        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);
        
        panelPrincipal.add(panelMensaje, BorderLayout.NORTH);
        panelPrincipal.add(panelEntrada, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        
        add(panelPrincipal);
    }
    
    private void agregarComponentes() {
        // Ya se agregaron en inicializarComponentes
    }
    
    private void configurarEventos() {
        btnAceptar.addActionListener(e -> {
            try {
                valor = Integer.parseInt(campoEntrada.getText());
                aceptado = true;
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnCancelar.addActionListener(e -> {
            aceptado = false;
            dispose();
        });
        
        // Enter en el campo de texto también acepta
        campoEntrada.addActionListener(e -> btnAceptar.doClick());
    }
    
    public int getValor() {
        return valor;
    }
    
    public boolean isAceptado() {
        return aceptado;
    }
}