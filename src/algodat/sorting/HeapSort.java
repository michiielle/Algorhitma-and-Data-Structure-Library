package algodat.sorting;

/**
 * Heap Sort for primitive arrays (preserved bonus algorithm from original repository).
 */
public class HeapSort {

    private HeapSort() {
    }

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyInt(arr, n, i);
        }
        for (int end = n - 1; end > 0; end--) {
            int tmp = arr[0];
            arr[0] = arr[end];
            arr[end] = tmp;
            heapifyInt(arr, end, 0);
        }
    }

    private static void heapifyInt(int[] arr, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            int tmp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = tmp;
            heapifyInt(arr, heapSize, largest);
        }
    }

    public static void sort(long[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyLong(arr, n, i);
        }
        for (int end = n - 1; end > 0; end--) {
            long tmp = arr[0];
            arr[0] = arr[end];
            arr[end] = tmp;
            heapifyLong(arr, end, 0);
        }
    }

    private static void heapifyLong(long[] arr, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            long tmp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = tmp;
            heapifyLong(arr, heapSize, largest);
        }
    }

    public static void sort(double[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyDouble(arr, n, i);
        }
        for (int end = n - 1; end > 0; end--) {
            double tmp = arr[0];
            arr[0] = arr[end];
            arr[end] = tmp;
            heapifyDouble(arr, end, 0);
        }
    }

    private static void heapifyDouble(double[] arr, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            double tmp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = tmp;
            heapifyDouble(arr, heapSize, largest);
        }
    }

    public static void sort(float[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyFloat(arr, n, i);
        }
        for (int end = n - 1; end > 0; end--) {
            float tmp = arr[0];
            arr[0] = arr[end];
            arr[end] = tmp;
            heapifyFloat(arr, end, 0);
        }
    }

    private static void heapifyFloat(float[] arr, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            float tmp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = tmp;
            heapifyFloat(arr, heapSize, largest);
        }
    }
}
