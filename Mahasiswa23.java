public class Mahasiswa23 {
    String nim, nama, kelas;
    double ipk;

    Mahasiswa23() {}

    Mahasiswa23(String nm, String name, String kls, double ip) {
        nim = nm;
        nama = name;
        ipk = ip;
        kelas = kls;
    }

    void tampilInformasi() {
        System.out.println("Nama: " + nama + " | NIM: " + nim + " | Kelas: " + kelas + " | IPK: " + ipk);
    }
}