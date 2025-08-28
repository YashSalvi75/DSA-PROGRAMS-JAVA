// Experiment 13(b): Insertion Sort in Java

public class InsertionSort {
    public static void insertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11};

        System.out.println("Original array:");
        for (int num : data) System.out.print(num + " ");

        insertionSort(data);

        System.out.println("\nSorted array using Insertion Sort:");
        for (int num : data) System.out.print(num + " ");
    }
}
