import java.util.Scanner;

public class DosenMain23 {
    static Scanner input = new Scanner(System.in);
    static DataDosen23 dataDosen = new DataDosen23();

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n===== MENU DATA DOSEN (ABSEN 23) =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampil Data");
            System.out.println("3. Urutkan Usia (Termuda -> Tertua)");
            System.out.println("4. Urutkan Usia (Tertua -> Termuda)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1: tambahData(); break;
                case 2: tampilData(); break;
                case 3: sortingASC(); break;
                case 4: sortingDSC(); break;
                case 5: System.out.println("Terima kasih!"); break;
                default: System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
    }

    static void tambahData() {
        if (dataDosen.idx < 10) {
            System.out.print("Masukkan kode dosen   : ");
            String kode = input.nextLine();
            System.out.print("Masukkan nama dosen   : ");
            String nama = input.nextLine();
            
            boolean jk = false;
            while (true) {
                System.out.print("Jenis kelamin (L/P)   : ");
                String jenisKelamin = input.nextLine();
                if (jenisKelamin.equalsIgnoreCase("L")) { jk = true; break; }
                else if (jenisKelamin.equalsIgnoreCase("P")) { jk = false; break; }
                else { System.out.println("Gunakan L atau P!"); }
            }

            System.out.print("Masukkan usia dosen   : ");
            int usia = input.nextInt();
            input.nextLine();

            dataDosen.tambah(new Dosen23(kode, nama, jk, usia));
            System.out.println("Data berhasil disimpan.");
        } else {
            System.out.println("Maaf, kuota data penuh.");
        }
    }

    static void tampilData() {
        if (dataDosen.idx == 0) System.out.println("Data kosong.");
        else dataDosen.tampil();
    }

    static void sortingASC() {
        dataDosen.sortingASC();
        dataDosen.tampil();
    }

    static void sortingDSC() {
        dataDosen.sortingDSC();
        dataDosen.tampil();
    }
}