import java.util.Scanner;

public class MahasiswaDemo23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Menggunakan class MahasiswaBerprestasi23
        MahasiswaBerprestasi23 list = new MahasiswaBerprestasi23();

        for (int i = 0; i < 5; i++) {
            System.out.println("Masukkan Data Mahasiswa ke-" + (i + 1));
            System.out.print("Masukan NIM: ");
            String nim = input.nextLine();
            System.out.print("Masukan Nama: ");
            String nama = input.nextLine();
            System.out.print("Masukan Kelas: ");
            String kelas = input.nextLine();
            System.out.print("Masukan IPK: ");
            double ipk = input.nextDouble();
            input.nextLine();
            System.out.println("-----------------------------");

            // Membuat objek Mahasiswa23
            Mahasiswa23 mhs = new Mahasiswa23(nim, nama, kelas, ipk);
            list.tambah(mhs);
        }

        System.out.println("\nData mahasiswa sebelum sorting: ");
        list.tampil();

        System.out.println("\nData Mahasiswa setelah BUBBLE SORT (IPK DESC): ");
        list.bubbleSort();
        list.tampil();

        System.out.println("\nData Mahasiswa setelah SELECTION SORT (IPK ASC): ");
        list.selectionSort();
        list.tampil();

        System.out.println("\nData Mahasiswa setelah INSERTION SORT (IPK DESC): ");
        list.insertionSort();
        list.tampil();
    }
}