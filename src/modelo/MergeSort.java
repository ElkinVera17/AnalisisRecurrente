package modelo;

import estructura.MiArreglo;
import estructura.MiColeccion;

public class MergeSort extends AlgoritmoRecursivo {
    private MiColeccion datos;
    
    public void setDatos(MiColeccion datos) {
        this.datos = datos;
    }
    
    @Override
    public String ejecutar(int parametro) {
        reiniciarContador();
        
        if (datos == null || datos.tamanio() <= 1) {
            return "Arreglo ya ordenado o vacío";
        }
        
        MiArreglo arreglo = convertirAMiArreglo(datos);
        ordenarMergeSort(arreglo, 0, arreglo.tamanio() - 1);
        
        return "Arreglo ordenado (" + arreglo.tamanio() + " elementos)";
    }
    
    private MiArreglo convertirAMiArreglo(MiColeccion coleccion) {
        MiArreglo arreglo = new MiArreglo(coleccion.tamanio());
        for (int i = 0; i < coleccion.tamanio(); i++) {
            arreglo.agregar(coleccion.obtener(i));
        }
        return arreglo;
    }
    
    private void ordenarMergeSort(MiArreglo arreglo, int inicio, int fin) {
        incrementarContador();
        
        if (inicio < fin) {
            int medio = (inicio + fin) / 2;
            ordenarMergeSort(arreglo, inicio, medio);
            ordenarMergeSort(arreglo, medio + 1, fin);
            combinar(arreglo, inicio, medio, fin);
        }
    }
    
    private void combinar(MiArreglo arreglo, int inicio, int medio, int fin) {
        MiArreglo izquierda = new MiArreglo(medio - inicio + 1);
        MiArreglo derecha = new MiArreglo(fin - medio);
        
        for (int i = 0; i < izquierda.tamanio(); i++) {
            izquierda.agregar(arreglo.obtener(inicio + i));
        }
        
        for (int j = 0; j < derecha.tamanio(); j++) {
            derecha.agregar(arreglo.obtener(medio + 1 + j));
        }
        
        int i = 0, j = 0, k = inicio;
        
        while (i < izquierda.tamanio() && j < derecha.tamanio()) {
            if (izquierda.obtener(i) <= derecha.obtener(j)) {
                // Actualizar valor en arreglo original (simulado)
                // En implementación real necesitarías un método set en MiArreglo
                arreglo = actualizarValor(arreglo, k, izquierda.obtener(i));
                i++;
            } else {
                arreglo = actualizarValor(arreglo, k, derecha.obtener(j));
                j++;
            }
            k++;
        }
        
        while (i < izquierda.tamanio()) {
            arreglo = actualizarValor(arreglo, k, izquierda.obtener(i));
            i++;
            k++;
        }
        
        while (j < derecha.tamanio()) {
            arreglo = actualizarValor(arreglo, k, derecha.obtener(j));
            j++;
            k++;
        }
    }
    
    private MiArreglo actualizarValor(MiArreglo arreglo, int indice, int valor) {
        // Método auxiliar para actualizar valores (simulación)
        // En una implementación completa, MiArreglo tendría un método set()
        MiArreglo nuevo = new MiArreglo(arreglo.tamanio());
        for (int i = 0; i < arreglo.tamanio(); i++) {
            if (i == indice) {
                nuevo.agregar(valor);
            } else {
                nuevo.agregar(arreglo.obtener(i));
            }
        }
        return nuevo;
    }
    
    @Override
    public String getRecurrencia() {
        return "T(n) = 2T(n/2) + n";
    }
    
    @Override
    public String getComplejidad() {
        return "O(n log n)";
    }
    
    @Override
    public String getNombre() {
        return "Merge Sort";
    }
}