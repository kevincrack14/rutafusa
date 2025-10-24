
package paquete;

public class Nodo {
    String nombre;
    Nodo siguiente;
    Nodo anterior;

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.siguiente = null;
        this.anterior = null;
    }
}
