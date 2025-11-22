public class BusquedaBinaria {
    public static int buscar (int[] arreglo, int numeroBuscado){
        int inicio = 0;
        int fin = arreglo.length - 1;

        while(inicio <= fin){
            int medio = (inicio + fin)/2;

            if (arreglo[medio] == numeroBuscado){
                return medio;
            }

            if (numeroBuscado < arreglo[medio]){
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }
    }
        return -1;

    
}