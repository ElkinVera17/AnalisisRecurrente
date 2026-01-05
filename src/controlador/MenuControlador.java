package controlador;

import vista.VistaGUI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class MenuControlador {
    private VistaGUI vista;
    private AnalisisControlador analisisControlador;
    
    public MenuControlador() {
        vista = new VistaGUI();
        analisisControlador = new AnalisisControlador(vista);
        configurarEventos();
    }
    
    public void iniciar() {
        vista.mostrarVentana();
    }
    
    private void configurarEventos() {
        vista.agregarListenerFactorial(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarFactorial();
            }
        });
        
        vista.agregarListenerFibonacci(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarFibonacci();
            }
        });
        
        vista.agregarListenerBusquedaBinaria(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarBusquedaBinaria();
            }
        });
        
        vista.agregarListenerMergeSort(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarMergeSort();
            }
        });
        
        vista.agregarListenerSalir(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salir();
            }
        });
    }
    
    private void ejecutarFactorial() {
        vista.limpiarResultados();
        int n = vista.pedirEntero("Ingrese n para factorial:");
        if (n >= 0) {
            analisisControlador.ejecutarFactorial(n);
        }
    }
    
    private void ejecutarFibonacci() {
        vista.limpiarResultados();
        int n = vista.pedirEntero("Ingrese n para Fibonacci:");
        if (n >= 0) {
            analisisControlador.ejecutarFibonacci(n);
        }
    }
    
    private void ejecutarBusquedaBinaria() {
        vista.limpiarResultados();
        
        // Pedir arreglo al usuario
        int[] datosArray = vista.pedirArreglo();
        if (datosArray.length == 0) {
            return; // Usuario canceló
        }
        
        // Ordenar el arreglo para búsqueda binaria
        java.util.Arrays.sort(datosArray);
        
        // Pedir valor a buscar
        String valorStr = vista.pedirEntrada("Ingrese el valor a buscar:");
        if (valorStr != null) {
            try {
                int valor = Integer.parseInt(valorStr);
                analisisControlador.ejecutarBusquedaBinaria(datosArray, valor);
            } catch (NumberFormatException e) {
                vista.mostrarError("Por favor, ingrese un número válido.");
            }
        }
    }
    
    private void ejecutarMergeSort() {
        vista.limpiarResultados();
        
        // Pedir arreglo al usuario
        int[] datosArray = vista.pedirArreglo();
        if (datosArray.length == 0) {
            return; // Usuario canceló
        }
        
        analisisControlador.ejecutarMergeSort(datosArray);
    }
    
    private void salir() {
        int confirmacion = JOptionPane.showConfirmDialog(
            vista, 
            "¿Está seguro de que desea salir?", 
            "Confirmar salida", 
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            vista.cerrarVentana();
        }
    }
}