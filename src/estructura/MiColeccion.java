package estructura;

public interface MiColeccion {
    void agregar(int elemento);
    int obtener(int indice);
    int tamanio();
    boolean contiene(int elemento);
    void limpiar();
}
