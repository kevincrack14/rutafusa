
package paquete;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Ruta ruta = new Ruta();
        Scanner entrada = new Scanner(System.in);
        boolean salir = false;

        // Ruta inicial
        ruta.agregarParada("Fusagasuga");
        ruta.agregarParada("Silvania");
        ruta.agregarParada("Tibacuy");
        ruta.agregarParada("Pasca");
        ruta.agregarParada("Arbelaez");

        System.out.println(" SISTEMA DE RUTA NOCTURNA " );

        while (!salir) {
            System.out.println(" MENÚ ");
            System.out.println("1.Mostrar ruta completa");
            System.out.println("2.Recorrer ruta hacia adelante");
            System.out.println("3.Recorrer ruta hacia atrás");
            System.out.println("4.Insertar nueva parada");
            System.out.println("5.Eliminar parada");
            System.out.println("6.Volver al punto de inicio");
            System.out.println("7.Salir");
            System.out.print("Seleccione una opcion: ");

            int op = entrada.nextInt();
            entrada.nextLine();

            switch (op) {
                case 1 -> ruta.mostrarRuta();
                case 2 -> ruta.recorrerAdelante();
                case 3 -> ruta.recorrerAtras();
                case 4 -> {
                    System.out.print("Ingrese el nombre de la nueva parada: ");
                    String nueva = entrada.nextLine();
                    System.out.print("Ingrese la parada después de la cual desea insertarla: ");
                    String despuesDe = entrada.nextLine();
                    ruta.insertarDespuesDe(despuesDe, nueva);
                }
                case 5 -> {
                    System.out.print("Ingrese el nombre de la parada a eliminar: ");
                    String eliminar = entrada.nextLine();
                    ruta.eliminarParada(eliminar);
                }
                case 6 -> ruta.volverAlInicio();
                case 7 -> salir = true;
                default -> System.out.println("Opcion no válida.");
            }
        }

        entrada.close();
        System.out.println("Programa finalizado.");
    }
}
