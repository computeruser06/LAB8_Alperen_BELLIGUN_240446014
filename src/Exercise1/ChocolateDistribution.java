package Exercise1;

import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    // Diziyi ortadan ikiye bölüp sıralayan fonksiyon
    public static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return; // Tek eleman kaldıysa dur
        }

        int mid = (left + right) / 2;

        mergeSort(arr, left, mid);      // Sol yarıyı sırala
        mergeSort(arr, mid + 1, right); // Sağ yarıyı sırala
        merge(arr, left, mid, right);   // İki sıralı yarıyı birleştir
    }

    // Sıralı iki parçayı tek bir sıralı parça halinde birleştirir
    public static void merge(int[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] sol = new int[leftSize];
        int[] sag = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            sol[i] = arr[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            sag[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        // Küçük olanı ana diziye yaz
        while (i < leftSize && j < rightSize) {
            if (sol[i] <= sag[j]) {
                arr[k++] = sol[i++];
            } else {
                arr[k++] = sag[j++];
            }
        }

        // Kalan elemanları ekle
        while (i < leftSize) {
            arr[k++] = sol[i++];
        }
        while (j < rightSize) {
            arr[k++] = sag[j++];
        }
    }

    // En küçük farkı veren m adet paketi bulur
    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }

        mergeSort(arr, 0, n - 1);

        int minDiff = Integer.MAX_VALUE;
        int baslangicIndex = 0;

        // Ardışık m elemanlı gruplara bak
        for (int i = 0; i <= n - m; i++) {
            int fark = arr[i + m - 1] - arr[i];
            if (fark < minDiff) {
                minDiff = fark;
                baslangicIndex = i;
            }
        }

        int[] secilenler = new int[m];
        for (int i = 0; i < m; i++) {
            secilenler[i] = arr[baslangicIndex + i];
        }

        return secilenler;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = sc.nextInt();

        int[] packets = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = sc.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = sc.nextInt();

        int[] sonuc = findMinDifference(packets, m);

        if (sonuc == null) {
            System.out.println("Invalid number of students!");
        } else {
            int fark = sonuc[sonuc.length - 1] - sonuc[0];
            System.out.println("Selected packets: " + Arrays.toString(sonuc));
            System.out.println("Minimum difference: " + fark);
        }

        sc.close();
    }


    // QUESTIONS:
    //
    //Operation Time Complexity Merge Sort ? Examining consecutive groups ?
    // Merge Sort O(n log n),   Examining consecutive groups  O(n).

    //Why is Merge Sort O(n log n)?
    //Splitting the array in half takes $\log_2 n$ levels, and merging all elements at each level takes O(n) time, resulting in O(n log n).

    //Why is examining the groups O(n)?
    //A single loop checks each consecutive group of 'm' elements in O(1) per step, taking O(n) time overall.
}