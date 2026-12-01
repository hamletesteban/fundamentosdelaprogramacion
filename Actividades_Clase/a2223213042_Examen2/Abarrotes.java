package a2223213042_segundoparcial;

import java.io.BufferedReader;
import java.io.InputStreamReader;
public class Abarrotes {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static String leerLinea(String mensaje) throws Exception {
        System.out.print(mensaje);
        String dato = br.readLine();
        if (dato == null) {
            return "";
        }
        return dato.trim();
    }
    static void MostrarMenu(String opciones[]) {
        System.out.println("====================================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        System.out.println("====================================");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }
    static int leerOpcion(int total) throws Exception {
        while (true) {
            String dato = leerLinea("Seleccione una opcion: ");
            if (dato.equals("")) {
                System.out.println("Error: la opcion no puede estar vacia.");
                continue;
            }
            int opcion;
            try {
                opcion = Integer.parseInt(dato);
            } catch (NumberFormatException e) {
                System.out.println("Error: escriba solo numeros.");
                continue;
            }
            if (opcion < 1 || opcion > total) {
                System.out.println("Error: opcion fuera de rango (1 a " + total + ").");
                continue;
            }
            return opcion;
        }
    }
    static void mostrarResultado(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
    public static void main(String[] args) throws Exception {
        String opciones[] = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
        MostrarMenu(opciones);
        int opcion = leerOpcion(opciones.length);
        mostrarResultado(opcion);
    }
}
