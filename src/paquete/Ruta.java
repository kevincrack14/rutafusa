
package paquete;

import java.util.LinkedList;
import java.util.ListIterator;

// se crea la clase ruta como lista usando la libreria linkedlist
public class Ruta {
    private LinkedList<String> ruta;

    public Ruta() {
        ruta = new LinkedList<>();
    }

    // metodo para agregar una parada usando funcion .add 
    public void agregarParada(String nombre) {
        ruta.add(nombre);
    }

    // Insertar parada después de otra usando la funcion indexOf
    public void insertarDespuesDe(String despuesDe, String nueva) {
        int index = ruta.indexOf(despuesDe);
        if (index != -1) {
            ruta.add(index + 1, nueva);
            System.out.println("Parada '" + nueva + "' insertada después de '" + despuesDe + "'.");
        } else {
            System.out.println("No se encontró la parada '" + despuesDe + "'.");
        }
    }

    //el metodo eliminar parada usa la funcion remove para borrar la parada que se desee
    public void eliminarParada(String nombre) {
        if (ruta.remove(nombre)) {
            System.out.println("Parada '" + nombre + "' eliminada correctamente.");
        } else {
            System.out.println("No se encontró la parada '" + nombre + "'.");
        }
    }

    // el metodo para mostrar la ruta completa usa la funcion isempty con un ciclo for que permite
    //escribir la primera parada despues de la ultima para que de esta manera sea una lista doble circular
    public void mostrarRuta() {
        if (ruta.isEmpty()) {
            System.out.println("La ruta está vacía.");
            return;
        }

        System.out.println("Ruta actual:");
        for (String parada : ruta) {
            System.out.print(parada + " → ");
        }
        System.out.println(ruta.getFirst() + " (retorno)");
    }

    //  el metodo que permite recorrer hacia adelante  usando un ciclo while el cual
    //se ejecutara mientras queden paradas por recorrer e imprimiendolas en el proceso
    //y al final se escribe la primera parada
    //la cual se imprime facil gracias a la funion getfirst 
    public void recorrerAdelante() {
        if (ruta.isEmpty()) {
            System.out.println("La ruta está vacía.");
            return;
        }

        System.out.println("\nRecorriendo ruta hacia adelante:");
        ListIterator<String> it = ruta.listIterator();
        while (it.hasNext()) {
            System.out.println("Bus en: " + it.next());
        }
        System.out.println("Regresando a: " + ruta.getFirst());
    }

    // el metodo que permite recorrer hacia atras usando un ciclo while el cual
    //se ejecutara mientras queden paradas por recorrer pero en esta ocacion 
    //recorriendo la lista se manera inversa e imprimiento cada nodo en el proceso
    //al final se escribe la ultima parada la cual se imprime facil gracias a la funion getlast
    
    public void recorrerAtras() {
        if (ruta.isEmpty()) {
            System.out.println("La ruta está vacía.");
            return;
        }

        System.out.println("\nRecorriendo ruta hacia atrás:");
        ListIterator<String> it = ruta.listIterator(ruta.size());
        while (it.hasPrevious()) {
            System.out.println("Bus en: " + it.previous());
        }
        System.out.println("Regresando a: " + ruta.getLast());
    }

    // este metodo permite volver al punto de inicio mediante una condicional la cual hace que 
    //si hay paradas en ese caso se escribira la primera parada de la lista ruta despues del
    //ultimo dato de lista ruta
    public void volverAlInicio() {
        if (!ruta.isEmpty()) {
            System.out.println("\nEl bus vuelve automáticamente a: " + ruta.getFirst());
        } else {
            System.out.println("La ruta está vacía.");
        }
    }
}
