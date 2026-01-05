package modelo;

import estructura.MiColeccion;

public class BusquedaBinaria extends AlgoritmoRecursivo {
    private MiColeccion datos;
    private int valorBuscado;
    private String resultadoBusqueda;
    
    public BusquedaBinaria() {
        this.resultadoBusqueda = "No encontrado";
    }
    
    public void setDatos(MiColeccion datos) {
        this.datos = datos;
    }
    
    public void setValorBuscado(int valor) {
        this.valorBuscado = valor;
    }
    
    @Override
    public String ejecutar(int parametro) {
        reiniciarContador();
        resultadoBusqueda = "No encontrado";
        
        if (datos == null || datos.tamanio() == 0) {
            return resultadoBusqueda;
        }
        
        realizarBusqueda(0, datos.tamanio() - 1);
        return resultadoBusqueda;
    }
    
    private void realizarBusqueda(int inicio, int fin) {
        incrementarContador();
        
        if (inicio > fin) {
            return;
        }
        
        int medio = (inicio + fin) / 2;
        int valorMedio = datos.obtener(medio);
        
        if (valorMedio == valorBuscado) {
            resultadoBusqueda = "Encontrado en posición " + medio;
            return;
        }
        
        if (valorBuscado < valorMedio) {
            realizarBusqueda(inicio, medio - 1);
        } else {
            realizarBusqueda(medio + 1, fin);
        }
    }
    
    @Override
    public String getRecurrencia() {
        return "T(n) = T(n/2) + c";
    }
    
    @Override
    public String getComplejidad() {
        return "O(log n)";
    }
    
    @Override
    public String getNombre() {
        return "Búsqueda Binaria";
    }
}