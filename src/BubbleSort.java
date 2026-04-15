import java.util.Scanner;
import java.util.Arrays;

public static void BubbleSort(int[] arr) {
    for(int i = 0; i<arr.length; i++){
        for(int j = i+1; j<arr.length; j++){
            if (arr[i] > arr[j]) {
                int aux = arr[i];
                arr[i] = arr[j];
                arr[j] = aux;

            }
        }
    }
}
public static<T extends Comparable<T>>
void bubbleSort2(T[] arr){
    for(int i = 0; i<arr.length - 1; i++){
        boolean flag = false;
        for(int j = i; j<arr.length - i - 1; j++){
            if(arr[j].compareTo(arr[j+1])>0){
                T aux = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = aux;
                flag = true;
            }
        }
    }
}

void main() {

}



