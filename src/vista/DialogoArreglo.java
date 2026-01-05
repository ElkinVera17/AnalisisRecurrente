package vista;

import javax.swing.*;
import java.awt.*;

public class DialogoArreglo extends JDialog {
    private JTextField campoNumeros;
    private int[] arreglo;

    public DialogoArreglo(JFrame padre) {
        super(padre, "Ingresar Arreglo", true);
        arreglo = new int[0];

        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Etiqueta simple
        JLabel etiqueta = new JLabel("Ingrese números separados por comas:");
        etiqueta.setFont(new Font("Arial", Font.PLAIN, 12));
        add(etiqueta, BorderLayout.NORTH);

   
        campoNumeros = new JTextField(20);
        campoNumeros.setPreferredSize(new Dimension(350, 30));
        campoNumeros.setFont(new Font("Arial", Font.PLAIN, 14));
        campoNumeros.setMargin(new Insets(5, 5, 5, 5));
        campoNumeros.setBackground(Color.WHITE);  
        campoNumeros.setForeground(Color.BLACK); 
        campoNumeros.setBorder(BorderFactory.createLineBorder(Color.GRAY)); 
        add(campoNumeros, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBackground(Color.WHITE); 
        JButton btnAceptar = new JButton("OK");
        JButton btnCancelar = new JButton("Cancelar");

        btnAceptar.addActionListener(e -> {
            String texto = campoNumeros.getText().trim();
            if (!texto.isEmpty()) {
                try {
                    String[] partes = texto.split(",");
                    arreglo = new int[partes.length];
                    for (int i = 0; i < partes.length; i++) {
                        arreglo[i] = Integer.parseInt(partes[i].trim());
                    }
                    dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                        "Formato incorrecto. Use: 1, 2, 3, 4",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancelar.addActionListener(e -> {
            arreglo = new int[0];
            dispose();
        });

        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        setSize(400, 150);
        setLocationRelativeTo(padre);
        setResizable(false);
    }

    public int[] getArreglo() {
        return arreglo;
    }
}