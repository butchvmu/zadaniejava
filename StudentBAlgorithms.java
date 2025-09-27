import java.util.Arrays;

public class StudentBAlgorithms {

    // ---------------- Selection Sort with early termination ----------------
    static class SelectionSort {
        public static void sort(int[] arr) {
            int n = arr.length;
            boolean swapped;
            for (int i = 0; i < n - 1; i++) {
                int minIndex = i;
                swapped = false;
                for (int j = i + 1; j < n; j++) {
                    if (arr[j] < arr[minIndex]) {
                        minIndex = j;
                        swapped = true;
                    }
                }
                if (swapped) {
                    int temp = arr[i];
                    arr[i] = arr[minIndex];
                    arr[minIndex] = temp;
                } else {
                    break; // массив уже отсортирован
                }
            }
        }
    }

    // ---------------- Heap Sort with bottom-up heapify ----------------
    static class HeapSort {
        public static void sort(int[] arr) {
            int n = arr.length;
            // bottom-up build heap
            for (int i = n / 2 - 1; i >= 0; i--) {
                heapify(arr, n, i);
            }
            // one by one extract elements
            for (int i = n - 1; i > 0; i--) {
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;
                heapify(arr, i, 0);
            }
        }

        private static void heapify(int[] arr, int n, int i) {
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && arr[left] > arr[largest]) {
                largest = left;
            }
            if (right < n && arr[right] > arr[largest]) {
                largest = right;
            }
            if (largest != i) {
                int swap = arr[i];
                arr[i] = arr[largest];
                arr[largest] = swap;
                heapify(arr, n, largest);
            }
        }
    }

    // ---------------- Kadane’s Algorithm (with indices) ----------------
    static class KadanesAlgorithm {
        public static void findMaxSubarray(int[] arr) {
            int maxSoFar = arr[0];
            int maxEndingHere = arr[0];
            int start = 0, end = 0, s = 0;

            for (int i = 1; i < arr.length; i++) {
                if (arr[i] > maxEndingHere + arr[i]) {
                    maxEndingHere = arr[i];
                    s = i;
                } else {
                    maxEndingHere += arr[i];
                }

                if (maxEndingHere > maxSoFar) {
                    maxSoFar = maxEndingHere;
                    start = s;
                    end = i;
                }
            }

            System.out.println("Max Subarray Sum: " + maxSoFar);
            System.out.println("Subarray: " + Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
        }
    }

    // ---------------- Max-Heap Implementation ----------------
    static class MaxHeap {
        private int[] heap;
        private int size;

        public MaxHeap(int capacity) {
            heap = new int[capacity];
            size = 0;
        }

        private int parent(int i) { return (i - 1) / 2; }
        private int left(int i) { return 2 * i + 1; }
        private int right(int i) { return 2 * i + 2; }

        public void insert(int key) {
            if (size == heap.length) {
                System.out.println("Heap is full!");
                return;
            }
            heap[size] = key;
            int i = size;
            size++;
            while (i != 0 && heap[parent(i)] < heap[i]) {
                swap(i, parent(i));
                i = parent(i);
            }
        }

        public int extractMax() {
            if (size <= 0) return Integer.MIN_VALUE;
            if (size == 1) {
                size--;
                return heap[0];
            }
            int root = heap[0];
            heap[0] = heap[size - 1];
            size--;
            maxHeapify(0);
            return root;
        }

        public void increaseKey(int i, int newVal) {
            if (i >= size) return;
            heap[i] = newVal;
            while (i != 0 && heap[parent(i)] < heap[i]) {
                swap(i, parent(i));
                i = parent(i);
            }
        }

        private void maxHeapify(int i) {
            int l = left(i);
            int r = right(i);
            int largest = i;
            if (l < size && heap[l] > heap[largest]) largest = l;
            if (r < size && heap[r] > heap[largest]) largest = r;
            if (largest != i) {
                swap(i, largest);
                maxHeapify(largest);
            }
        }

        private void swap(int i, int j) {
            int temp = heap[i];
            heap[i] = heap[j];
            heap[j] = temp;
        }

        public void printHeap() {
            System.out.print("Heap: ");
            for (int i = 0; i < size; i++) {
                System.out.print(heap[i] + " ");
            }
            System.out.println();
        }
    }

    // ---------------- Main for demonstration ----------------
    public static void main(String[] args) {
        // Selection Sort
        int[] arr1 = {5, 3, 4, 1, 2};
        SelectionSort.sort(arr1);
        System.out.println("Selection Sort: " + Arrays.toString(arr1));

        // Heap Sort
        int[] arr2 = {12, 11, 13, 5, 6, 7};
        HeapSort.sort(arr2);
        System.out.println("Heap Sort: " + Arrays.toString(arr2));

        // Kadane’s Algorithm
        int[] arr3 = {-2, -3, 4, -1, -2, 1, 5, -3};
        KadanesAlgorithm.findMaxSubarray(arr3);

        // Max-Heap
        MaxHeap heap = new MaxHeap(10);
        heap.insert(3);
        heap.insert(2);
        heap.insert(15);
        heap.insert(5);
        heap.insert(10);
        heap.printHeap();
        System.out.println("Extract Max: " + heap.extractMax());
        heap.printHeap();
        heap.increaseKey(2, 20);
        heap.printHeap();
    }
}
