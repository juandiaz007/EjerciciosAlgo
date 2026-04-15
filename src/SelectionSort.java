public class SelectionSort {
    public static<T extends Comparable<T>> void selectionSort(T[] arreglo) {
        int contador = 0;
        for (int i = 0; i < arreglo.length; i++) {
            int indiceMinimo = -1;
            for (int j = i + 1; j < arreglo.length; j++) {
                if (arreglo[i].compareTo(arreglo[indiceMinimo]) <  0) {
                    indiceMinimo = j;
                }
                contador++;
            }
            if (indiceMinimo != i) {
                T aux = arreglo[i];
                arreglo[i] = arreglo[indiceMinimo];
                arreglo[indiceMinimo] = aux;
            }
        }
        System.out.println("Se ha seleccionado el elemento: " + contador);
    }
    public void main(String[] args){
        Integer[] arreglo = {1,2,3,4,5,32,23,43};
        selectionSort(arreglo);
        System.out.println("Se ha seleccionado el elemento: " + arreglo[0]);
    }
}
