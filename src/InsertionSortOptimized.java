public class InsertionSortOptimized {

    // Binary search to find correct position for insertion
    private static int binarySearch(int[] arr, int item, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == item)
                return mid + 1;
            else if (arr[mid] < item)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return low;
    }

    // Optimized insertion sort
    public static void insertionSort(int[] arr) {
        int n = arr.length;

        // Early exit check: if already sorted
        boolean sorted = true;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }
        if (sorted) return; // O(n) best case

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Use binary search to find insertion index
            int pos = binarySearch(arr, key, 0, j);

            // Shift elements to the right
            while (j >= pos) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Small test
    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 7, 5, 3};
        insertionSort(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}


