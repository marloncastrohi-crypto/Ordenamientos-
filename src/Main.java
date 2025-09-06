import java.util.Random;

public class Main {

    // Método para generar un arreglo de enteros aleatorios
    public static int[] generarArreglo(int tamano, int limite) {
        Random random = new Random();
        int[] arreglo = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(limite) + 1;
        }
        return arreglo;
    }

    // Método de ordenamiento Burbuja
    public static void burbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Método de ordenamiento Selección
    public static void seleccion(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // Método de ordenamiento Inserción
    public static void insercion(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    // Método para clonar un arreglo
    public static int[] clonar(int[] arr) {
        return arr.clone();
    }

    // Método principal
    public static void main(String[] args) {
        int[] arreglo = generarArreglo(100, 100);

        // Burbuja
        int[] arrBurbuja = clonar(arreglo);
        long inicioBurbuja = System.nanoTime();
        burbuja(arrBurbuja);
        long finBurbuja = System.nanoTime();
        System.out.println("Tiempo Burbuja: " + (finBurbuja - inicioBurbuja) + " ns");

        // Selección
        int[] arrSeleccion = clonar(arreglo);
        long inicioSeleccion = System.nanoTime();
        seleccion(arrSeleccion);
        long finSeleccion = System.nanoTime();
        System.out.println("Tiempo Selección: " + (finSeleccion - inicioSeleccion) + " ns");

        // Inserción
        int[] arrInsercion = clonar(arreglo);
        long inicioInsercion = System.nanoTime();
        insercion(arrInsercion);
        long finInsercion = System.nanoTime();
        System.out.println("Tiempo Inserción: " + (finInsercion - inicioInsercion) + " ns");
    }
}
