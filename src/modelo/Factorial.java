package modelo;

public class Factorial extends AlgoritmoRecursivo {
    
    @Override
    public String ejecutar(int n) {
        reiniciarContador();
        int resultado = calcularFactorial(n);
        return String.valueOf(resultado);
    }
    
    private int calcularFactorial(int n) {
        incrementarContador();
        int resultado;
        if (n <= 1) {
            resultado = 1;
        } else {
            resultado = n * calcularFactorial(n - 1);
        }
        return resultado;
    }
    
    @Override
    public String getRecurrencia() {
        return "T(n) = T(n-1) + c";
    }
    
    @Override
    public String getComplejidad() {
        return "O(n)";
    }
    
    @Override
    public String getNombre() {
        return "Factorial";
    }
}