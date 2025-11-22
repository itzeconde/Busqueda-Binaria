import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BusquedaBinaria {
    
    public static int buscar(int[] arreglo, int numeroBuscado) {
        int inicio = 0;
        int fin = arreglo.length - 1;
        
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            
            if (arreglo[medio] == numeroBuscado) {
                return medio;
            }
            
            if (numeroBuscado < arreglo[medio]) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }
        
        return -1;
    }
    
    // Mostrar arreglo en pantalla
    public static void mostrar(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
    }
    
    // Programa principal
    public static void main(String[] args) throws IOException {
        Files archivos = new Files();
        BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
        
        //  Leer archivo con números
        System.out.print("Archivo de entrada: ");
        String nombreEntrada = lector.readLine();
        int[] numeros = archivos.leerArchivoNumeros(nombreEntrada);
        
        // Mostrar datos
        System.out.println("\nDatos del archivo:");
        mostrar(numeros);
        
        //  Pedir número a buscar
        System.out.print("\nNumero a buscar: ");
        int numeroBuscado = Integer.parseInt(lector.readLine());
        
        //  búsqueda binaria
        int posicion = buscar(numeros, numeroBuscado);
        
        //  Mostrar resultado
        String resultado;
        if (posicion != -1) {
            resultado = "El numero " + numeroBuscado + " se encontro en la posicion " + posicion;
        } else {
            resultado = "El numero " + numeroBuscado + " NO se encontro en el arreglo";
        }
        System.out.println("\n" + resultado);
        
        //  Archivo salida
        System.out.print("\nArchivo de salida: ");
        String nombreSalida = lector.readLine();
        archivos.guardarTexto(nombreSalida, resultado);
        
        System.out.println("Listo.");
        lector.close();
    }
}