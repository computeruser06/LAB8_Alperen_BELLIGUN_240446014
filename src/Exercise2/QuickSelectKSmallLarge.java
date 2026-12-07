package Exercise2;

import java.util.Scanner;

public class QuickSelectKSmallLarge {

    // Son elemanı pivot seçip küçükleri sola, büyükleri sağa alır
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Pivotu olması gereken yere koy
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Hedef indeksteki elemanı dizinin tamamını sıralamadan bulur
    public static int quickSelect(int[] arr, int low, int high, int targetIndex) {
        while (low <= high) {
            int pivotIndex = partition(arr, low, high);

            if (pivotIndex == targetIndex) {
                return arr[pivotIndex];
            } else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1; // Sol tarafta ara
            } else {
                low = pivotIndex + 1;  // Sağ tarafta ara
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");
        } else {
            // İlk aramada dizi bozulmasın diye kopya diziler kullanıyoruz
            int kSmall = quickSelect(arr.clone(), 0, n - 1, k - 1);
            int kLarge = quickSelect(arr.clone(), 0, n - 1, n - k);

            System.out.println("\n--- Results ---");
            System.out.println(k + "th smallest element: " + kSmall);
            System.out.println(k + "th largest element: " + kLarge);
        }

        sc.close();
    }
}