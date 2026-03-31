public class SortingMain23 {
    public static void main(String[] args) {
        int a[] = { 20, 10, 2, 7, 12 };
        int b[] = { 30, 20, 2, 8, 14 };
        int c[] = { 40, 10, 4, 9, 3 };

        // Menggunakan class Sorting23
        Sorting23 dataurut1 = new Sorting23(a, a.length);
        Sorting23 dataurut2 = new Sorting23(b, b.length);
        Sorting23 dataurut3 = new Sorting23(c, c.length);

        System.out.println("--- DATA AWAL 1 ---");
        dataurut1.tampil();
        dataurut1.bubbleSort();
        System.out.println("Hasil BUBBLE SORT (ASC):");
        dataurut1.tampil();
        System.out.println();

        System.out.println("--- DATA AWAL 2 ---");
        dataurut2.tampil();
        dataurut2.selectionSort();
        System.out.println("Hasil SELECTION SORT (ASC):");
        dataurut2.tampil();
        System.out.println();

        System.out.println("--- DATA AWAL 3 ---");
        dataurut3.tampil();
        dataurut3.insertionSort();
        System.out.println("Hasil INSERTION SORT (ASC):");
        dataurut3.tampil();
    }
}