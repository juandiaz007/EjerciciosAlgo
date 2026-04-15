package ejercicioPersonas;

import java.util.Arrays;

public class OrdenadorPersonas {

    // 1. BUBBLE SORT
    public static void bubbleSort(Persona[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    Persona temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // 2. SELECTION SORT
    public static void selectionSort(Persona[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            Persona temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // 3. INSERTION SORT
    public static void insertionSort(Persona[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Persona key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Persona[] grupo = {
                new Persona("Thomas", 19, 'M'),
                new Persona("Goma", 20, 'M'),
                new Persona("Juana", 18, 'F'),
                new Persona("Mono", 21, 'M')
        };

        System.out.println("--- Original ---");
        System.out.println(Arrays.toString(grupo));

        bubbleSort(grupo);
        System.out.println("\n--- Ordenado por nombre ---");
        for (Persona p : grupo) System.out.println(p);
    }
}
