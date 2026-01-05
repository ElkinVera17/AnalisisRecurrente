package modelo;

public abstract class AlgoritmoRecursivo {
    protected int contadorLlamadas;
    
    public AlgoritmoRecursivo() {
        contadorLlamadas = 0;
    }
    
    public int getContadorLlamadas() {
        return contadorLlamadas;
    }
    
    public void reiniciarContador() {
        contadorLlamadas = 0;
    }
    
    protected void incrementarContador() {
        contadorLlamadas++;
    }
    
    public abstract String ejecutar(int parametro);
    public abstract String getRecurrencia();
    public abstract String getComplejidad();
    public abstract String getNombre();
}