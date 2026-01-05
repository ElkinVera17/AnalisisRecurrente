package controlador;

import modelo.*;
import estructura.MiArreglo;
import vista.VistaGUI;
import javax.swing.*;

public class AnalisisControlador {
    private VistaGUI vista;
    
    public AnalisisControlador(VistaGUI vista) {
        this.vista = vista;
    }
    
    public void ejecutarFactorial(int n) {
        try {
            vista.mostrarResultado("=== FACTORIAL ===");
            vista.mostrarResultado("n = " + n);
            
            if (n < 0) {
                vista.mostrarResultado("Error: El factorial no está definido para números negativos.");
                return;
            }
            
            Factorial factorial = new Factorial();
            String resultado = factorial.ejecutar(n);
            
            vista.mostrarResultado("Resultado: " + resultado);
            vista.mostrarResultado("Llamadas recursivas: " + factorial.getContadorLlamadas());
            vista.mostrarResultado("Recurrencia: " + factorial.getRecurrencia());
            vista.mostrarResultado("Complejidad: " + factorial.getComplejidad());
            
        } catch (Exception e) {
            vista.mostrarError("Error al calcular factorial: " + e.getMessage());
        }
    }
    
    public void ejecutarFibonacci(int n) {
        try {
            vista.mostrarResultado("=== FIBONACCI ===");
            vista.mostrarResultado("n = " + n);
            
            if (n < 0) {
                vista.mostrarResultado("Error: Fibonacci no está definido para números negativos.");
                return;
            }
            
            Fibonacci fibonacci = new Fibonacci();
            String resultado = fibonacci.ejecutar(n);
            
            vista.mostrarResultado("Resultado: " + resultado);
            vista.mostrarResultado("Llamadas recursivas: " + fibonacci.getContadorLlamadas());
            vista.mostrarResultado("Recurrencia: " + fibonacci.getRecurrencia());
            vista.mostrarResultado("Complejidad: " + fibonacci.getComplejidad());
            
        } catch (Exception e) {
            vista.mostrarError("Error al calcular Fibonacci: " + e.getMessage());
        }
    }
    
    public void ejecutarBusquedaBinaria(int[] datosArray, int valorBuscado) {
        try {
            vista.mostrarResultado("=== BÚSQUEDA BINARIA ===");
            
            // Convertir array nativo a MiArreglo
            MiArreglo datos = new MiArreglo(datosArray.length);
            for (int valor : datosArray) {
                datos.agregar(valor);
            }
            
            // Mostrar arreglo ordenado
            vista.mostrarResultado("Arreglo ordenado (" + datosArray.length + " elementos):");
            vista.mostrarResultado(formatArray(datosArray));
            
            vista.mostrarResultado("Valor buscado: " + valorBuscado);
            
            BusquedaBinaria busqueda = new BusquedaBinaria();
            busqueda.setDatos(datos);
            busqueda.setValorBuscado(valorBuscado);
            
            String resultado = busqueda.ejecutar(0);
            
            vista.mostrarResultado("Resultado: " + resultado);
            vista.mostrarResultado("Llamadas recursivas: " + busqueda.getContadorLlamadas());
            vista.mostrarResultado("Recurrencia: " + busqueda.getRecurrencia());
            vista.mostrarResultado("Complejidad: " + busqueda.getComplejidad());
            
        } catch (Exception e) {
            vista.mostrarError("Error en búsqueda binaria: " + e.getMessage());
        }
    }
    
    public void ejecutarMergeSort(int[] datosArray) {
        try {
            vista.mostrarResultado("=== MERGE SORT ===");
            vista.mostrarResultado("Tamaño del arreglo: " + datosArray.length);
            
            // Mostrar arreglo original
            vista.mostrarResultado("Arreglo original:");
            vista.mostrarResultado(formatArray(datosArray));
            
            // Convertir array nativo a MiArreglo
            MiArreglo datos = new MiArreglo(datosArray.length);
            for (int valor : datosArray) {
                datos.agregar(valor);
            }
            
            // Ejecutar Merge Sort
            MergeSort mergeSort = new MergeSort();
            mergeSort.setDatos(datos);
            
            String resultado = mergeSort.ejecutar(0);
            
            vista.mostrarResultado("Resultado: " + resultado);
            vista.mostrarResultado("Llamadas recursivas: " + mergeSort.getContadorLlamadas());
            vista.mostrarResultado("Recurrencia: " + mergeSort.getRecurrencia());
            vista.mostrarResultado("Complejidad: " + mergeSort.getComplejidad());
            
            // Mostrar arreglo ordenado (después del sort)
            vista.mostrarResultado("\nArreglo ordenado:");
            datos.ordenar(); // Ordenar para mostrar
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < datos.tamanio(); i++) {
                sb.append(datos.obtener(i));
                if (i < datos.tamanio() - 1) sb.append(", ");
                if (i > 0 && i % 10 == 0) sb.append("\n");
            }
            vista.mostrarResultado(sb.toString());
            
        } catch (Exception e) {
            vista.mostrarError("Error en Merge Sort: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private String formatArray(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) sb.append(", ");
            if (i > 0 && (i + 1) % 10 == 0) sb.append("\n");
        }
        return sb.toString();
    }
}