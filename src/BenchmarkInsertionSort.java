import java.util.Random;

public class BenchmarkInsertionSort {

    // Генерация случайного массива
    public static int[] generateRandomArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100000); // числа от 0 до 100000
        }
        return arr;
    }

    // Генерация почти отсортированного массива
    public static int[] generateNearlySortedArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i; // сначала строго по возрастанию
        }
        // делаем несколько случайных свапов
        Random rand = new Random();
        for (int i = 0; i < n / 20; i++) {
            int idx1 = rand.nextInt(n);
            int idx2 = rand.nextInt(n);
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;
        }
        return arr;
    }

    // Бенчмарк
    public static void runBenchmark(int n) {
        int[] randomArr = generateRandomArray(n);
        int[] nearlySortedArr = generateNearlySortedArray(n);

        // Random array
        int[] arr1 = randomArr.clone();
        long start1 = System.nanoTime();
        InsertionSortOptimized.insertionSort(arr1);
        long end1 = System.nanoTime();
        System.out.println("Random array of size " + n + " → " + (end1 - start1) / 1_000_000.0 + " ms");

        // Nearly sorted array
        int[] arr2 = nearlySortedArr.clone();
        long start2 = System.nanoTime();
        InsertionSortOptimized.insertionSort(arr2);
        long end2 = System.nanoTime();
        System.out.println("Nearly-sorted array of size " + n + " → " + (end2 - start2) / 1_000_000.0 + " ms");
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000};

        for (int n : sizes) {
            runBenchmark(n);
            System.out.println("-------------------------");
        }
    }
}

