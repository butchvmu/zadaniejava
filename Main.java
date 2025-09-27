import java.util.*;

//  Insertion Sort 
class InsertionSort {
    private long comparisons = 0;
    private long swaps = 0;

    private int binarySearch(int[] arr, int key, int low, int high) {
        while (low <= high) {
            comparisons++;
            int mid = (low + high) / 2;
            if (arr[mid] == key) return mid + 1;
            else if (arr[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        return low;
    }

    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            int pos = binarySearch(arr, key, 0, j);
            while (j >= pos) {
                arr[j + 1] = arr[j];
                swaps++;
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
}

//  Shell Sort 
class ShellSort {
    private long comparisons = 0;
    private long swaps = 0;

    public void sort(int[] arr, String sequenceType) {
        if (arr == null || arr.length <= 1) return;
        int[] gaps = getGaps(sequenceType, arr.length);

        for (int gap : gaps) {
            for (int i = gap; i < arr.length; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    comparisons++;
                    arr[j] = arr[j - gap];
                    swaps++;
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
    }

    private int[] getGaps(String type, int n) {
        switch (type.toLowerCase()) {
            case "knuth": return generateKnuth(n);
            case "sedgewick": return generateSedgewick(n);
            default: return generateShell(n);
        }
    }

    private int[] generateShell(int n) {
        int gap = n / 2;
        List<Integer> list = new ArrayList<>();
        while (gap > 0) {
            list.add(gap);
            gap /= 2;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    private int[] generateKnuth(int n) {
        List<Integer> list = new ArrayList<>();
        int h = 1;
        while (h < n) {
            list.add(0, h);
            h = 3 * h + 1;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    private int[] generateSedgewick(int n) {
        List<Integer> list = new ArrayList<>();
        int k = 0, gap;
        while (true) {
            if (k % 2 == 0)
                gap = 9 * ((int)Math.pow(2, k) - (int)Math.pow(2, k / 2)) + 1;
            else
                gap = 8 * (int)Math.pow(2, k) - 6 * (int)Math.pow(2, (k + 1) / 2) + 1;
            if (gap >= n) break;
            list.add(0, gap);
            k++;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
}

//  Boyer-Moore Majority Vote 
class BoyerMooreMajorityVote {
    public Integer findMajorityElement(int[] nums) {
        if (nums == null || nums.length == 0) return null;

        int candidate = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == candidate) count++;
            else {
                count--;
                if (count == 0) {
                    candidate = nums[i];
                    count = 1;
                }
            }
        }

        count = 0;
        for (int num : nums) if (num == candidate) count++;
        return count > nums.length / 2 ? candidate : null;
    }
}

// Min-Heap 
class MinHeap {
    private List<Integer> heap;

    public MinHeap() { heap = new ArrayList<>(); }

    public MinHeap(int[] arr) {
        heap = new ArrayList<>();
        for (int val : arr) heap.add(val);
        buildHeap();
    }

    private void buildHeap() {
        for (int i = (heap.size() / 2) - 1; i >= 0; i--) heapifyDown(i);
    }

    public void insert(int val) {
        heap.add(val);
        heapifyUp(heap.size() - 1);
    }

    public int extractMin() {
        if (heap.isEmpty()) throw new IllegalStateException("Heap is empty");
        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return min;
    }

    public void decreaseKey(int index, int newVal) {
        if (index < 0 || index >= heap.size() || newVal > heap.get(index))
            throw new IllegalArgumentException("Invalid decrease-key");
        heap.set(index, newVal);
        heapifyUp(index);
    }

    public static MinHeap merge(MinHeap h1, MinHeap h2) {
        MinHeap merged = new MinHeap();
        merged.heap.addAll(h1.heap);
        merged.heap.addAll(h2.heap);
        merged.buildHeap();
        return merged;
    }

    private void heapifyUp(int i) {
        while (i > 0 && heap.get(parent(i)) > heap.get(i)) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    private void heapifyDown(int i) {
        int left = left(i), right = right(i), smallest = i;
        if (left < heap.size() && heap.get(left) < heap.get(smallest)) smallest = left;
        if (right < heap.size() && heap.get(right) < heap.get(smallest)) smallest = right;
        if (smallest != i) {
            swap(i, smallest);
            heapifyDown(smallest);
        }
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        int tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }

    public List<Integer> getHeap() { return heap; }
}

//  Main Class
public class Main {
    public static void main(String[] args) {
        // --- Insertion Sort ---
        int[] arr1 = {5, 3, 4, 1, 2};
        InsertionSort ins = new InsertionSort();
        ins.sort(arr1);
        System.out.println("Insertion Sort: " + Arrays.toString(arr1));

        // --- Shell Sort ---
        int[] arr2 = {9, 7, 3, 1, 5};
        ShellSort shell = new ShellSort();
        shell.sort(arr2, "knuth");
        System.out.println("Shell Sort (Knuth): " + Arrays.toString(arr2));

        // --- Boyer-Moore Majority Vote ---
        int[] arr3 = {2, 2, 1, 2, 3, 2, 2};
        BoyerMooreMajorityVote bm = new BoyerMooreMajorityVote();
        System.out.println("Majority Element: " + bm.findMajorityElement(arr3));

        // --- Min Heap ---
        MinHeap heap = new MinHeap();
        heap.insert(10);
        heap.insert(5);
        heap.insert(3);
        heap.insert(8);
        System.out.println("Extract Min: " + heap.extractMin());
        System.out.println("Heap after extract: " + heap.getHeap());
    }
}
