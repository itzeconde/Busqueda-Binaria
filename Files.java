import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Files {
    
    // Contar líneas del archivo
    public int contarLineas(String nombreArchivo) {
        int numeroLineas = 0;
        try {
            BufferedReader lector = new BufferedReader(new FileReader("C:\\archivos\\" + nombreArchivo));
            while (lector.readLine() != null) {
                numeroLineas = numeroLineas + 1;
            }
            lector.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.toString());
        }
        return numeroLineas;
    }

    // Leer archivo y devolver arreglo de enteros
    public int[] leerArchivoNumeros(String nombreArchivo) {
        int[] arreglo = null;
        int posicion = 0;
        
        try {
            int tamaño = contarLineas(nombreArchivo);
            arreglo = new int[tamaño];
            
            BufferedReader lector = new BufferedReader(new FileReader("C:\\archivos\\" + nombreArchivo));
            String linea;
            
            while ((linea = lector.readLine()) != null) {
                arreglo[posicion] = Integer.parseInt(linea);
                posicion = posicion + 1;
            }
            lector.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.toString());
        }
        return arreglo;
    }

    // Guardar arreglo de enteros en archivo
    public void guardarArchivoNumeros(String nombreArchivo, int[] arreglo) {
        try {
            PrintWriter escritor = new PrintWriter(new FileWriter("C:\\archivos\\" + nombreArchivo));
            for (int i = 0; i < arreglo.length; i++) {
                escritor.println(arreglo[i]);
            }
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.toString());
        }
    }
    
    // Guardar texto en archivo
    public void guardarTexto(String nombreArchivo, String texto) {
        try {
            PrintWriter escritor = new PrintWriter(new FileWriter("C:\\archivos\\" + nombreArchivo));
            escritor.println(texto);
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.toString());
        }
    }
}