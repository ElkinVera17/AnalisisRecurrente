package modelo;

public class Fibonacci extends AlgoritmoRecursivo {
    
    @Override
    public String ejecutar(int n) {
        reiniciarContador();
        int resultado = calcularFibonacci(n);
        return String.valueOf(resultado);
    }
    
    private int calcularFibonacci(int n) {
        incrementarContador();
        int resultado;
        if (n <= 1) {
            resultado = n;
        } else {
            resultado = calcularFibonacci(n - 1) + calcularFibonacci(n - 2);
        }
        return resultado;
    }
    
    @Override
    public String getRecurrencia() {
        return "T(n) = T(n-1) + T(n-2) + c";
    }
    
    @Override
    public String getComplejidad() {
        return "O(2^n)";
    }
    
    @Override
    public String getNombre() {
        return "Fibonacci";
    }
}