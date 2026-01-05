package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaGUI extends JFrame {
    private JPanel panelPrincipal;
    private JButton btnFactorial, btnFibonacci, btnBusquedaBinaria, btnMergeSort, btnSalir;
    private JTextArea areaResultado;
    private JScrollPane scrollPane;
    
    public VistaGUI() {
        configurarVentana();
        inicializarComponentes();
        agregarComponentes();
    }
    
    private void configurarVentana() {
        setTitle("Análisis de Recurrencia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    private void inicializarComponentes() {
        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 5, 5));
        
        btnFactorial = new JButton("Factorial");
        btnFactorial.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnFibonacci = new JButton("Fibonacci");
        btnFibonacci.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnBusquedaBinaria = new JButton("Búsqueda Binaria");
        btnBusquedaBinaria.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnMergeSort = new JButton("Merge Sort");
        btnMergeSort.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Arial", Font.BOLD, 14));
        btnSalir.setForeground(Color.RED);
        
        panelBotones.add(btnFactorial);
        panelBotones.add(btnFibonacci);
        panelBotones.add(btnBusquedaBinaria);
        panelBotones.add(btnMergeSort);
        panelBotones.add(btnSalir);
        
        // Área de resultados
        areaResultado = new JTextArea();
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        
        scrollPane = new JScrollPane(areaResultado);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Resultados"));
    }
    
    private void agregarComponentes() {
        panelPrincipal.add(new JLabel("ANÁLISIS DE RECURRENCIA", JLabel.CENTER), BorderLayout.NORTH);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        JPanel panelOeste = new JPanel(new BorderLayout());
        panelOeste.add(new JLabel("Algoritmos:", JLabel.CENTER), BorderLayout.NORTH);
        
        JPanel panelBotonesContenedor = new JPanel();
        panelBotonesContenedor.setLayout(new BoxLayout(panelBotonesContenedor, BoxLayout.Y_AXIS));
        panelBotonesContenedor.add(Box.createVerticalStrut(20));
        panelBotonesContenedor.add(btnFactorial);
        panelBotonesContenedor.add(Box.createVerticalStrut(10));
        panelBotonesContenedor.add(btnFibonacci);
        panelBotonesContenedor.add(Box.createVerticalStrut(10));
        panelBotonesContenedor.add(btnBusquedaBinaria);
        panelBotonesContenedor.add(Box.createVerticalStrut(10));
        panelBotonesContenedor.add(btnMergeSort);
        panelBotonesContenedor.add(Box.createVerticalStrut(10));
        panelBotonesContenedor.add(btnSalir);
        panelBotonesContenedor.add(Box.createVerticalGlue());
        
        panelOeste.add(panelBotonesContenedor, BorderLayout.CENTER);
        panelPrincipal.add(panelOeste, BorderLayout.WEST);
        
        add(panelPrincipal);
    }
    
    // Métodos para agregar listeners
    public void agregarListenerFactorial(ActionListener listener) {
        btnFactorial.addActionListener(listener);
    }
    
    public void agregarListenerFibonacci(ActionListener listener) {
        btnFibonacci.addActionListener(listener);
    }
    
    public void agregarListenerBusquedaBinaria(ActionListener listener) {
        btnBusquedaBinaria.addActionListener(listener);
    }
    
    public void agregarListenerMergeSort(ActionListener listener) {
        btnMergeSort.addActionListener(listener);
    }
    
    public void agregarListenerSalir(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
    
    // Métodos para mostrar resultados
    public void mostrarResultado(String resultado) {
        areaResultado.append(resultado + "\n\n");
        areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
    }
    
    public void limpiarResultados() {
        areaResultado.setText("");
    }
    
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Métodos para entrada de datos
    public String pedirEntrada(String mensaje) {
        return JOptionPane.showInputDialog(this, mensaje);
    }
    
    public int pedirEntero(String mensaje) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(this, mensaje);
                if (input == null) return -1; // Usuario canceló
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                mostrarError("Por favor, ingrese un número válido.");
            }
        }
    }
    
    public int[] pedirArreglo() {
        DialogoArreglo dialogo = new DialogoArreglo(this);
        dialogo.setVisible(true);
        return dialogo.getArreglo();
    }
    
    public void mostrarVentana() {
        setVisible(true);
    }
    
    public void cerrarVentana() {
        dispose();
    }
}