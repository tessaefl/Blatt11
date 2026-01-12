package h3;

public class H3_main {

    public static void main(String[] args) {
        // Test-Array
        int[] testArray = { 12, 11, 13, 5, 6, 7, 1 };

        int[] sortedArray = mergeSort(testArray);

        // Ausgabe ohne Arrays.toString()
        for (int i = 0; i < sortedArray.length; i++) {
            System.out.print(sortedArray[i] + " ");
        }
    }

    public static int[] mergeSort(int[] array) {
        // Base Case: Arrays der Länge 0 oder 1 sind sortiert
        if (array.length <= 1) {
            return array;
        }

        // 1. Teilen des Arrays
        int mid = array.length / 2;
        int[] left = new int[mid];
        int[] right = new int[array.length - mid];

        // Manuelles Kopieren statt System.arraycopy (ohne Import)
        for (int i = 0; i < left.length; i++) {
            left[i] = array[i];
        }
        for (int i = 0; i < right.length; i++) {
            right[i] = array[mid + i];
        }

        // Rekursives Sortieren [cite: 74]
        left = mergeSort(left);
        right = mergeSort(right);

        // 2. Zusammenführen (Merge) direkt in der Methode
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                result[k] = left[i];
                i++;
            } else {
                result[k] = right[j];
                j++;
            }
            k++;
        }

        // Restliche Elemente kopieren
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }
}