package estructura;

public class MiArreglo implements MiColeccion {
    private int[] elementos;
    private int capacidad;
    private int cantidad;
    
    public MiArreglo(int capacidadInicial) {
        this.capacidad = capacidadInicial;
        this.elementos = new int[capacidadInicial];
        this.cantidad = 0;
    }
    
    // Constructor que acepta un array nativo
    public MiArreglo(int[] array) {
        this.capacidad = array.length;
        this.elementos = new int[capacidad];
        this.cantidad = array.length;
        
        // Copiar elementos
        for (int i = 0; i < array.length; i++) {
            this.elementos[i] = array[i];
        }
    }
    
    @Override
    public void agregar(int elemento) {
        if (cantidad >= capacidad) {
            aumentarCapacidad();
        }
        elementos[cantidad] = elemento;
        cantidad++;
    }
    
    @Override
    public int obtener(int indice) {
        if (indice < 0 || indice >= cantidad) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        return elementos[indice];
    }
    
    // Nuevo método para establecer un valor
    public void establecer(int indice, int valor) {
        if (indice < 0 || indice >= cantidad) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        elementos[indice] = valor;
    }
    
    @Override
    public int tamanio() {
        return cantidad;
    }
    
    @Override
    public boolean contiene(int elemento) {
        for (int i = 0; i < cantidad; i++) {
            if (elementos[i] == elemento) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void limpiar() {
        cantidad = 0;
    }
    
    public void ordenar() {
        // Ordenamiento burbuja
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - i - 1; j++) {
                if (elementos[j] > elementos[j + 1]) {
                    int temp = elementos[j];
                    elementos[j] = elementos[j + 1];
                    elementos[j + 1] = temp;
                }
            }
        }
    }
    
    public int[] toArray() {
        int[] array = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            array[i] = elementos[i];
        }
        return array;
    }
    
    private void aumentarCapacidad() {
        int nuevaCapacidad = capacidad * 2;
        int[] nuevoArreglo = new int[nuevaCapacidad];
        for (int i = 0; i < cantidad; i++) {
            nuevoArreglo[i] = elementos[i];
        }
        elementos = nuevoArreglo;
        capacidad = nuevaCapacidad;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < cantidad; i++) {
            sb.append(elementos[i]);
            if (i < cantidad - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}