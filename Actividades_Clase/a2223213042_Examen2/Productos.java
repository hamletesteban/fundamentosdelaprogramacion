package a2223213042_segundoparcial;



import java.io.BufferedReader;
import java.io.InputStreamReader;
public class Productos{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static String leerTexto(String mensaje) throws Exception {
        System.out.print(mensaje);
        return br.readLine();
    }
    static String leerCantidad(String mensaje) throws Exception {
        String dato;
        while (true) {
            dato = leerTexto(mensaje).trim();
            try {
                Integer.parseInt(dato);
                return dato;
            } catch (NumberFormatException e) {
                System.out.println("Cantidad invalida, escriba un numero entero.");
            }
        }
    }
    public static void main(String[] args) throws Exception {
        String[][] productos = new String[10][4];
        for (int i = 0; i < 10; i++) {
            System.out.println("Producto " + (i + 1));
            productos[i][0] = leerTexto("Codigo: ");
            productos[i][1] = leerTexto("Nombre: ");
            productos[i][2] = leerTexto("Precio: ");
            productos[i][3] = leerCantidad("Cantidad: ");
        }
        int stockTotal = 0;
        int productosAgotados = 0;
        int mayorStock = Integer.parseInt(productos[0][3]);
        String codigoMayor = productos[0][0];
        for (int i = 0; i < 10; i++) {
            int cantidad = Integer.parseInt(productos[i][3]);
            stockTotal = stockTotal + cantidad;
            if (cantidad == 0) {
                productosAgotados = productosAgotados + 1;
            }
            if (cantidad > mayorStock) {
                mayorStock = cantidad;
                codigoMayor = productos[i][0];
            }
        }
        System.out.println("Stock Total = " + stockTotal);
        System.out.println("Productos Agotados = " + productosAgotados);
        System.out.println("Mayor Stock = " + mayorStock);
        System.out.println("Codigo Mayor Stock = " + codigoMayor);
    }
}

